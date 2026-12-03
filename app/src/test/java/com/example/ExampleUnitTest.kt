package com.example

import com.example.data.local.QuizAttemptEntity
import com.example.data.local.VirtualLabProgressEntity
import com.example.data.preferences.UserSettings
import com.example.domain.model.ChemSeedData
import com.example.domain.model.InvestigationCatalog
import com.example.domain.model.UnconfiguredCloudSyncGateway
import com.example.ui.ChemUiState
import com.example.ui.i18n.stringsFor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun `seed curriculum covers 4 units and bilingual lessons with objectives and reviews`() {
        assertEquals(4, ChemSeedData.initialUnits.size)
        assertTrue(ChemSeedData.initialLessons.size >= 7)
        ChemSeedData.initialLessons.forEach { lesson ->
            assertTrue(lesson.titleEn.isNotBlank())
            assertTrue(lesson.titleAr.isNotBlank())
            assertTrue(lesson.objectivesEn.isNotBlank())
            assertTrue(lesson.objectivesAr.isNotBlank())
            assertTrue(lesson.vocabularyEn.isNotBlank())
            assertTrue(lesson.vocabularyAr.isNotBlank())
            assertTrue(lesson.summaryEn.isNotBlank())
            assertTrue(lesson.summaryAr.isNotBlank())
            assertTrue(lesson.reviewEn.isNotBlank())
            assertTrue(lesson.reviewAr.isNotBlank())
            assertEquals(4, lesson.activityOptionsEn.split("|").size)
            assertEquals(4, lesson.activityOptionsAr.split("|").size)
        }
    }

    @Test
    fun `seed lesson plan includes UAE real life connection and safety notes`() {
        assertTrue(ChemSeedData.initialLessonPlans.isNotEmpty())
        val plan = ChemSeedData.initialLessonPlans.first()
        assertTrue(plan.learningObjectives.isNotBlank())
        assertTrue(plan.safetyNotes.isNotBlank())
        assertTrue(plan.uaeConnection.isNotBlank())
    }

    @Test
    fun `bilingual strings switch cleanly between english and arabic`() {
        val en = stringsFor(isArabic = false)
        val ar = stringsFor(isArabic = true)
        assertEquals("Chemistry Universe", en.appTitle)
        assertEquals("عالم الكيمياء", ar.appTitle)
        assertEquals("عربي", en.switchLangLabel)
        assertEquals("EN", ar.switchLangLabel)
        assertTrue(en.previewEnglishVoice.isNotBlank())
        assertTrue(ar.previewArabicVoice.isNotBlank())
        assertTrue(en.missingArabicVoiceTitle.isNotBlank())
        assertTrue(ar.missingArabicVoiceBody.isNotBlank())
        assertTrue(en.ttsQualityDisclaimer.isNotBlank())
        assertTrue(ar.ttsQualityDisclaimer.isNotBlank())
    }

    @Test
    fun `default settings prioritize bright light mode and calm narration speed`() {
        val defaults = UserSettings()
        assertFalse(defaults.isDarkMode)
        assertEquals(0.90f, defaults.speechRate, 0.001f)
        assertTrue(defaults.animationsEnabled)
    }

    @Test
    fun `ui state unlocks badges and computes xp when milestones are achieved`() {
        val completedFirst = ChemSeedData.initialLessons.mapIndexed { idx, l ->
            if (idx < 3) l.copy(isCompleted = true, activityCompleted = true) else l
        }
        val state = ChemUiState(
            lessons = completedFirst,
            labReports = listOf(ChemSeedData.initialLabReport),
            virtualLabs = listOf(
                VirtualLabProgressEntity(
                    id = "vinegar_baking_soda",
                    studentObjective = "Test how baking soda mass affects CO2 gas volume and temperature.",
                    selectedMaterials = "goggles|flask|balloon|balance|thermometer|ph_probe|vinegar|soda",
                    independentVar = "Mass of baking soda (NaHCO₃) / reagent amount added",
                    safetyAcknowledged = true,
                    isCompleted = true
                )
            ),
            quizAttempts = listOf(
                QuizAttemptEntity(
                    unitId = "unit_1",
                    unitTitleEn = "Unit 1",
                    unitTitleAr = "الوحدة 1",
                    modeLabel = "TIMED",
                    score = 5,
                    totalQuestions = 5,
                    configuredSeconds = 120,
                    elapsedSeconds = 60,
                    autoSubmitted = false
                )
            )
        )
        assertEquals(3, state.completedLessonsCount)
        assertTrue(state.xpPoints >= 485)
        assertTrue(state.badges.all { it.isUnlocked })
    }

    @Test
    fun `quiz bank supports all four question types with valid answers`() {
        val types = ChemSeedData.initialQuizQuestions.map { it.questionType }.toSet()
        assertTrue("MCQ" in types)
        assertTrue("TRUE_FALSE" in types)
        assertTrue("MATCHING" in types)
        assertTrue("SHORT_ANSWER" in types)
        ChemSeedData.initialQuizQuestions.forEach { q ->
            assertTrue(q.questionEn.isNotBlank())
            assertTrue(q.questionAr.isNotBlank())
            assertTrue(q.correctAnswer.isNotBlank())
            assertTrue(q.explanationEn.isNotBlank())
            assertTrue(q.explanationAr.isNotBlank())
            if (q.questionType != "SHORT_ANSWER") {
                val enOpts = q.optionsEn.split("|")
                val arOpts = q.optionsAr.split("|")
                assertEquals(enOpts.size, arOpts.size)
                assertTrue(q.correctAnswer.toInt() in enOpts.indices)
            }
        }
    }

    @Test
    fun `cloud sync gateway reports unconfigured honestly offline`() {
        val gateway = UnconfiguredCloudSyncGateway()
        assertFalse(gateway.isBackendConfigured)
    }

    @Test
    fun `investigation plan evaluator scores complete student plan and gives constructive hints for distractors`() {
        val spec = InvestigationCatalog.specFor("vinegar_baking_soda")
        val strongPlan = VirtualLabProgressEntity(
            id = "vinegar_baking_soda",
            studentObjective = "Investigate how changing baking soda mass changes CO2 gas and temperature.",
            studentPrediction = "Gas increases and temperature drops",
            predictionReasoning = "More NaHCO3 reacts with vinegar endothermically to absorb heat and form CO2.",
            selectedMaterials = "goggles|flask|balloon|balance|thermometer|ph_probe|vinegar|soda",
            selectedStepsOrder = "safety|measure_reagents|baseline_reading|mix_attach|observe_record",
            independentVar = spec.independentOptionsEn[spec.expectedIndependentIndex],
            dependentVar = spec.dependentOptionsEn[spec.expectedDependentIndex],
            controlledVar = spec.controlledOptionsEn[spec.expectedControlledIndex]
        )
        val strongFeedback = InvestigationCatalog.evaluatePlanQuality("vinegar_baking_soda", strongPlan, isArabic = false)
        assertEquals(100, strongFeedback.readinessScore)
        assertTrue(strongFeedback.improvements.isEmpty())

        val weakPlan = VirtualLabProgressEntity(
            id = "vinegar_baking_soda",
            studentObjective = "short",
            selectedMaterials = "flask|bunsen",
            selectedStepsOrder = "mix_attach|safety"
        )
        val weakFeedback = InvestigationCatalog.evaluatePlanQuality("vinegar_baking_soda", weakPlan, isArabic = false)
        assertTrue(weakFeedback.readinessScore < 50)
        assertTrue(weakFeedback.improvements.any { "unnecessary equipment" in it.lowercase() })
    }

    @Test
    fun `investigation evidence evaluator requires real run before awarding evidence score`() {
        val beforeRun = VirtualLabProgressEntity(id = "indicators_dissolving")
        val beforeFeedback = InvestigationCatalog.evaluateEvidenceQuality(beforeRun, isArabic = false)
        assertEquals(0, beforeFeedback.readinessScore)
        assertTrue(beforeFeedback.improvements.size >= 4)

        val afterRun = VirtualLabProgressEntity(
            id = "indicators_dissolving",
            reactionRunCount = 1,
            lastMeasuredPh = "9.3",
            recordedMeasurements = "Mode=Base • pH=9.3 • Temp=22.0°C",
            predictionComparison = "Supported my prediction",
            evidenceExplanation = "Adding baking soda shifted pH from 7.0 to 9.3 and turned indicator turquoise.",
            studentConclusion = "Bases raise pH above 7 and shift red cabbage indicator toward blue-green.",
            errorOrImprovement = "Use calibrated digital pH sensor before every trial."
        )
        val afterFeedback = InvestigationCatalog.evaluateEvidenceQuality(afterRun, isArabic = false)
        assertEquals(100, afterFeedback.readinessScore)
        assertTrue(afterFeedback.improvements.isEmpty())
    }

    @Test
    fun `chemical short answer normalizer equates subscripts and whitespace cleanly`() {
        assertEquals("co2", InvestigationCatalog.normalizeChemAnswer(" CO₂ "))
        assertEquals("co2", InvestigationCatalog.normalizeChemAnswer("CO2"))
        assertEquals("h2o", InvestigationCatalog.normalizeChemAnswer("H₂O"))
        assertEquals("na", InvestigationCatalog.normalizeChemAnswer("Na⁺"))
    }
}
