package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "units")
data class UnitEntity(
    @PrimaryKey val id: String,
    val orderIndex: Int,
    val titleEn: String,
    val titleAr: String,
    val subtitleEn: String,
    val subtitleAr: String,
    val summaryEn: String,
    val summaryAr: String,
    val formulaBadge: String,
    val isCustomByTeacher: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "lessons")
data class LessonEntity(
    @PrimaryKey val id: String,
    val unitId: String,
    val unitOrder: Int,
    val lessonOrder: Int,
    val titleEn: String,
    val titleAr: String,
    val objectivesEn: String,
    val objectivesAr: String,
    val vocabularyEn: String,
    val vocabularyAr: String,
    val summaryEn: String,
    val summaryAr: String,
    val contentEn: String,
    val contentAr: String,
    val keyEquation: String,
    val reviewEn: String,
    val reviewAr: String,
    val activityPromptEn: String,
    val activityPromptAr: String,
    val activityQuestionEn: String,
    val activityQuestionAr: String,
    val activityOptionsEn: String,
    val activityOptionsAr: String,
    val activityCorrectIndex: Int,
    val isCompleted: Boolean = false,
    val activityCompleted: Boolean = false,
    val isCustomByTeacher: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "lesson_plans")
data class LessonPlanEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val unitId: String,
    val topicTitle: String,
    val learningObjectives: String,
    val keyVocabulary: String,
    val lessonSteps: String,
    val teachingResources: String,
    val studentActivities: String,
    val differentiation: String,
    val formativeAssessment: String,
    val safetyNotes: String,
    val uaeConnection: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_questions")
data class QuizQuestionEntity(
    @PrimaryKey val id: String,
    val unitId: String,
    val questionType: String, // MCQ, TRUE_FALSE, MATCHING, SHORT_ANSWER
    val questionEn: String,
    val questionAr: String,
    val optionsEn: String, // pipe-separated
    val optionsAr: String, // pipe-separated
    val correctAnswer: String, // index string for MCQ/TF, or matching pairs / keyword for short answer
    val explanationEn: String,
    val explanationAr: String,
    val isCustomByTeacher: Boolean = false
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val unitId: String,
    val unitTitleEn: String,
    val unitTitleAr: String,
    val modeLabel: String,
    val score: Int,
    val totalQuestions: Int,
    val configuredSeconds: Int,
    val elapsedSeconds: Int,
    val autoSubmitted: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "lab_reports")
data class LabReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val studentName: String,
    val gradeSection: String,
    val dateText: String,
    val unitName: String,
    val experimentName: String,
    val purpose: String,
    val materials: String,
    val safety: String,
    val procedure: String,
    val hypothesis: String,
    val observations: String,
    val results: String,
    val conclusion: String,
    val analysisQuestions: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "virtual_lab_progress")
data class VirtualLabProgressEntity(
    @PrimaryKey val id: String, // "vinegar_baking_soda" or "indicators_dissolving"
    val studentObjective: String = "",
    val predictionChoice: Int = -1,
    val studentPrediction: String = "",
    val predictionReasoning: String = "",
    val selectedMaterials: String = "",
    val selectedStepsOrder: String = "",
    val independentVar: String = "",
    val dependentVar: String = "",
    val controlledVar: String = "",
    val safetyAcknowledged: Boolean = false,
    val completedStepsMask: Int = 0,
    val plannedStepProgress: Int = 0,
    val observationNotes: String = "",
    val recordedMeasurements: String = "",
    val predictionComparison: String = "",
    val evidenceExplanation: String = "",
    val studentConclusion: String = "",
    val errorOrImprovement: String = "",
    val paramA: Int = 100, // e.g., vinegarMl or waterMl
    val paramB: Int = 10,  // e.g., bakingSodaGrams or indicatorMode
    val reactionRunCount: Int = 0,
    val lastMeasuredTemp: String = "",
    val lastMeasuredPh: String = "",
    val lastMeasuredPrimary: String = "",
    val isCompleted: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "student_profiles")
data class StudentProfileEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val gradeSection: String,
    val localNotes: String = "",
    val xpBonus: Int = 0,
    val isSelected: Boolean = false
)

@Entity(tableName = "local_chat_messages")
data class LocalChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val senderName: String,
    val senderRole: String, // "TEACHER" or "STUDENT"
    val messageText: String,
    val timestamp: Long = System.currentTimeMillis()
)
