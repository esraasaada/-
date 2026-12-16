package com.example.data.repository

import com.example.data.local.ChemDatabase
import com.example.data.local.DailyChallengeLogEntity
import com.example.data.local.GameScoreEntity
import com.example.data.local.LabReportEntity
import com.example.data.local.LessonEntity
import com.example.data.local.LessonPlanEntity
import com.example.data.local.LessonStudyNoteEntity
import com.example.data.local.LocalChatMessageEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.SavedCertificateEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.local.TeacherClassEntity
import com.example.data.local.UnitEntity
import com.example.data.local.VirtualLabProgressEntity
import com.example.domain.model.ChemSeedData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ChemRepository(private val db: ChemDatabase) {
    val units: Flow<List<UnitEntity>> = db.unitDao().observeAllUnits()
    val lessons: Flow<List<LessonEntity>> = db.lessonDao().observeAllLessons()
    val lessonPlans: Flow<List<LessonPlanEntity>> = db.lessonPlanDao().observeAllPlans()
    val quizQuestions: Flow<List<QuizQuestionEntity>> = db.quizQuestionDao().observeAllQuestions()
    val quizAttempts: Flow<List<QuizAttemptEntity>> = db.quizAttemptDao().observeAllAttempts()
    val labReports: Flow<List<LabReportEntity>> = db.labReportDao().observeAllReports()
    val virtualLabs: Flow<List<VirtualLabProgressEntity>> = db.virtualLabDao().observeAllLabs()
    val students: Flow<List<StudentProfileEntity>> = db.studentProfileDao().observeAllStudents()
    val chatMessages: Flow<List<LocalChatMessageEntity>> = db.localChatDao().observeMessages()

    // v4 New Flows
    val studyNotes: Flow<List<LessonStudyNoteEntity>> = db.lessonStudyNoteDao().observeAllNotes()
    val gameScores: Flow<List<GameScoreEntity>> = db.gameScoreDao().observeAllScores()
    val assignments: Flow<List<TeacherAssignmentEntity>> = db.teacherAssignmentDao().observeAllAssignments()
    val teacherClasses: Flow<List<TeacherClassEntity>> = db.teacherClassDao().observeAllClasses()
    val savedCertificates: Flow<List<SavedCertificateEntity>> = db.savedCertificateDao().observeAllCertificates()
    val dailyChallenges: Flow<List<DailyChallengeLogEntity>> = db.dailyChallengeDao().observeAllLogs()

    /**
     * Non-destructive upgrade & seeding: uses insertMissing (IGNORE) so existing user
     * completions and custom edits are never wiped while newly introduced units, lessons,
     * quiz items, classes, and assignments appear immediately on v3 -> v4 upgrade.
     */
    suspend fun ensureSeeded() {
        db.unitDao().insertAll(ChemSeedData.initialUnits)
        db.lessonDao().insertMissing(ChemSeedData.initialLessons)
        db.quizQuestionDao().insertMissing(ChemSeedData.initialQuizQuestions)
        if (db.quizQuestionDao().countUnmappedSeeded() > 0) {
            ChemSeedData.initialQuizQuestions.forEach { q ->
                if (q.lessonId.isNotBlank()) {
                    db.quizQuestionDao().syncSeededMetadata(
                        id = q.id,
                        unitId = q.unitId,
                        lessonId = q.lessonId,
                        difficultyLevel = q.difficultyLevel,
                        dokLevel = q.dokLevel,
                        visualAssetId = q.visualAssetId
                    )
                }
            }
        }

        if (db.lessonPlanDao().countPlans() == 0) {
            ChemSeedData.initialLessonPlans.forEach { db.lessonPlanDao().upsertPlan(it) }
        }
        if (db.labReportDao().countReports() == 0) {
            db.labReportDao().upsertReport(ChemSeedData.initialLabReport)
        }
        ChemSeedData.initialVirtualLabs.forEach { seed ->
            if (db.virtualLabDao().getLabById(seed.id) == null) {
                db.virtualLabDao().upsertLabProgress(seed)
            }
        }
        if (db.studentProfileDao().countStudents() == 0) {
            ChemSeedData.initialStudents.forEach { db.studentProfileDao().upsertStudent(it) }
        }
        if (db.localChatDao().countMessages() == 0) {
            db.localChatDao().insertAll(ChemSeedData.initialChatMessages)
        }
        if (db.teacherClassDao().countClasses() == 0) {
            ChemSeedData.initialClasses.forEach { db.teacherClassDao().upsert(it) }
        }
        if (db.teacherAssignmentDao().countAssignments() == 0) {
            ChemSeedData.initialAssignments.forEach { db.teacherAssignmentDao().upsert(it) }
        }
        migrateLegacyTeacherNames()
    }

    private fun migrateLegacyTeacherNames() {
        runCatching {
            val sqlDb = db.openHelper.writableDatabase
            sqlDb.execSQL(
                "UPDATE teacher_classes SET teacherNotes = 'Prepared by: Mrs. Israa Abu Saada' WHERE teacherNotes LIKE '%Faraj%' OR teacherNotes LIKE '%فرج%'"
            )
            sqlDb.execSQL(
                "UPDATE teacher_assignments SET teacherFeedback = 'Excellent neutron calculations! Keep going — Mrs. Israa Abu Saada' WHERE teacherFeedback LIKE '%Faraj%' OR teacherFeedback LIKE '%فرج%'"
            )
            sqlDb.execSQL(
                "UPDATE local_chat_messages SET senderName = 'Mrs. Israa Abu Saada' WHERE senderName LIKE '%Faraj%' OR senderName LIKE '%فرج%'"
            )
            sqlDb.execSQL(
                "UPDATE saved_certificates SET teacherName = 'Mrs. Israa Abu Saada' WHERE teacherName LIKE '%Faraj%' OR teacherName LIKE '%فرج%'"
            )
        }
    }

    suspend fun resetAllData() {
        db.unitDao().clearAll()
        db.lessonDao().clearAll()
        db.lessonPlanDao().clearAll()
        db.quizQuestionDao().clearAll()
        db.quizAttemptDao().clearAll()
        db.labReportDao().clearAll()
        db.virtualLabDao().clearAll()
        db.studentProfileDao().clearAll()
        db.localChatDao().clearAll()
        db.lessonStudyNoteDao().clearAll()
        db.gameScoreDao().clearAll()
        db.teacherAssignmentDao().clearAll()
        db.teacherClassDao().clearAll()
        db.savedCertificateDao().clearAll()
        db.dailyChallengeDao().clearAll()
        ensureSeeded()
    }

    // Units CRUD + reorder
    suspend fun upsertUnit(unit: UnitEntity) {
        db.unitDao().upsertUnit(unit.copy(updatedAt = System.currentTimeMillis()))
    }

    suspend fun deleteUnit(id: String) {
        db.unitDao().deleteUnitById(id)
    }

    suspend fun swapUnitOrder(a: UnitEntity, b: UnitEntity) {
        db.unitDao().upsertUnit(a.copy(orderIndex = b.orderIndex, updatedAt = System.currentTimeMillis()))
        db.unitDao().upsertUnit(b.copy(orderIndex = a.orderIndex, updatedAt = System.currentTimeMillis()))
    }

    // Lessons CRUD + progress
    suspend fun toggleLessonCompletion(lesson: LessonEntity) {
        db.lessonDao().updateLesson(
            lesson.copy(isCompleted = !lesson.isCompleted, updatedAt = System.currentTimeMillis())
        )
    }

    suspend fun markLessonActivityCompleted(lesson: LessonEntity) {
        db.lessonDao().updateLesson(
            lesson.copy(activityCompleted = true, isCompleted = true, updatedAt = System.currentTimeMillis())
        )
    }

    suspend fun upsertLesson(lesson: LessonEntity) {
        db.lessonDao().upsertLesson(lesson.copy(updatedAt = System.currentTimeMillis()))
    }

    suspend fun swapLessonOrder(a: LessonEntity, b: LessonEntity) {
        db.lessonDao().upsertLesson(a.copy(lessonOrder = b.lessonOrder, updatedAt = System.currentTimeMillis()))
        db.lessonDao().upsertLesson(b.copy(lessonOrder = a.lessonOrder, updatedAt = System.currentTimeMillis()))
    }

    suspend fun deleteLesson(id: String) {
        db.lessonDao().deleteLessonById(id)
    }

    // Study Notes / Bookmarks / Highlights
    suspend fun upsertStudyNote(note: LessonStudyNoteEntity) {
        db.lessonStudyNoteDao().upsert(note.copy(updatedAt = System.currentTimeMillis()))
    }

    // Game Scores
    suspend fun recordGameScore(
        gameId: String,
        difficulty: String,
        score: Int,
        maxScore: Int,
        @Suppress("UNUSED_PARAMETER") timeTakenSeconds: Int
    ) {
        val existing = db.gameScoreDao().getByGameId(gameId)
        val pct = if (maxScore > 0) (score * 100) / maxScore else 0
        val stars = when {
            pct >= 90 -> 3
            pct >= 60 -> 2
            score > 0 -> 1
            else -> 0
        }
        db.gameScoreDao().upsert(
            GameScoreEntity(
                gameId = gameId,
                bestScore = maxOf(existing?.bestScore ?: 0, score),
                highestDifficulty = difficulty,
                playCount = (existing?.playCount ?: 0) + 1,
                starsEarned = maxOf(existing?.starsEarned ?: 0, stars),
                lastPlayedAt = System.currentTimeMillis()
            )
        )
    }

    // Lesson Plans CRUD
    suspend fun upsertLessonPlan(plan: LessonPlanEntity) {
        db.lessonPlanDao().upsertPlan(plan.copy(updatedAt = System.currentTimeMillis()))
    }

    suspend fun deleteLessonPlan(id: Long) {
        db.lessonPlanDao().deletePlanById(id)
    }

    // Quiz Questions + Attempts
    suspend fun upsertQuizQuestion(q: QuizQuestionEntity) {
        db.quizQuestionDao().upsertQuestion(q)
    }

    suspend fun deleteQuizQuestion(id: String) {
        db.quizQuestionDao().deleteQuestionById(id)
    }

    suspend fun recordQuizAttempt(attempt: QuizAttemptEntity) {
        db.quizAttemptDao().insertAttempt(attempt)
    }

    // Lab Reports
    suspend fun saveLabReport(report: LabReportEntity): Long {
        return db.labReportDao().upsertReport(report.copy(updatedAt = System.currentTimeMillis()))
    }

    suspend fun deleteLabReport(id: Long) {
        db.labReportDao().deleteReportById(id)
    }

    // Dual & 20-Experiment Virtual Labs
    suspend fun updateVirtualLabProgress(
        labId: String,
        transform: (VirtualLabProgressEntity) -> VirtualLabProgressEntity
    ) {
        val current = db.virtualLabDao().getLabById(labId) ?: VirtualLabProgressEntity(id = labId)
        val updated = transform(current).copy(updatedAt = System.currentTimeMillis())
        db.virtualLabDao().upsertLabProgress(updated)
    }

    // Local Student Roster
    suspend fun upsertStudent(student: StudentProfileEntity) {
        db.studentProfileDao().upsertStudent(student)
    }

    suspend fun selectStudent(id: Long) {
        db.studentProfileDao().setSelectedStudent(id)
    }

    suspend fun deleteStudent(id: Long) {
        db.studentProfileDao().deleteStudentById(id)
    }

    // Teacher Classes & Assignments
    suspend fun upsertClass(teacherClass: TeacherClassEntity) {
        db.teacherClassDao().upsert(teacherClass)
    }

    suspend fun deleteClass(id: Long) {
        db.teacherClassDao().deleteById(id)
    }

    suspend fun upsertAssignment(assignment: TeacherAssignmentEntity) {
        db.teacherAssignmentDao().upsert(assignment.copy(updatedAt = System.currentTimeMillis()))
    }

    suspend fun deleteAssignment(id: Long) {
        db.teacherAssignmentDao().deleteById(id)
    }

    // Certificates & Daily Challenges
    suspend fun saveCertificateRecord(cert: SavedCertificateEntity) {
        db.savedCertificateDao().upsert(cert)
    }

    suspend fun logDailyChallenge(questionId: String, answeredCorrectly: Boolean, xpAwarded: Int) {
        val todayKey = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        db.dailyChallengeDao().upsert(
            DailyChallengeLogEntity(
                dateKey = todayKey,
                questionId = questionId,
                isCorrect = answeredCorrectly,
                xpAwarded = xpAwarded
            )
        )
    }

    // Local Chat
    suspend fun sendLocalMessage(senderName: String, senderRole: String, text: String) {
        if (text.isBlank()) return
        db.localChatDao().insertMessage(
            LocalChatMessageEntity(
                senderName = senderName,
                senderRole = senderRole,
                messageText = text.trim()
            )
        )
    }

    suspend fun applyCloudSyncSnapshot(snapshot: com.example.utils.CloudSyncSnapshot): Int {
        var mergedCount = 0

        val existingNotes = db.lessonStudyNoteDao().observeAllNotes().first().associateBy { it.lessonId }
        snapshot.studyNotes.forEach { incoming ->
            val current = existingNotes[incoming.lessonId]
            if (current == null || incoming.updatedAt > current.updatedAt) {
                db.lessonStudyNoteDao().upsert(incoming)
                mergedCount++
            }
        }

        snapshot.gameScores.forEach { incoming ->
            val current = db.gameScoreDao().getByGameId(incoming.gameId)
            if (current == null || incoming.bestScore > current.bestScore || incoming.starsEarned > current.starsEarned) {
                db.gameScoreDao().upsert(
                    incoming.copy(
                        bestScore = maxOf(current?.bestScore ?: 0, incoming.bestScore),
                        starsEarned = maxOf(current?.starsEarned ?: 0, incoming.starsEarned),
                        playCount = maxOf(current?.playCount ?: 0, incoming.playCount)
                    )
                )
                mergedCount++
            }
        }

        val existingAttempts = db.quizAttemptDao().observeAllAttempts().first()
            .map { "${it.unitId}|${it.timestamp}|${it.score}" }
            .toSet()
        snapshot.quizAttempts.forEach { attempt ->
            val key = "${attempt.unitId}|${attempt.timestamp}|${attempt.score}"
            if (key !in existingAttempts) {
                db.quizAttemptDao().insertAttempt(attempt.copy(id = 0))
                mergedCount++
            }
        }

        val existingReports = db.labReportDao().observeAllReports().first()
            .map { "${it.title}|${it.dateText}|${it.studentName}" }
            .toSet()
        snapshot.labReports.forEach { report ->
            val key = "${report.title}|${report.dateText}|${report.studentName}"
            if (key !in existingReports) {
                db.labReportDao().upsertReport(report.copy(id = 0))
                mergedCount++
            }
        }

        val existingAssignments = db.teacherAssignmentDao().observeAllAssignments().first()
            .associateBy { "${it.titleEn}|${it.unitId}|${it.targetStudentName}" }
        snapshot.assignments.forEach { incoming ->
            val key = "${incoming.titleEn}|${incoming.unitId}|${incoming.targetStudentName}"
            val current = existingAssignments[key]
            if (current == null) {
                db.teacherAssignmentDao().upsert(incoming.copy(id = 0))
                mergedCount++
            } else if (incoming.updatedAt > current.updatedAt) {
                db.teacherAssignmentDao().upsert(incoming.copy(id = current.id))
                mergedCount++
            }
        }

        return mergedCount
    }
}
