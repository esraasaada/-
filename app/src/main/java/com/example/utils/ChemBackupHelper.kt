package com.example.utils

import com.example.data.local.GameScoreEntity
import com.example.data.local.LabReportEntity
import com.example.data.local.LessonStudyNoteEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.domain.model.TeacherAttribution
import org.json.JSONArray
import org.json.JSONObject

data class CloudSyncSnapshot(
    val classCode: String,
    val studentName: String,
    val teacherName: String,
    val exportedAt: Long,
    val studyNotes: List<LessonStudyNoteEntity>,
    val gameScores: List<GameScoreEntity>,
    val quizAttempts: List<QuizAttemptEntity>,
    val labReports: List<LabReportEntity>,
    val assignments: List<TeacherAssignmentEntity>
)

object ChemBackupHelper {
    fun buildJsonBackup(
        studentName: String,
        teacherName: String,
        notes: List<LessonStudyNoteEntity>,
        gameScores: List<GameScoreEntity>,
        quizAttempts: List<QuizAttemptEntity>,
        labReports: List<LabReportEntity>,
        assignments: List<TeacherAssignmentEntity> = emptyList(),
        classCode: String = "CHEM10A"
    ): String {
        val root = JSONObject()
        root.put("app", "Chemistry Universe")
        root.put("version", 4)
        root.put("attribution", "${TeacherAttribution.NAME_EN} | ${TeacherAttribution.NAME_AR}")
        root.put("classCode", classCode)
        root.put("exportedAt", System.currentTimeMillis())
        root.put("studentName", studentName)
        root.put("teacherName", teacherName)

        val notesArr = JSONArray()
        notes.forEach { n ->
            notesArr.put(JSONObject().apply {
                put("lessonId", n.lessonId)
                put("isBookmarked", n.isBookmarked)
                put("personalNote", n.personalNote)
                put("isHighlighted", n.isHighlighted)
                put("exitTicketDone", n.exitTicketDone)
                put("stage5eMask", n.stage5eMask)
                put("lastPageIndex", n.lastPageIndex)
                put("updatedAt", n.updatedAt)
            })
        }
        root.put("studyNotes", notesArr)

        val gamesArr = JSONArray()
        gameScores.forEach { g ->
            gamesArr.put(JSONObject().apply {
                put("gameId", g.gameId)
                put("highestDifficulty", g.highestDifficulty)
                put("bestScore", g.bestScore)
                put("starsEarned", g.starsEarned)
                put("playCount", g.playCount)
                put("lastPlayedAt", g.lastPlayedAt)
            })
        }
        root.put("gameScores", gamesArr)

        val attemptsArr = JSONArray()
        quizAttempts.forEach { q ->
            attemptsArr.put(JSONObject().apply {
                put("unitId", q.unitId)
                put("unitTitleEn", q.unitTitleEn)
                put("unitTitleAr", q.unitTitleAr)
                put("modeLabel", q.modeLabel)
                put("score", q.score)
                put("totalQuestions", q.totalQuestions)
                put("configuredSeconds", q.configuredSeconds)
                put("elapsedSeconds", q.elapsedSeconds)
                put("autoSubmitted", q.autoSubmitted)
                put("timestamp", q.timestamp)
            })
        }
        root.put("quizAttempts", attemptsArr)

        val reportsArr = JSONArray()
        labReports.forEach { r ->
            reportsArr.put(JSONObject().apply {
                put("title", r.title)
                put("studentName", r.studentName)
                put("gradeSection", r.gradeSection)
                put("dateText", r.dateText)
                put("unitName", r.unitName)
                put("experimentName", r.experimentName)
                put("purpose", r.purpose)
                put("materials", r.materials)
                put("safety", r.safety)
                put("procedure", r.procedure)
                put("hypothesis", r.hypothesis)
                put("observations", r.observations)
                put("results", r.results)
                put("conclusion", r.conclusion)
                put("analysisQuestions", r.analysisQuestions)
                put("updatedAt", r.updatedAt)
            })
        }
        root.put("labReports", reportsArr)

        val assignmentsArr = JSONArray()
        assignments.forEach { a ->
            assignmentsArr.put(JSONObject().apply {
                put("titleEn", a.titleEn)
                put("titleAr", a.titleAr)
                put("unitId", a.unitId)
                put("descriptionEn", a.descriptionEn)
                put("descriptionAr", a.descriptionAr)
                put("dueDateText", a.dueDateText)
                put("targetStudentName", a.targetStudentName)
                put("differentiationTrack", a.differentiationTrack)
                put("attachmentSummary", a.attachmentSummary)
                put("isSubmitted", a.isSubmitted)
                put("studentSubmissionText", a.studentSubmissionText)
                put("teacherGrade", a.teacherGrade)
                put("teacherFeedback", a.teacherFeedback)
                put("updatedAt", a.updatedAt)
            })
        }
        root.put("assignments", assignmentsArr)
        return root.toString(2)
    }

