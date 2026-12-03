package com.example.data.repository

import com.example.data.local.ChemDatabase
import com.example.data.local.LabReportEntity
import com.example.data.local.LessonEntity
import com.example.data.local.LessonPlanEntity
import com.example.data.local.LocalChatMessageEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.UnitEntity
import com.example.data.local.VirtualLabProgressEntity
import com.example.domain.model.ChemSeedData
import kotlinx.coroutines.flow.Flow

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

    suspend fun ensureSeeded() {
        if (db.unitDao().countUnits() == 0) {
            db.unitDao().insertAll(ChemSeedData.initialUnits)
        }
        if (db.lessonDao().countLessons() == 0) {
            db.lessonDao().insertAll(ChemSeedData.initialLessons)
        }
        if (db.lessonPlanDao().countPlans() == 0) {
            ChemSeedData.initialLessonPlans.forEach { db.lessonPlanDao().upsertPlan(it) }
        }
        if (db.quizQuestionDao().countQuestions() == 0) {
            db.quizQuestionDao().insertAll(ChemSeedData.initialQuizQuestions)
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

    // Dual Virtual Labs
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
}
