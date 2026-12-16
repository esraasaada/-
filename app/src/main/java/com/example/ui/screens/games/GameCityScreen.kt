package com.example.ui.screens.games

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.game.ChemGameSpec
import com.example.domain.game.GameCityCatalog
import com.example.domain.game.GameDifficulty
import com.example.ui.ChemUiState
import com.example.ui.components.CelebrationConfettiOverlay
import com.example.ui.components.GameVisualBadge
import com.example.ui.components.gameAccentColor
import com.example.ui.components.gameCoverRes
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.ChemGold
import com.example.ui.theme.JetBrainsMonoFamily
import kotlinx.coroutines.delay
import java.util.Calendar

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GameCityScreen(
    state: ChemUiState,
    onRecordGameScore: (gameId: String, difficulty: String, score: Int, maxScore: Int, timeSec: Int) -> Unit,
    onSpeakText: (String) -> Unit,
    onPlayFeedback: (Boolean) -> Unit,
    onPlayArabicIntro: () -> Unit = {},
    onStopAudio: () -> Unit = {}
) {
    DisposableEffect(Unit) {
        onDispose { onStopAudio() }
    }
    val isArabic = state.settings.language.isRtl
    var activeGame by remember { mutableStateOf<ChemGameSpec?>(null) }
    LaunchedEffect(activeGame?.id) {
        if (activeGame != null) onStopAudio()
    }
    var difficulty by remember { mutableStateOf(GameDifficulty.MEDIUM) }
    var useTimer by remember { mutableStateOf(true) }
    var lastFinishedResult by remember { mutableStateOf<Triple<String, Int, Int>?>(null) }
    var showConfetti by remember { mutableStateOf(false) }

    LaunchedEffect(showConfetti) {
        if (showConfetti) {
            delay(2500L)
            showConfetti = false
        }
    }

    if (activeGame != null) {
        BackHandler { activeGame = null }
        val game = activeGame!!
        var remainingSec by remember(game.id, difficulty, useTimer) { mutableIntStateOf(difficulty.timerSec) }
        var elapsedSec by remember(game.id, difficulty) { mutableIntStateOf(0) }
        var currentScore by remember(game.id, difficulty) { mutableIntStateOf(0) }
        var currentMax by remember(game.id, difficulty) { mutableIntStateOf(100) }

        LaunchedEffect(game.id, difficulty, useTimer) {
            while (activeGame?.id == game.id) {
                delay(1000L)
                elapsedSec++
                if (useTimer) {
                    if (remainingSec > 0) remainingSec-- else {
                        onRecordGameScore(game.id, difficulty.name, currentScore, currentMax, elapsedSec)
                        lastFinishedResult = Triple(if (isArabic) game.titleAr else game.titleEn, currentScore, currentMax)
                        activeGame = null
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
                    IconButton(onClick = { activeGame = null }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to Game City")
                    }
                    GameVisualBadge(gameId = game.id, size = 38.dp)
                    Text(if (isArabic) game.titleAr else game.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
                IconButton(onClick = { onSpeakText(if (isArabic) game.instructionsAr else game.instructionsEn) }) {
                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Speak instructions", tint = MaterialTheme.colorScheme.primary)
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.small, modifier = Modifier.weight(1f)) {
                    Text(
                        "${if (isArabic) "النقاط" else "Score"}: $currentScore",
                        modifier = Modifier.padding(10.dp),
                        fontFamily = JetBrainsMonoFamily,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (useTimer) {
                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.small) {
                        Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Default.Timer, contentDescription = null, modifier = Modifier.size(16.dp))
                            Text("${remainingSec}s", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            val finishHandler: (Int, Int) -> Unit = { finalScore, maxScore ->
                onRecordGameScore(game.id, difficulty.name, finalScore, maxScore, elapsedSec)
                lastFinishedResult = Triple(if (isArabic) game.titleAr else game.titleEn, finalScore, maxScore)
                onPlayFeedback(finalScore > 0)
                if (state.settings.confettiEnabled && state.settings.animationsEnabled) showConfetti = true
                activeGame = null
            }

            val progressHandler: (Int, Int) -> Unit = { s, m ->
                currentScore = s
                currentMax = m
            }

            when (game.id) {
                "atom_builder" -> AtomBuilderGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "molecule_builder" -> MoleculeBuilderGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "periodic_challenge" -> PeriodicAndStatesTriviaView(true, isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "electron_config" -> ElectronConfigGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "states_matter" -> PeriodicAndStatesTriviaView(false, isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "equation_race" -> EquationRaceGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "reaction_detective", "acid_base_challenge", "lab_safety_game", "stoich_challenge" ->
                    ReactionScenarioGameView(game.id, isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "memory_cards" -> MemoryCardsGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "escape_room" -> EscapeRoomGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "chem_puzzle" -> ChemWordPuzzleGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "chem_millionaire" -> ChemMillionaireGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "periodic_sorting" -> PeriodicSortingGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "reaction_classifier" -> ReactionClassifierGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "titration_endpoint_game" -> TitrationEndpointGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
                "limiting_reactant_factory" -> LimitingReactantFactoryGameView(isArabic, difficulty, progressHandler, finishHandler, onPlayFeedback)
            }
        }
        return
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Game City 3D Hero Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(MaterialTheme.shapes.large)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_game_city_banner_1796709127866),
                    contentDescription = if (isArabic) "مدينة ألعاب الكيمياء التفاعلية" else "Chemistry Game City 3D banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xFF0A243E).copy(alpha = 0.2f), Color(0xFF0A1D3B).copy(alpha = 0.88f))
                            )
                        )
                        .padding(16.dp),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isArabic) "مدينة ألعاب الكيمياء (${GameCityCatalog.games.size} لعبة تعليمية)" else "Chemistry Game City (${GameCityCatalog.games.size} Interactive Games)",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = if (isArabic) "اكسب نقاط XP والنجوم من خلال تحديات الكيمياء الممتعة" else "Earn XP & mastery stars across atoms, balancing, pH & escape rooms",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFA7F3D0)
                            )
                        }
                        if (isArabic) {
                            Spacer(Modifier.size(8.dp))
                            OutlinedButton(
                                onClick = onPlayArabicIntro,
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.72f)),
                                modifier = Modifier.testTag("games_intro_audio_btn")
                            ) {
                                Icon(
                                    Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "استمع للمقدمة",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.size(6.dp))
                                Text("استمع للمقدمة", maxLines = 1)
                            }
                        }
                    }
                }
            }

            lastFinishedResult?.let { (gTitle, sc, mx) ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = ChemEmerald.copy(alpha = 0.14f)),
                    modifier = Modifier.fillMaxWidth().border(1.dp, ChemEmerald.copy(alpha = 0.5f), MaterialTheme.shapes.medium)
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = ChemGold, modifier = Modifier.size(28.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(if (isArabic) "اكتملت الجولة: $gTitle" else "Round Finished: $gTitle", fontWeight = FontWeight.Bold)
                            Text("${if (isArabic) "النتيجة" else "Score"}: $sc / $mx", fontFamily = JetBrainsMonoFamily, color = ChemEmerald)
                        }
                        OutlinedButton(onClick = { lastFinishedResult = null }) { Text("OK") }
                    }
                }
            }

            // Offline Daily Game Challenge
            val dayOfYear = remember { Calendar.getInstance().get(Calendar.DAY_OF_YEAR) }
            val dailyGame = remember(dayOfYear) {
                GameCityCatalog.games[dayOfYear % GameCityCatalog.games.size]
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, gameAccentColor(dailyGame.id).copy(alpha = 0.65f), MaterialTheme.shapes.medium)
                    .clickable { activeGame = dailyGame }
                    .testTag("game_daily_challenge_card"),
                colors = CardDefaults.cardColors(containerColor = gameAccentColor(dailyGame.id).copy(alpha = 0.10f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    GameVisualBadge(gameId = dailyGame.id, size = 58.dp)
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = ChemGold, modifier = Modifier.size(16.dp))
                            Text(
                                text = if (isArabic) "التحدي اليومي (دون إنترنت)" else "Offline Daily Game Challenge",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = gameAccentColor(dailyGame.id)
                            )
                        }
                        Text(
                            text = if (isArabic) dailyGame.titleAr else dailyGame.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isArabic) dailyGame.subtitleAr else dailyGame.subtitleEn,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Button(onClick = { activeGame = dailyGame }) {
                        Text(if (isArabic) "ابدأ" else "Play")
                    }
                }
            }

            // Difficulty & Optional Timer Controls
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(if (isArabic) "مستوى الصعوبة والمؤقت:" else "Difficulty & Optional Timer:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        GameDifficulty.entries.forEach { d ->
                            FilterChip(
                                selected = difficulty == d,
                                onClick = { difficulty = d },
                                label = { Text("${if (isArabic) d.labelAr else d.labelEn} (${d.multiplier}× XP)") }
                            )
                        }
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isArabic) "تفعيل عداد الوقت أثناء اللعب" else "Enable countdown timer during games", style = MaterialTheme.typography.bodyMedium)
                        Switch(checked = useTimer, onCheckedChange = { useTimer = it })
                    }
                }
            }

            // All 18 Distinctly Styled Games List
            GameCityCatalog.games.forEach { g ->
                val savedScore = state.gameScores.find { it.gameId == g.id }
                val bestScore = savedScore?.bestScore ?: 0
                val stars = savedScore?.starsEarned ?: 0
                val accent = gameAccentColor(g.id)
                val coverRes = gameCoverRes(g.id, g.number)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, accent.copy(alpha = 0.35f), MaterialTheme.shapes.medium)
                        .clickable { activeGame = g }
                        .testTag("game_card_${g.id}"),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Image(
                            painter = painterResource(id = coverRes),
                            contentDescription = if (isArabic) g.titleAr else g.titleEn,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(66.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .border(1.5.dp, accent.copy(alpha = 0.65f), RoundedCornerShape(14.dp))
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                text = "#${g.number} • ${if (isArabic) g.titleAr else g.titleEn}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isArabic) g.subtitleAr else g.subtitleEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Surface(
                                    color = accent.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "${g.badgeTag} • ${g.lessonId.uppercase()}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontFamily = JetBrainsMonoFamily,
                                        color = accent,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "${if (isArabic) "الأفضل" else "Best"}: $bestScore",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontFamily = JetBrainsMonoFamily,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                if (stars > 0) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Star, contentDescription = null, tint = ChemGold, modifier = Modifier.size(13.dp))
                                        Text("$stars", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = ChemGold)
                                    }
                                }
                            }
                        }
                        Button(onClick = { activeGame = g }) {
                            Text(if (isArabic) "العب" else "Play")
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }

        CelebrationConfettiOverlay(
            visible = showConfetti && state.settings.confettiEnabled && state.settings.animationsEnabled
        )
    }
}