    fun parseCloudSyncSnapshot(jsonRaw: String): Result<CloudSyncSnapshot> = runCatching {
        val obj = JSONObject(jsonRaw)
        val app = obj.optString("app", "")
        require(app == "Chemistry Universe") { "Invalid Chemistry Universe sync payload" }

        val notesArr = obj.optJSONArray("studyNotes") ?: JSONArray()
        val notes = (0 until notesArr.length()).mapNotNull { idx ->
            val n = notesArr.optJSONObject(idx) ?: return@mapNotNull null
            val lessonId = n.optString("lessonId", "")
            if (lessonId.isBlank()) return@mapNotNull null
            LessonStudyNoteEntity(
                lessonId = lessonId,
                isBookmarked = n.optBoolean("isBookmarked", false),
                isHighlighted = n.optBoolean("isHighlighted", false),
                personalNote = n.optString("personalNote", ""),
                exitTicketDone = n.optBoolean("exitTicketDone", false),
                stage5eMask = n.optInt("stage5eMask", 0),
                lastPageIndex = n.optInt("lastPageIndex", 0),
                updatedAt = n.optLong("updatedAt", System.currentTimeMillis())
            )
        }

        val gamesArr = obj.optJSONArray("gameScores") ?: JSONArray()
        val games = (0 until gamesArr.length()).mapNotNull { idx ->
            val g = gamesArr.optJSONObject(idx) ?: return@mapNotNull null
            val gameId = g.optString("gameId", "")
            if (gameId.isBlank()) return@mapNotNull null
            GameScoreEntity(
                gameId = gameId,
                bestScore = g.optInt("bestScore", 0),
                highestDifficulty = g.optString("highestDifficulty", "EASY"),
                playCount = g.optInt("playCount", 1),
                starsEarned = g.optInt("starsEarned", 0),
                lastPlayedAt = g.optLong("lastPlayedAt", System.currentTimeMillis())
            )
        }

        val attemptsArr = obj.optJSONArray("quizAttempts") ?: JSONArray()
        val attempts = (0 until attemptsArr.length()).mapNotNull { idx ->
            val q = attemptsArr.optJSONObject(idx) ?: return@mapNotNull null
            QuizAttemptEntity(
                unitId = q.optString("unitId", "all"),
                unitTitleEn = q.optString("unitTitleEn", "All Units"),
                unitTitleAr = q.optString("unitTitleAr", "كل الوحدات"),
                modeLabel = q.optString("modeLabel", "ASSESSMENT"),
                score = q.optInt("score", 0),
                totalQuestions = q.optInt("totalQuestions", 1),
                configuredSeconds = q.optInt("configuredSeconds", 120),
                elapsedSeconds = q.optInt("elapsedSeconds", 60),
                autoSubmitted = q.optBoolean("autoSubmitted", false),
                timestamp = q.optLong("timestamp", q.optLong("completedAt", System.currentTimeMillis()))
            )
        }

        val reportsArr = obj.optJSONArray("labReports") ?: JSONArray()
        val reports = (0 until reportsArr.length()).mapNotNull { idx ->
            val r = reportsArr.optJSONObject(idx) ?: return@mapNotNull null
            val title = r.optString("title", "")
            if (title.isBlank()) return@mapNotNull null
            LabReportEntity(
                title = title,
                studentName = r.optString("studentName", ""),
                gradeSection = r.optString("gradeSection", "Grade 10"),
                dateText = r.optString("dateText", ""),
                unitName = r.optString("unitName", ""),
                experimentName = r.optString("experimentName", ""),
                purpose = r.optString("purpose", ""),
                materials = r.optString("materials", ""),
                safety = r.optString("safety", ""),
                procedure = r.optString("procedure", ""),
                hypothesis = r.optString("hypothesis", ""),
                observations = r.optString("observations", ""),
                results = r.optString("results", ""),
                conclusion = r.optString("conclusion", ""),
                analysisQuestions = r.optString("analysisQuestions", ""),
                updatedAt = r.optLong("updatedAt", System.currentTimeMillis())
            )
        }

        val asgArr = obj.optJSONArray("assignments") ?: JSONArray()
        val assignments = (0 until asgArr.length()).mapNotNull { idx ->
            val a = asgArr.optJSONObject(idx) ?: return@mapNotNull null
            val titleEn = a.optString("titleEn", "")
            if (titleEn.isBlank()) return@mapNotNull null
            TeacherAssignmentEntity(
                titleEn = titleEn,
                titleAr = a.optString("titleAr", titleEn),
                unitId = a.optString("unitId", "unit_1"),
                descriptionEn = a.optString("descriptionEn", ""),
                descriptionAr = a.optString("descriptionAr", ""),
                dueDateText = a.optString("dueDateText", ""),
                targetStudentName = a.optString("targetStudentName", "ALL"),
                differentiationTrack = a.optString("differentiationTrack", "STANDARD"),
                attachmentSummary = a.optString("attachmentSummary", ""),
                isSubmitted = a.optBoolean("isSubmitted", false),
                studentSubmissionText = a.optString("studentSubmissionText", ""),
                teacherGrade = a.optString("teacherGrade", ""),
                teacherFeedback = a.optString("teacherFeedback", ""),
                updatedAt = a.optLong("updatedAt", System.currentTimeMillis())
            )
        }

        CloudSyncSnapshot(
            classCode = obj.optString("classCode", "CHEM10A"),
            studentName = obj.optString("studentName", ""),
            teacherName = obj.optString("teacherName", TeacherAttribution.NAME_EN),
            exportedAt = obj.optLong("exportedAt", System.currentTimeMillis()),
            studyNotes = notes,
            gameScores = games,
            quizAttempts = attempts,
            labReports = reports,
            assignments = assignments
        )
    }

    fun parseBackupSummary(jsonRaw: String): Result<String> = runCatching {
        val snap = parseCloudSyncSnapshot(jsonRaw).getOrThrow()
        "Backup verified: ${snap.studyNotes.size} notes, ${snap.gameScores.size} game scores, ${snap.quizAttempts.size} quizzes, ${snap.labReports.size} reports, ${snap.assignments.size} assignments."
    }
}
