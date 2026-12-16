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

    fun isProxyConfigured(proxyUrl: String = BuildConfig.GEMINI_PROXY_URL): Boolean {
        val clean = proxyUrl.trim()
        return clean.startsWith("https://", ignoreCase = true) && clean.length > 10
    }

    fun isApiKeyConfigured(key: String = BuildConfig.GEMINI_API_KEY): Boolean {
        val clean = key.trim()
        return clean.isNotEmpty() && !clean.equals("MY_GEMINI_API_KEY", ignoreCase = true)
    }

    fun isCloudAiReady(
        proxyUrl: String = BuildConfig.GEMINI_PROXY_URL,
        key: String = BuildConfig.GEMINI_API_KEY
    ): Boolean = isProxyConfigured(proxyUrl) || isApiKeyConfigured(key)

    /**
     * Strips student names, emails, phone numbers, and multi-digit IDs before any cloud AI request.
     * Never sends personal profiles, class rosters, or teacher notes over the network.
     */
    fun stripStudentPii(rawText: String, knownStudentNames: List<String> = emptyList()): String {
        var sanitized = rawText
            .replace(Regex("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}"), "[EMAIL]")
            .replace(Regex("\\+?\\d[\\d\\s-]{7,}\\d"), "[NUMBER]")
            .replace(Regex("\\b\\d{6,}\\b"), "[ID]")
        knownStudentNames
            .map { it.trim() }
            .filter { it.length >= 3 }
            .sortedByDescending { it.length }
            .forEach { fullName ->
                sanitized = sanitized.replace(fullName, "[STUDENT]", ignoreCase = true)
                fullName.split(" ").filter { it.length >= 4 }.forEach { part ->
                    sanitized = sanitized.replace(Regex("\\b${Regex.escape(part)}\\b", RegexOption.IGNORE_CASE), "[STUDENT]")
                }
            }
        return sanitized.trim()
    }

    fun buildSanitizedPrompt(
        query: String,
        activeLesson: LessonEntity?,
        mode: TutorActionMode,
        knownStudentNames: List<String> = emptyList()
    ): String {
        val safeQuery = stripStudentPii(query, knownStudentNames)
        val lessonHeader = if (activeLesson != null) {
            "Lesson Context: U${activeLesson.unitOrder}.${activeLesson.lessonOrder} ${activeLesson.titleEn} (Equation: ${activeLesson.keyEquation})\n"
        } else {
            ""
        }
        val modeNote = when (mode) {
            TutorActionMode.SIMPLIFY -> "Mode: Simplify into short, clear bullet points.\n"
            TutorActionMode.REEXPLAIN -> "Mode: Re-explain using a fresh analogy and highlight common mistakes.\n"
            TutorActionMode.EXTRA_EXAMPLE -> "Mode: Provide one worked Grade 10 chemistry example with step-by-step math.\n"
            TutorActionMode.NORMAL -> ""
        }
        return (lessonHeader + modeNote + "Student Question: " + safeQuery).trim()
    }

    suspend fun askTutor(
        query: String,
        simplifiedMode: Boolean,
        isOnline: Boolean,
        preferCloudGemini: Boolean,
        lessons: List<LessonEntity>,
        attempts: List<QuizAttemptEntity>,
        activeLesson: LessonEntity? = null,
        mode: TutorActionMode = TutorActionMode.NORMAL,
        knownStudentNames: List<String> = emptyList(),
        proxyUrlOverride: String = BuildConfig.GEMINI_PROXY_URL,
        apiKeyOverride: String = BuildConfig.GEMINI_API_KEY
    ): AiTeacherReply = withContext(Dispatchers.IO) {
        val fallback = ChemAiTeacherEngine.answerQuestion(
            query = query,
            simplifiedMode = simplifiedMode,
            lessons = lessons,
            attempts = attempts,
            activeLesson = activeLesson,
            mode = mode
        )
        val proxyReady = isProxyConfigured(proxyUrlOverride)
        val keyReady = isApiKeyConfigured(apiKeyOverride)
        if (!preferCloudGemini || !isOnline || (!proxyReady && !keyReady)) {
            return@withContext fallback
        }

        val sanitizedUserPrompt = buildSanitizedPrompt(
            query = query,
            activeLesson = activeLesson,
            mode = mode,
            knownStudentNames = knownStudentNames
        )

        val cloudResult = runCatching {
            val payload = JSONObject().apply {
                put("systemInstruction", JSONObject().apply {
                    put("parts", JSONArray().put(JSONObject().apply {
                        put(
                            "text",
                            "You are a Grade 10 Chemistry AI Tutor inside Chemistry Universe. " +
                                "Answer strictly in JSON matching {\"titleEn\":\"...\",\"titleAr\":\"...\",\"bodyEn\":\"...\",\"bodyAr\":\"...\",\"formulaHint\":\"...\"}. " +
                                (if (simplifiedMode) "Keep explanations very simple, short, and clear for Grade 10 SOD/EAL students." else "Provide accurate Grade 10 explanations with balanced equations.")
                        )
                    }))
                })
                put("contents", JSONArray().put(JSONObject().apply {
                    put("role", "user")
                    put("parts", JSONArray().put(JSONObject().apply { put("text", sanitizedUserPrompt) }))
                }))
                put("generationConfig", JSONObject().apply {
                    put("temperature", 0.35)
                    put("maxOutputTokens", 500)
                    put("responseMimeType", "application/json")
                })
            }

            val targetUrl = if (proxyReady) proxyUrlOverride.trim() else GEMINI_ENDPOINT
            val conn = (URL(targetUrl).openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 10_000
                readTimeout = 15_000
                doOutput = true
                setRequestProperty("Content-Type", "application/json; charset=UTF-8")
                if (!proxyReady && keyReady) {
                    setRequestProperty("x-goog-api-key", apiKeyOverride.trim())
                }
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

            parseGeminiJsonReply(rawResponse, viaProxy = proxyReady)
        }.getOrNull()

        return@withContext cloudResult ?: fallback
    }

    internal fun parseGeminiJsonReply(rawResponse: String, viaProxy: Boolean = false): AiTeacherReply? {
        val root = JSONObject(rawResponse)
        // Support either direct proxy JSON {titleEn, bodyEn, ...} or standard Gemini candidates[] format
        val parsedDirect = if (root.has("bodyEn")) root else null
        val parsed = parsedDirect ?: run {
            val candidates = root.optJSONArray("candidates") ?: return null
            val firstCandidate = candidates.optJSONObject(0) ?: return null
            val content = firstCandidate.optJSONObject("content") ?: return null
            val parts = content.optJSONArray("parts") ?: return null
            val text = parts.optJSONObject(0)?.optString("text", "")?.trim() ?: return null
            if (text.isBlank()) return null
            val cleanJson = text.removePrefix("```json").removePrefix("```").removeSuffix("```").trim()
            runCatching { JSONObject(cleanJson) }.getOrNull() ?: return AiTeacherReply(
                titleEn = "Gemini Chemistry Tutor",
                titleAr = "معلم الكيمياء الذكي (Gemini)",
                bodyEn = text,
                bodyAr = text,
                formulaHint = "",
                suggestedActionRoute = null,
                isCloudAi = true,
                sourceLabelEn = if (viaProxy) "Secure HTTPS AI Proxy" else "Gemini Cloud AI (2.5 Flash)",
                sourceLabelAr = if (viaProxy) "خادم الذكاء السحابي الآمن" else "ذكاء Gemini السحابي"
            )
        }

        return AiTeacherReply(
            titleEn = parsed.optString("titleEn", "Gemini Chemistry Tutor"),
            titleAr = parsed.optString("titleAr", "معلم الكيمياء الذكي (Gemini)"),
            bodyEn = parsed.optString("bodyEn", ""),
            bodyAr = parsed.optString("bodyAr", parsed.optString("bodyEn", "")),
            formulaHint = parsed.optString("formulaHint", ""),
            suggestedActionRoute = null,
            isCloudAi = true,
            sourceLabelEn = if (viaProxy) "Secure HTTPS AI Proxy" else "Gemini Cloud AI (2.5 Flash)",
            sourceLabelAr = if (viaProxy) "خادم الذكاء السحابي الآمن" else "ذكاء Gemini السحابي"
        )
    }
}
