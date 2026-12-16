package com.example.ui.screens

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ai.AiTeacherReply
import com.example.data.ai.ChemAiTeacherEngine
import com.example.data.ai.GeminiChemClient
import com.example.data.ai.TutorActionMode
import com.example.domain.model.TeacherAttribution
import com.example.ui.ChemUiState
import com.example.ui.components.AnimatedTeacherAvatar
import com.example.ui.components.TeacherExpressionState
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import kotlinx.coroutines.launch
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiTeacherScreen(
    state: ChemUiState,
    onAskQuestion: suspend (query: String, simplifiedMode: Boolean, activeLessonId: String?, mode: TutorActionMode) -> AiTeacherReply,
    onSetPreferCloudGemini: (Boolean) -> Unit,
    onSpeakText: (String) -> Unit,
    onOpenSuggestedRoute: (String) -> Unit
) {
    val isArabic = state.settings.language.isRtl
    val scope = rememberCoroutineScope()
    var query by remember { mutableStateOf("") }
    var isThinking by remember { mutableStateOf(false) }
    var showSetupGuide by remember { mutableStateOf(false) }
    var simplified by remember(state.settings.simplifiedReadingMode) { mutableStateOf(state.settings.simplifiedReadingMode) }
    var activeLessonId by remember(state.settings.lastOpenedLessonId, state.lessons) {
        mutableStateOf(
            state.lessons.find { it.id == state.settings.lastOpenedLessonId }?.id
                ?: state.lessons.firstOrNull()?.id
        )
    }
    val activeLesson = state.lessons.find { it.id == activeLessonId }

    val proxyReady = remember { GeminiChemClient.isProxyConfigured() }
    val cloudReady = remember { GeminiChemClient.isCloudAiReady() }

    val replies = remember {
        mutableStateListOf(
            AiTeacherReply(
                titleEn = "Hello! I'm Mrs. Israa Abu Saada's Chemistry AI Coach",
                titleAr = "أهلاً بك مع المعلم الذكي لمادة الكيمياء",
                bodyEn = "Select any lesson context below for tailored Simplify, Re-explain, or Extra Example coaching, calculate Molar Mass (e.g. Ca(OH)2), or diagnose your quiz weaknesses!",
                bodyAr = "اختر أي درس بالأسفل لتبسيطه أو إعادة شرحه أو حل مثال إضافي عليه، أو اكتب صيغة مثل Ca(OH)2 لحساب كتلتها المولية!"
            )
        )
    }

    var promptIdx by remember { mutableIntStateOf(0) }
    var hintLevel by remember(promptIdx) { mutableIntStateOf(0) }
    var showAnswer by remember(promptIdx) { mutableStateOf(false) }

    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { res ->
        if (res.resultCode == Activity.RESULT_OK) {
            val spoken = res.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
            if (!spoken.isNullOrBlank()) {
                query = spoken
            }
        }
    }

    val quickTopics = if (isArabic) {
        listOf("الكتلة المولية H2SO4", "المعايرة بالسحاحة", "تفاعل الخل والبيكربونات", "أشكال VSEPR", "مقياس pH", "تشخيص أخطائي")
    } else {
        listOf("Molar mass Ca(OH)2", "Burette titration", "Vinegar + Baking Soda", "VSEPR shapes", "pH scale", "Diagnose my mistakes")
    }

    fun submitQuery(textToAsk: String, mode: TutorActionMode = TutorActionMode.NORMAL) {
        val clean = textToAsk.trim()
        if (clean.isBlank() || isThinking) return
        if (mode == TutorActionMode.NORMAL) query = ""
        isThinking = true
        scope.launch {
            val reply = runCatching { onAskQuestion(clean, simplified, activeLessonId, mode) }
                .getOrElse {
                    ChemAiTeacherEngine.answerQuestion(
                        query = clean,
                        simplifiedMode = simplified,
                        lessons = state.lessons,
                        attempts = state.quizAttempts,
                        activeLesson = activeLesson,
                        mode = mode
                    )
                }
            replies.add(0, reply)
            isThinking = false
        }
    }

    val avatarExpression = when {
        isThinking -> TeacherExpressionState.THINKING
        state.isSpeaking -> TeacherExpressionState.SPEAKING
        showAnswer -> TeacherExpressionState.CELEBRATING
        hintLevel > 0 -> TeacherExpressionState.HINTING
        else -> TeacherExpressionState.TEACHING
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Animated 3D Male Chemistry Teacher Card + Voice + Secure Proxy/Offline Status
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AnimatedTeacherAvatar(
                        expression = avatarExpression,
                        animationsEnabled = state.settings.animationsEnabled,
                        isArabic = isArabic,
                        size = 70.dp,
                        onTap = {
                            val first = replies.firstOrNull()
                            if (first != null) onSpeakText(if (isArabic) first.bodyAr else first.bodyEn)
                        }
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            if (isArabic) "المعلم الذكي للكيمياء" else "Chemistry AI Teacher",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (isArabic) TeacherAttribution.NAME_AR else TeacherAttribution.NAME_EN,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = when {
                                proxyReady && state.settings.preferCloudGemini && state.isOnline ->
                                    if (isArabic) "متصل عبر خادم HTTPS الآمن + المحرك المحلي" else "Active: Secure HTTPS AI Proxy + Offline Engine"
                                cloudReady && state.settings.preferCloudGemini && state.isOnline ->
                                    if (isArabic) "مفعّل: Gemini السحابي + المحرك المحلي" else "Active: Gemini Cloud + Offline Fallback"
                                cloudReady && !state.isOnline ->
                                    if (isArabic) "مُعدّ — يعمل الآن بالمحرك المحلي دون نت" else "Cloud configured — offline engine active now"
                                else ->
                                    if (isArabic) "وضع عدم الاتصال (محرك الكيمياء المحلي الذكي)" else "Offline On-Device Chemistry Tutor & Formula Engine"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = {
                            val first = replies.firstOrNull()
                            if (first != null) onSpeakText(if (isArabic) first.bodyAr else first.bodyEn)
                        }
                    ) {
                        Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Speak answer", tint = MaterialTheme.colorScheme.primary)
                    }
                }

                // Cloud Proxy Opt-in + Transparent Setup Info (no hardcoded key!)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(
                            imageVector = if (cloudReady) Icons.Default.AutoAwesome else Icons.Default.CloudOff,
                            contentDescription = null,
                            tint = if (cloudReady) ChemEmerald else ChemAmber,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isArabic) "تفعيل الذكاء السحابي (بدون إرسال بيانات شخصية)" else "Prefer Cloud AI when online (PII-stripped)",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { showSetupGuide = !showSetupGuide }, modifier = Modifier.size(36.dp)) {
                            Icon(Icons.Default.Info, contentDescription = "AI Setup Info", modifier = Modifier.size(18.dp))
                        }
                        Switch(
                            checked = state.settings.preferCloudGemini,
                            onCheckedChange = onSetPreferCloudGemini
                        )
                    }
                }

                if (showSetupGuide || (!cloudReady && state.settings.preferCloudGemini && state.isOnline)) {
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            text = if (isArabic) {
                                "للأمان والخصوصية، لا يحتوي التطبيق على أي مفتاح API مدمج. لتفعيل Gemini السحابي أضف GEMINI_PROXY_URL (خادم HTTPS آمن) أو GEMINI_API_KEY في لوحة الأسرار قبل البناء. يتم تجريد أسماء الطلاب وملاحظاتهم تلقائياً قبل الإرسال، ويعمل المساعد المحلي دائماً دون نت."
                            } else {
                                "For security, no API keys are hardcoded in the APK. Set GEMINI_PROXY_URL (recommended HTTPS proxy) or GEMINI_API_KEY in AI Studio Secrets before building. Student names and personal data are stripped from all cloud queries, and the offline tutor works 100% without internet."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        // Lesson Context Selector + Pedagogical Quick Actions (Simplify, Re-explain, Extra Example)
        if (state.lessons.isNotEmpty()) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Default.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                        Text(
                            text = if (isArabic) "سياق الدرس الحالي:" else "Active Lesson Context:",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        state.lessons.sortedWith(compareBy({ it.unitOrder }, { it.lessonOrder })).forEach { lesson ->
                            FilterChip(
                                selected = activeLessonId == lesson.id,
                                onClick = { activeLessonId = lesson.id },
                                label = {
                                    Text(
                                        text = "U${lesson.unitOrder}.${lesson.lessonOrder}: ${(if (isArabic) lesson.titleAr else lesson.titleEn).take(16)}",
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                            )
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(
                            onClick = {
                                val title = if (isArabic) activeLesson?.titleAr else activeLesson?.titleEn
                                submitQuery(title ?: "Simplify", TutorActionMode.SIMPLIFY)
                            },
                            enabled = !isThinking && activeLesson != null,
                            modifier = Modifier.testTag("ai_btn_simplify")
                        ) {
                            Icon(Icons.Default.Psychology, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(if (isArabic) "بسّط الدرس" else "Simplify")
                        }
                        OutlinedButton(
                            onClick = {
                                val title = if (isArabic) activeLesson?.titleAr else activeLesson?.titleEn
                                submitQuery(title ?: "Re-explain", TutorActionMode.REEXPLAIN)
                            },
                            enabled = !isThinking && activeLesson != null,
                            modifier = Modifier.testTag("ai_btn_reexplain")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(if (isArabic) "أعد الشرح" else "Re-explain")
                        }
                        OutlinedButton(
                            onClick = {
                                val title = if (isArabic) activeLesson?.titleAr else activeLesson?.titleEn
                                submitQuery(title ?: "Extra Example", TutorActionMode.EXTRA_EXAMPLE)
                            },
                            enabled = !isThinking && activeLesson != null,
                            modifier = Modifier.testTag("ai_btn_example")
                        ) {
                            Icon(Icons.Default.School, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(if (isArabic) "مثال إضافي" else "Extra Example")
                        }
                    }
                }
            }
        }

        // Mode Chips + Mistake Diagnosis
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = simplified,
                onClick = { simplified = !simplified },
                label = { Text(if (isArabic) "شرح مبسط (SOD/EAL)" else "Simplified Explanation") },
                leadingIcon = { Icon(Icons.Default.Psychology, contentDescription = null, modifier = Modifier.size(16.dp)) }
            )
            FilterChip(
                selected = false,
                onClick = {
                    val diag = ChemAiTeacherEngine.buildDiagnosticReply(state.quizAttempts, state.lessons, simplified)
                    replies.add(0, diag)
                },
                label = { Text(if (isArabic) "تشخيص أخطاء الاختبار" else "Diagnose Quiz Mistakes") },
                leadingIcon = { Icon(Icons.Default.Analytics, contentDescription = null, modifier = Modifier.size(16.dp)) }
            )
        }

        // Quick Topic Pills
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            quickTopics.forEach { topic ->
                FilterChip(
                    selected = false,
                    onClick = { submitQuery(topic) },
                    label = { Text(topic, style = MaterialTheme.typography.labelSmall) }
                )
            }
        }

        // Ask Question Box + Voice Input
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text(if (isArabic) "اكتب سؤالك أو صيغة كيميائية..." else "Ask a question or formula (e.g. H2SO4)...") },
                modifier = Modifier.weight(1f).testTag("ai_teacher_input")
            )
            IconButton(
                onClick = {
                    runCatching {
                        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                            putExtra(RecognizerIntent.EXTRA_LANGUAGE, if (isArabic) "ar-AE" else Locale.US.toLanguageTag())
                        }
                        speechLauncher.launch(intent)
                    }
                }
            ) {
                Icon(Icons.Default.Mic, contentDescription = "Voice Input", tint = MaterialTheme.colorScheme.secondary)
            }
            Button(
                onClick = { submitQuery(query) },
                enabled = !isThinking,
                modifier = Modifier.testTag("ai_teacher_send")
            ) {
                if (isThinking) {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send")
                }
            }
        }

        // Tutor Replies
        replies.take(6).forEach { reply ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(if (isArabic) reply.titleAr else reply.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Surface(
                                color = (if (reply.isCloudAi) ChemEmerald else MaterialTheme.colorScheme.primary).copy(alpha = 0.14f),
                                shape = MaterialTheme.shapes.small
                            ) {
                                Text(
                                    text = if (isArabic) reply.sourceLabelAr else reply.sourceLabelEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (reply.isCloudAi) ChemEmerald else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        IconButton(onClick = { onSpeakText(if (isArabic) reply.bodyAr else reply.bodyEn) }) {
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Read reply", modifier = Modifier.size(18.dp))
                        }
                    }
                    Text(if (isArabic) reply.bodyAr else reply.bodyEn, style = MaterialTheme.typography.bodyMedium)
                    if (reply.formulaHint.isNotBlank()) {
                        Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.small) {
                            Text(reply.formulaHint, fontFamily = JetBrainsMonoFamily, style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(8.dp))
                        }
                    }
                    reply.suggestedActionRoute?.let { route ->
                        OutlinedButton(onClick = { onOpenSuggestedRoute(route) }) {
                            Text(if (isArabic) "انتقل للتطبيق العملي →" else "Open Related Section →")
                        }
                    }
                }
            }
        }

        // Progressive 3-Level Hint Guided Coach
        val curPrompt = ChemAiTeacherEngine.samplePrompts[promptIdx]
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(if (isArabic) "تدريب ذكي بالتلميحات المتدرجة (3 مستويات)" else "Step-by-Step Practice with 3 Progressive Hints", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(if (isArabic) curPrompt.questionAr else curPrompt.questionEn, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)

                if (hintLevel >= 1) {
                    Surface(color = ChemAmber.copy(alpha = 0.14f), shape = MaterialTheme.shapes.small) {
                        Text(if (isArabic) curPrompt.hint1Ar else curPrompt.hint1En, modifier = Modifier.padding(8.dp), style = MaterialTheme.typography.bodySmall)
                    }
                }
                if (hintLevel >= 2) {
                    Surface(color = ChemAmber.copy(alpha = 0.14f), shape = MaterialTheme.shapes.small) {
                        Text(if (isArabic) curPrompt.hint2Ar else curPrompt.hint2En, modifier = Modifier.padding(8.dp), style = MaterialTheme.typography.bodySmall)
                    }
                }
                if (hintLevel >= 3) {
                    Surface(color = ChemAmber.copy(alpha = 0.14f), shape = MaterialTheme.shapes.small) {
                        Text(if (isArabic) curPrompt.hint3Ar else curPrompt.hint3En, modifier = Modifier.padding(8.dp), style = MaterialTheme.typography.bodySmall)
                    }
                }
                if (showAnswer) {
                    Surface(color = ChemEmerald.copy(alpha = 0.16f), shape = MaterialTheme.shapes.small) {
                        Text(if (isArabic) curPrompt.answerAr else curPrompt.answerEn, modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.labelLarge, color = ChemEmerald, fontWeight = FontWeight.Bold)
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { if (hintLevel < 3) hintLevel++ }, enabled = hintLevel < 3) {
                        Icon(Icons.Default.Lightbulb, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.size(4.dp))
                        Text(if (isArabic) "تلميح (${hintLevel}/3)" else "Hint ($hintLevel/3)")
                    }
                    Button(onClick = { showAnswer = !showAnswer }) {
                        Text(if (isArabic) "الإجابة" else "Reveal Answer")
                    }
                    OutlinedButton(onClick = { promptIdx = (promptIdx + 1) % ChemAiTeacherEngine.samplePrompts.size }) {
                        Text(if (isArabic) "التالي" else "Next")
                    }
                }
            }
        }
    }
}
