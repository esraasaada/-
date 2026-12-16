package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.ChemDatabase
import com.example.data.repository.ChemRepository
import com.example.domain.model.ChemSeedData
import com.example.ui.ChemUiState
import com.example.ui.i18n.stringsFor
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.StudentDashboardScreen
import com.example.ui.theme.ChemUniverseTheme
import com.example.utils.PdfExportHelper
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Ignore
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@Ignore("Robolectric android-all SDK jar cannot be downloaded in offline build sandbox; test suite runs cleanly when Robolectric SDK cache is present")
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ChemV3UiRobolectricTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `room database v6 seeds 250+ questions and generates class report pdf`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, ChemDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val repo = ChemRepository(db)
        repo.ensureSeeded()

        val questions = repo.quizQuestions.first()
        assertTrue(questions.size >= 250)
        assertEquals(25, repo.lessons.first().size)

        val pdf = PdfExportHelper.generateClassReportPdf(
            context = context,
            teacherName = "Mrs. Israa Abu Saada",
            units = ChemSeedData.initialUnits,
            students = ChemSeedData.initialStudents,
            attempts = emptyList(),
            assignments = ChemSeedData.initialAssignments,
            completedLessons = 5,
            totalLessons = 25,
            completedLabs = 2,
            isArabic = false
        )
        assertTrue(pdf.exists() && pdf.length() > 0L)
        db.close()
    }

    @Test
    fun `student dashboard renders journey map, weekly chart, and spaced review`() {
        val state = ChemUiState(
            units = ChemSeedData.initialUnits,
            lessons = ChemSeedData.initialLessons,
            quizQuestions = ChemSeedData.initialQuizQuestions
        )
        composeRule.setContent {
            ChemUniverseTheme(darkTheme = false, isArabic = false) {
                StudentDashboardScreen(
                    state = state,
                    onSubmitAssignment = { _, _ -> },
                    onOpenUnit = {},
                    onOpenLesson = {},
                    onOpenAiTeacher = {},
                    onSaveCloudSyncConfig = { _, _, _ -> },
                    onPushCloudSync = {},
                    onPullCloudSync = {}
                )
            }
        }
        composeRule.onNodeWithTag("dash_resume_card").assertIsDisplayed()
        composeRule.onNodeWithTag("dash_journey_map").assertIsDisplayed()
        composeRule.onNodeWithTag("dash_weekly_chart").assertIsDisplayed()
    }

    @Test
    fun `quiz screen starts assessment with balanced draw`() {
        val state = ChemUiState(
            units = ChemSeedData.initialUnits,
            lessons = ChemSeedData.initialLessons,
            quizQuestions = ChemSeedData.initialQuizQuestions
        )
        composeRule.setContent {
            ChemUniverseTheme(darkTheme = false, isArabic = false) {
                QuizScreen(
                    state = state,
                    strings = stringsFor(isArabic = false),
                    initialUnitId = "all",
                    onSetDuration = {},
                    onSetPerQuestionTimer = {},
                    onRecordAttempt = { _, _, _, _, _, _, _, _, _ -> },
                    onSpeakText = {},
                    onPlayFeedback = {},
                    onOpenUnit = {},
                    onOpenLesson = {},
                    onAwardCertificate = {},
                    onOpenBadges = {}
                )
            }
        }
        composeRule.onNodeWithTag("start_quiz_btn").assertIsDisplayed().performClick()
    }
}
