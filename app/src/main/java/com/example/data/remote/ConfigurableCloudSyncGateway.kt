package com.example.data.remote

import com.example.BuildConfig
import com.example.domain.model.CloudSyncGateway
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

data class CloudSyncEndpointConfig(
    val baseUrl: String,
    val classCode: String,
    val authToken: String = ""
) {
    val normalizedBaseUrl: String
        get() = baseUrl.trim().trimEnd('/')

    val isValidHttpsEndpoint: Boolean
        get() = normalizedBaseUrl.startsWith("https://", ignoreCase = true) && normalizedBaseUrl.length > 10

    fun roomDocumentUrl(): String {
        val safeCode = classCode.trim().ifBlank { "CHEM10A" }.replace(Regex("[^A-Za-z0-9_-]"), "")
        val url = "$normalizedBaseUrl/rooms/$safeCode.json"
        return if (authToken.isNotBlank() && authToken.length < 128 && !normalizedBaseUrl.contains("auth=")) {
            url
        } else {
            url
        }
    }
}

class ConfigurableCloudSyncGateway(
    private val configProvider: () -> CloudSyncEndpointConfig,
    private val payloadBuilder: suspend () -> String,
    private val payloadApplier: suspend (String) -> Result<String>,
    private val onlineChecker: () -> Boolean
) : CloudSyncGateway {

    override val isBackendConfigured: Boolean
        get() = resolveEffectiveConfig().isValidHttpsEndpoint

    fun resolveEffectiveConfig(): CloudSyncEndpointConfig {
        val userCfg = configProvider()
        val effectiveUrl = userCfg.baseUrl.trim().ifBlank { BuildConfig.CLOUD_SYNC_URL.trim() }
        return userCfg.copy(baseUrl = effectiveUrl)
    }

    override suspend fun pushLocalProgress(): Result<Unit> = withContext(Dispatchers.IO) {
        val cfg = resolveEffectiveConfig()
        if (!cfg.isValidHttpsEndpoint) {
            return@withContext Result.failure(
                IllegalStateException("Cloud Sync URL not configured. Set an HTTPS JSON endpoint in Sync Settings or CLOUD_SYNC_URL secret.")
            )
        }
        if (!onlineChecker()) {
            return@withContext Result.failure(IllegalStateException("Device is offline; changes are safely saved locally."))
        }
        val body = payloadBuilder()
        runCatching {
            val conn = (URL(cfg.roomDocumentUrl()).openConnection() as HttpURLConnection).apply {
                requestMethod = "PUT"
                connectTimeout = 10_000
                readTimeout = 15_000
                doOutput = true
                setRequestProperty("Content-Type", "application/json; charset=UTF-8")
                if (cfg.authToken.isNotBlank()) {
                    setRequestProperty("Authorization", "Bearer ${cfg.authToken.trim()}")
                }
            }
            OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { it.write(body) }
            val code = conn.responseCode
            val err = if (code !in 200..299) {
                conn.errorStream?.let { BufferedReader(InputStreamReader(it, Charsets.UTF_8)).readText() }.orEmpty()
            } else ""
            conn.disconnect()
            if (code !in 200..299) {
                error("Sync upload failed (HTTP $code) $err".trim())
            }
        }
    }

    override suspend fun pullCourseUpdates(): Result<Unit> = withContext(Dispatchers.IO) {
        val cfg = resolveEffectiveConfig()
        if (!cfg.isValidHttpsEndpoint) {
            return@withContext Result.failure(
                IllegalStateException("Cloud Sync URL not configured. Set an HTTPS JSON endpoint in Sync Settings or CLOUD_SYNC_URL secret.")
            )
        }
        if (!onlineChecker()) {
            return@withContext Result.failure(IllegalStateException("Device is offline; using local Room data."))
        }
        runCatching {
            val conn = (URL(cfg.roomDocumentUrl()).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 10_000
                readTimeout = 15_000
                if (cfg.authToken.isNotBlank()) {
                    setRequestProperty("Authorization", "Bearer ${cfg.authToken.trim()}")
                }
            }
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val raw = BufferedReader(InputStreamReader(stream ?: error("Empty sync response"), Charsets.UTF_8)).use {
                it.readText()
            }
            conn.disconnect()
            if (code !in 200..299) {
                error("Sync download failed (HTTP $code)")
            }
            if (raw.isBlank() || raw.trim() == "null") {
                error("No classroom snapshot uploaded yet for ${cfg.classCode}")
            }
            payloadApplier(raw).getOrThrow()
            Unit
        }
    }
}
