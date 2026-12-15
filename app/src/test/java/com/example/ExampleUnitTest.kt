package com.example

import com.example.data.ai.ChemAiTeacherEngine
import com.example.data.ai.GeminiChemClient
import com.example.data.local.ChemDatabase
import com.example.data.local.GameScoreEntity
import com.example.data.local.LessonStudyNoteEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.VirtualLabProgressEntity
import com.example.data.preferences.UserSettings
import com.example.data.remote.CloudSyncEndpointConfig
import com.example.data.remote.ConfigurableCloudSyncGateway
import com.example.domain.game.GameCityCatalog
import com.example.domain.game.GameDifficulty
import com.example.domain.lab.LabTrialEntry
import com.example.domain.lab.VirtualLabCatalog20
import com.example.domain.lab.VirtualLabExtended8
import com.example.domain.model.ChemCurriculum5E
import com.example.domain.model.ChemSeedData
import com.example.domain.model.ChemSeedExtendedLessons
import com.example.domain.model.ChemToolsEngine
import com.example.domain.model.InvestigationCatalog
import com.example.domain.model.StudentRank
import com.example.domain.model.TeacherAttribution
import com.example.domain.model.UnconfiguredCloudSyncGateway
import com.example.ui.ChemUiState
import com.example.ui.i18n.stringsFor
import com.example.utils.ChemBackupHelper
import com.example.utils.CsvExportHelper
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun `seed curriculum covers 5 units and 25 bilingual 5E lessons with worked examples and mini quizzes`() {
        assertEquals(5, ChemSeedData.initialUnits.size)
        assertEquals(25, ChemSeedData.initialLessons.size)
        val lessonsByUnit = ChemSeedData.initialLessons.groupBy { it.unitId }
        assertEquals(5, lessonsByUnit.size)
        lessonsByUnit.values.forEach { list -> assertEquals(5, list.size) }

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

            val bundle = ChemCurriculum5E.bundleFor(lesson.id, lesson.titleEn, lesson.titleAr)
            assertTrue(bundle.engageEn.isNotBlank())
            assertTrue(bundle.exploreEn.isNotBlank())
            assertTrue(bundle.explainEn.isNotBlank())
            assertTrue(bundle.elaborateEn.isNotBlank())
            assertTrue(bundle.evaluateEn.isNotBlank())
            assertTrue(bundle.uaeConnectionEn.isNotBlank())
            assertTrue(bundle.uaeConnectionAr.isNotBlank())

            val worked = ChemSeedExtendedLessons.workedExamples[lesson.id]
            assertNotNull("Missing worked example for ${lesson.id}", worked)
            assertTrue(worked!!.problemEn.isNotBlank())
            assertTrue(worked.solutionAr.isNotBlank())

            val miniQuiz = ChemSeedExtendedLessons.miniQuizForLesson(lesson.id)
            assertTrue("Missing mini-quiz for ${lesson.id}", miniQuiz.isNotEmpty())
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
    fun `bilingual strings switch cleanly between english and arabic and attribution is present`() {
        val en = stringsFor(isArabic = false)
        val ar = stringsFor(isArabic = true)
        assertEquals("Chemistry Universe", en.appTitle)
        assertEquals("عالم الكيمياء", ar.appTitle)
        assertEquals("عربي", en.switchLangLabel)
        assertEquals("EN", ar.switchLangLabel)
        assertTrue(TeacherAttribution.NAME_EN.contains("Omar Farajallah"))
        assertTrue(TeacherAttribution.NAME_AR.contains("عمر فرج الله"))
    }

    @Test
    fun `default settings prioritize bright light mode, calm narration speed, and default teacher PIN`() {
        val defaults = UserSettings()
        assertFalse(defaults.isDarkMode)
        assertEquals(0.90f, defaults.speechRate, 0.001f)
        assertTrue(defaults.animationsEnabled)
        assertEquals("Mr. Omar Farajallah", defaults.teacherName)
        assertFalse(defaults.teacherLockEnabled)
        assertEquals("2026", defaults.teacherPinCode)
    }

    @Test
    fun `ui state unlocks core badges and promotes student ranks across XP thresholds`() {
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
        assertTrue(state.badges.filter { it.id !in setOf("game_city_champion", "titration_master") }.all { it.isUnlocked })
        assertEquals(StudentRank.EXPLORER, StudentRank.forXp(0))
        assertEquals(StudentRank.LAB_STUDENT, StudentRank.forXp(250))
        assertEquals(StudentRank.JUNIOR_RESEARCHER, StudentRank.forXp(600))
        assertEquals(StudentRank.REACTION_EXPERT, StudentRank.forXp(1000))
        assertEquals(StudentRank.CHEMISTRY_SCIENTIST, StudentRank.forXp(1500))
        assertEquals(StudentRank.CHEMISTRY_GENIUS, StudentRank.forXp(2200))
    }

    @Test
    fun `chemistry calculator engine computes molar mass dilutions pH and stoichiometry accurately`() {
        val h2so4 = ChemToolsEngine.calculateMolarMass("H₂SO₄")
        assertTrue(h2so4.isValid)
        assertEquals(98.076, h2so4.totalMolarMass, 0.05)

        val caoh2 = ChemToolsEngine.calculateMolarMass("Ca(OH)2")
        assertTrue(caoh2.isValid)
        assertEquals(74.092, caoh2.totalMolarMass, 0.05)

        val m2 = ChemToolsEngine.calculateDilutionVolumeOrMolarity(2.0, 30.0, 120.0)
        assertNotNull(m2)
        assertEquals(0.50, m2!!, 0.001)

        val phRes = ChemToolsEngine.calculateFromPh(3.0)
        assertEquals(11.0, phRes.pOH, 0.01)

        val stoich = ChemToolsEngine.convertStoichiometryFromMoles("H2O", 2.0)
        assertNotNull(stoich)
        assertEquals(44.8, stoich!!.gasVolumeStpLiters, 0.1)
    }

    @Test
    fun `all 28 virtual lab experiments evaluate scientifically and pass target challenges`() {
        assertEquals(28, VirtualLabCatalog20.experiments.size)
        val specTitration = VirtualLabCatalog20.byId.getValue("titration_burette")
        val titrationReadout = VirtualLabCatalog20.evaluateReadout(specTitration, 25f, 0, 1f)
        assertEquals(7.0, titrationReadout.phValue, 0.25)
        assertTrue(titrationReadout.challengePassed)

        // Dynamic analyte HCl molarity equivalence checks (25 mL HCl vs 0.50 M NaOH)
        assertEquals(7.0, VirtualLabCatalog20.titrationPhForNaohAdded(12.5f, 0.25), 0.05)
        assertEquals(7.0, VirtualLabCatalog20.titrationPhForNaohAdded(25.0f, 0.50), 0.05)
        assertEquals(7.0, VirtualLabCatalog20.titrationPhForNaohAdded(37.5f, 0.75), 0.05)
        assertTrue(VirtualLabCatalog20.evaluateReadout(specTitration, 12.5f, 1, 1f, acidMolarity = 0.25).challengePassed)
        assertTrue(VirtualLabCatalog20.evaluateReadout(specTitration, 37.5f, 2, 1f, acidMolarity = 0.75).challengePassed)

        val targetParams = mapOf(
            "vinegar_baking_soda" to Triple(150f, 2, 1f),
            "indicators_dissolving" to Triple(25f, 2, 1f),
            "titration_burette" to Triple(25f, 0, 1f),
            "ph_dilution_series" to Triple(250f, 2, 1f),
            "limiting_reactant_balloon" to Triple(1.215f, 1, 1f),
            "double_replacement_precip" to Triple(10f, 0, 1f),
            "single_replacement_series" to Triple(10f, 0, 1f),
            "decomposition_h2o2" to Triple(30f, 2, 1f),
            "flame_test_spectra" to Triple(1000f, 3, 1f),
            "electrolyte_conductivity" to Triple(12f, 0, 1f),
            "crystal_lattice_melt" to Triple(850f, 2, 1f),
            "density_column_mix" to Triple(40f, 0, 1f),
            "calorimetry_exo_endo" to Triple(15f, 1, 1f),
            "rate_temperature" to Triple(65f, 2, 1f),
            "rate_surface_area" to Triple(3f, 2, 1f),
            "catalyst_energy_hill" to Triple(60f, 1, 1f),
            "boyles_law_piston" to Triple(2f, 0, 1f),
            "charles_law_balloon" to Triple(600f, 0, 1f),
            "kmt_phase_chamber" to Triple(85f, 1, 1f),
            "reversible_equilibrium" to Triple(80f, 0, 1f),
            "atom_isotopes_lab" to Triple(8f, 0, 1f),
            "electron_config_lab" to Triple(20f, 0, 1f),
            "periodic_trends_lab" to Triple(9f, 2, 1f),
            "ionic_covalent_lab" to Triple(3.2f, 2, 1f),
            "vsepr_shapes_lab" to Triple(2f, 2, 1f),
            "imf_boiling_lab" to Triple(250f, 1, 1f),
            "conservation_balance_lab" to Triple(30f, 0, 1f),
            "physical_chemical_changes_lab" to Triple(75f, 1, 1f)
        )

        assertEquals(VirtualLabCatalog20.experiments.map { it.id }.toSet(), targetParams.keys)
        VirtualLabCatalog20.experiments.forEach { spec ->
            val (p1, p2, prog) = targetParams.getValue(spec.id)
            val readout = VirtualLabCatalog20.evaluateReadout(spec, p1, p2, prog)
            assertFalse("NaN pH for ${spec.id}", readout.phValue.isNaN())
            assertFalse("NaN temp for ${spec.id}", readout.tempCelsius.isNaN())
            assertTrue("Blank EN observation for ${spec.id}", readout.observationEn.isNotBlank())
            assertTrue("Blank AR observation for ${spec.id}", readout.observationAr.isNotBlank())
            assertTrue("Challenge failed for ${spec.id} at ($p1, $p2)", readout.challengePassed)

            val inquiry = VirtualLabExtended8.inquiryBundleFor(spec)
            assertTrue(inquiry.predictionOptionsEn.isNotEmpty())
            assertEquals(inquiry.predictionOptionsEn.size, inquiry.predictionOptionsAr.size)
            assertTrue(inquiry.question1.promptEn.isNotBlank())
            assertTrue(inquiry.question2.promptAr.isNotBlank())

            val series = VirtualLabExtended8.computeChartSeries(
                spec = spec,
                param1 = p1,
                param2Index = p2,
                acidMolarity = 0.50,
                trials = listOf(LabTrialEntry(1, "$p1", "$p2", readout.primaryMetricValue, readout.secondaryMetricValue, "7.0", "22.0", p1, readout.tempCelsius.toFloat()))
            )
            assertTrue("Empty chart series for ${spec.id}", series.points.isNotEmpty())
        }
    }

    @Test
    fun `game city catalog provides all 18 educational chemistry games with difficulty scaling`() {
        assertEquals(18, GameCityCatalog.games.size)
        assertEquals(18, GameCityCatalog.byId.size)
        assertNotNull(GameCityCatalog.byId["periodic_sorting"])
        assertNotNull(GameCityCatalog.byId["reaction_classifier"])
        assertNotNull(GameCityCatalog.byId["titration_endpoint_game"])
        assertNotNull(GameCityCatalog.byId["limiting_reactant_factory"])
        assertTrue(GameCityCatalog.atomTargets.size >= 6)
        assertTrue(GameCityCatalog.electronTargets.size >= 6)
        assertTrue(GameCityCatalog.balancingPuzzles.size >= 6)
        assertTrue(GameDifficulty.EASY.timerSec > GameDifficulty.MEDIUM.timerSec)
        assertTrue(GameDifficulty.MEDIUM.timerSec > GameDifficulty.HARD.timerSec)
        assertTrue(GameDifficulty.EASY.multiplier < GameDifficulty.MEDIUM.multiplier)
        assertTrue(GameDifficulty.MEDIUM.multiplier < GameDifficulty.HARD.multiplier)
    }

    @Test
    fun `offline AI teacher engine solves molar mass and diagnoses quiz performance`() {
        val reply = ChemAiTeacherEngine.answerQuestion("Ca(OH)2", false, ChemSeedData.initialLessons, emptyList())
        assertTrue(reply.formulaHint.contains("74."))
        val diag = ChemAiTeacherEngine.buildDiagnosticReply(
            attempts = listOf(QuizAttemptEntity(unitId = "unit_4", unitTitleEn = "Unit 4", unitTitleAr = "الوحدة 4", modeLabel = "TIMED", score = 2, totalQuestions = 5, configuredSeconds = 120, elapsedSeconds = 90, autoSubmitted = false)),
            lessons = ChemSeedData.initialLessons,
            simplifiedMode = false
        )
        assertTrue(diag.bodyEn.contains("40%"))
    }

    @Test
    fun `gemini client validates keys cleanly and falls back offline`() = runTest {
        assertFalse(GeminiChemClient.isApiKeyConfigured(""))
        assertFalse(GeminiChemClient.isApiKeyConfigured("MY_GEMINI_API_KEY"))
        assertTrue(GeminiChemClient.isApiKeyConfigured("AIzaFakeTestKeyForUnitCheck12345"))

        val reply = GeminiChemClient.askTutor(
            query = "What is the molar mass of H2O?",
            simplifiedMode = false,
            isOnline = false,
            preferCloudGemini = true,
            lessons = ChemSeedData.initialLessons,
            attempts = emptyList(),
            apiKeyOverride = ""
        )
        assertFalse(reply.isCloudAi)
        assertTrue(reply.formulaHint.contains("18."))
    }

    @Test
    fun `csv export includes UTF-8 BOM and teacher attribution`() {
        val csv = CsvExportHelper.buildStudentProgressCsv(
            students = ChemSeedData.initialStudents,
            attempts = emptyList(),
            assignments = ChemSeedData.initialAssignments
        )
        assertTrue(csv.startsWith("\uFEFF"))
        assertTrue(csv.contains(TeacherAttribution.NAME_EN))
        assertTrue(csv.contains(TeacherAttribution.NAME_AR))
    }

    @Test
    fun `quiz bank has 56+ bilingual questions across all 5 units and visual diagrams without stale lab ids`() {
        assertTrue(ChemSeedData.initialQuizQuestions.size >= 56)
        val unitCounts = ChemSeedData.initialQuizQuestions.groupingBy { it.unitId }.eachCount()
        assertEquals(5, unitCounts.size)
        unitCounts.values.forEach { count -> assertTrue(count >= 10) }

        val visualIds = ChemSeedData.initialQuizQuestions.map { it.id }.filter { it.startsWith("q_vis_") }
        assertTrue(visualIds.size >= 5)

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
            if (q.questionType != "SHORT_ANSWER" && q.optionsEn.isNotBlank()) {
                val enOpts = q.optionsEn.split("|")
                val arOpts = q.optionsAr.split("|")
                assertEquals(enOpts.size, arOpts.size)
                assertTrue(q.correctAnswer.toInt() in enOpts.indices)
            }
        }

        val seedLabIds = ChemSeedData.initialVirtualLabs.map { it.id }.toSet()
        assertFalse("gas_laws_kmt" in seedLabIds)
        assertFalse("reaction_rates" in seedLabIds)
    }

    @Test
    fun `room database provides explicit non-destructive migrations across all schema versions`() {
        assertEquals(4, ChemDatabase.ALL_MIGRATIONS.size)
        assertEquals(1, ChemDatabase.ALL_MIGRATIONS[0].startVersion)
        assertEquals(2, ChemDatabase.ALL_MIGRATIONS[0].endVersion)
        assertEquals(2, ChemDatabase.ALL_MIGRATIONS[1].startVersion)
        assertEquals(3, ChemDatabase.ALL_MIGRATIONS[1].endVersion)
        assertEquals(3, ChemDatabase.ALL_MIGRATIONS[2].startVersion)
        assertEquals(4, ChemDatabase.ALL_MIGRATIONS[2].endVersion)
        assertEquals(4, ChemDatabase.ALL_MIGRATIONS[3].startVersion)
        assertEquals(5, ChemDatabase.ALL_MIGRATIONS[3].endVersion)
    }

    @Test
    fun `cloud sync gateway validates https endpoint formatting and offline guards`() = runTest {
        val unconfigured = UnconfiguredCloudSyncGateway()
        assertFalse(unconfigured.isBackendConfigured)

        val validCfg = CloudSyncEndpointConfig(
            baseUrl = "https://chemuniverse-sync.example.com///",
            classCode = "CHEM 10A!",
            authToken = ""
        )
        assertTrue(validCfg.isValidHttpsEndpoint)
        assertEquals("https://chemuniverse-sync.example.com/rooms/CHEM10A.json", validCfg.roomDocumentUrl())

        val insecureCfg = CloudSyncEndpointConfig(baseUrl = "http://insecure.example.com", classCode = "CHEM10A")
        assertFalse(insecureCfg.isValidHttpsEndpoint)

        val gateway = ConfigurableCloudSyncGateway(
            configProvider = { validCfg },
            payloadBuilder = { "{}" },
            payloadApplier = { Result.success("ok") },
            onlineChecker = { false }
        )
        assertTrue(gateway.isBackendConfigured)
        assertTrue(gateway.pushLocalProgress().isFailure)
        assertTrue(gateway.pullCourseUpdates().isFailure)
    }

    @Test
    fun `investigation plan and evidence evaluators work accurately`() {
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
}
