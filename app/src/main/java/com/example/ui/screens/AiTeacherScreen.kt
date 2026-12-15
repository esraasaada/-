package com.example.ui.screens

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Psychology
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
    onAskQuestion: suspend (query: String, simplifiedMode: Boolean) -> AiTeacherReply,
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
    val geminiKeyReady = remember { GeminiChemClient.isApiKeyConfigured() }

    val replies = remember {
        mutableStateListOf(
            AiTeacherReply(
                titleEn = "Hello! I'm Mr. Omar's Chemistry AI Coach",
                titleAr = "أهلاً بك مع المعلم الذكي لمادة الكيمياء",
                bodyEn = "Ask me to explain any Grade 10 lesson, calculate Molar Mass (type e.g. Ca(OH)2), diagnose your quiz weaknesses, or try step-by-step practice problems below!",
                bodyAr = "اسألني شرح أي درس، أو اكتب صيغة مثل Ca(OH)2 لحساب كتلتها المولية، أو اضغط تشخيص الاختبارات، أو تدرّب على المسائل التدرجية بالأسفل!"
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

    fun submitQuery(textToAsk: String) {
        val clean = textToAsk.trim()
        if (clean.isBlank() || isThinking) return
        query = ""
        isThinking = true
        scope.launch {
            val reply = runCatching { onAskQuestion(clean, simplified) }
                .getOrElse {
                    ChemAiTeacherEngine.answerQuestion(clean, simplified, state.lessons, state.quizAttempts)
                }
            replies.add(0, reply)
            isThinking = false
        }
    }

    val avatarExpression = when {
        isThinking -> TeacherExpressionState.THINKING
        state.isSpeaking -> TeacherExpressionState.SPEAKING
        showAnswer -> TeacherExpressionState.CELEBRATING
        else -> TeacherExpressionState.TEACHING
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Animated 3D Male Chemistry Teacher Card + Voice + Gemini Status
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
                                geminiKeyReady && state.settings.preferCloudGemini && state.isOnline ->
                                    if (isArabic) "مفعّل: Gemini 2.5 السحابي + المحرك المحلي" else "Active: Gemini 2.5 Cloud + Offline Fallback"
                                geminiKeyReady && !state.isOnline ->
                                    if (isArabic) "مفتاح Gemini جاهز — تعمل الآن بالمحرك المحلي دون نت" else "Gemini Key ready — offline fallback active now"
                                else ->
                                    if (isArabic) "يعمل محلياً دون إنترنت (محرك الكيمياء الذكي)" else "Offline On-Device Chemistry Tutor & Formula Engine"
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

                // Gemini Cloud Opt-in + Transparent Setup Info
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(
                            imageVector = if (geminiKeyReady) Icons.Default.AutoAwesome else Icons.Default.CloudOff,
                            contentDescription = null,
                            tint = if (geminiKeyReady) ChemEmerald else ChemAmber,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isArabic) "تفضيل Gemini السحابي عند توفر الإنترنت" else "Prefer Gemini Cloud AI when online",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { showSetupGuide = !showSetupGuide }, modifier = Modifier.size(36.dp)) {
                            Icon(Icons.Default.Info, contentDescription = "Gemini Setup Info", modifier = Modifier.size(18.dp))
                        }
                        Switch(
                            checked = state.settings.preferCloudGemini,
                            onCheckedChange = onSetPreferCloudGemini
                        )
                    }
                }

                if (showSetupGuide || (!geminiKeyReady && state.settings.preferCloudGemini && state.isOnline)) {
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            text = if (isArabic) {
                                "لتفعيل ذكاء Gemini السحابي: أضف GEMINI_API_KEY في لوحة الأسرار (Secrets Panel) داخل AI Studio وأعد البناء. عند عدم توفر مفتاح أو عند انقطاع الإنترنت يعمل المحرك المحلي تلقائياً بدقة كاملة."
                            } else {
                                "To enable Gemini Cloud AI: add GEMINI_API_KEY in the AI Studio Secrets panel and rebuild. Without a key or while offline, the on-device chemistry tutor responds automatically."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(10.dp)
                        )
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
