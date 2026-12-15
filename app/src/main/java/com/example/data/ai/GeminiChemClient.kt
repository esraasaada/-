package com.example.data.ai

import com.example.BuildConfig
import com.example.data.local.LessonEntity
import com.example.data.local.QuizAttemptEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

object GeminiChemClient {
    private const val GEMINI_ENDPOINT =
        "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent"

    fun isApiKeyConfigured(key: String = BuildConfig.GEMINI_API_KEY): Boolean {
        val clean = key.trim()
        return clean.isNotEmpty() && !clean.equals("MY_GEMINI_API_KEY", ignoreCase = true)
    }

    suspend fun askTutor(
        query: String,
        simplifiedMode: Boolean,
        isOnline: Boolean,
        preferCloudGemini: Boolean,
        lessons: List<LessonEntity>,
        attempts: List<QuizAttemptEntity>,
        apiKeyOverride: String = BuildConfig.GEMINI_API_KEY
    ): AiTeacherReply = withContext(Dispatchers.IO) {
        val fallback = ChemAiTeacherEngine.answerQuestion(
            query = query,
            simplifiedMode = simplifiedMode,
            lessons = lessons,
            attempts = attempts
        )
        if (!preferCloudGemini || !isOnline || !isApiKeyConfigured(apiKeyOverride)) {
            return@withContext fallback
        }

        val cloudResult = runCatching {
            val payload = JSONObject().apply {
                put("systemInstruction", JSONObject().apply {
                    put("parts", JSONArray().put(JSONObject().apply {
                        put(
                            "text",
                            "You are Mr. Omar's Grade 10 Chemistry AI Tutor inside Chemistry Universe. " +
                                "Answer strictly in JSON matching {\"titleEn\":\"...\",\"titleAr\":\"...\",\"bodyEn\":\"...\",\"bodyAr\":\"...\",\"formulaHint\":\"...\"}. " +
                                (if (simplifiedMode) "Keep explanations very simple, short, and clear for Grade 10 SOD/EAL students." else "Provide accurate Grade 10 explanations with balanced equations.")
                        )
                    }))
                })
                put("contents", JSONArray().put(JSONObject().apply {
                    put("role", "user")
                    put("parts", JSONArray().put(JSONObject().apply { put("text", query) }))
                }))
                put("generationConfig", JSONObject().apply {
                    put("temperature", 0.35)
                    put("maxOutputTokens", 500)
                    put("responseMimeType", "application/json")
                })
            }

            val conn = (URL(GEMINI_ENDPOINT).openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 10_000
                readTimeout = 15_000
                doOutput = true
                setRequestProperty("Content-Type", "application/json; charset=UTF-8")
                setRequestProperty("x-goog-api-key", apiKeyOverride.trim())
            }

            OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { writer ->
                writer.write(payload.toString())
            }

            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val rawResponse = BufferedReader(InputStreamReader(stream ?: return@runCatching null, Charsets.UTF_8)).use {
                it.readText()
            }
            conn.disconnect()
            if (code !in 200..299) return@runCatching null

            parseGeminiJsonReply(rawResponse)
        }.getOrNull()

        return@withContext cloudResult ?: fallback
    }

    internal fun parseGeminiJsonReply(rawResponse: String): AiTeacherReply? {
        val root = JSONObject(rawResponse)
        val candidates = root.optJSONArray("candidates") ?: return null
        val firstCandidate = candidates.optJSONObject(0) ?: return null
        val content = firstCandidate.optJSONObject("content") ?: return null
        val parts = content.optJSONArray("parts") ?: return null
        val text = parts.optJSONObject(0)?.optString("text", "")?.trim() ?: return null
        if (text.isBlank()) return null

        val cleanJson = text.removePrefix("```json").removePrefix("```").removeSuffix("```").trim()
        val parsed = runCatching { JSONObject(cleanJson) }.getOrNull()
        return if (parsed != null && parsed.has("bodyEn")) {
            AiTeacherReply(
                titleEn = parsed.optString("titleEn", "Gemini Chemistry Tutor"),
                titleAr = parsed.optString("titleAr", "معلم الكيمياء الذكي (Gemini)"),
                bodyEn = parsed.optString("bodyEn", text),
                bodyAr = parsed.optString("bodyAr", text),
                formulaHint = parsed.optString("formulaHint", ""),
                suggestedActionRoute = null,
                isCloudAi = true,
                sourceLabelEn = "Gemini Cloud AI (2.5 Flash)",
                sourceLabelAr = "ذكاء Gemini السحابي"
            )
        } else {
            AiTeacherReply(
                titleEn = "Gemini Chemistry Tutor",
                titleAr = "معلم الكيمياء الذكي (Gemini)",
                bodyEn = text,
                bodyAr = text,
                formulaHint = "",
                suggestedActionRoute = null,
                isCloudAi = true,
                sourceLabelEn = "Gemini Cloud AI (2.5 Flash)",
                sourceLabelAr = "ذكاء Gemini السحابي"
            )
        }
    }
}
