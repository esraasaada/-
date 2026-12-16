package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        UnitEntity::class,
        LessonEntity::class,
        LessonPlanEntity::class,
        QuizQuestionEntity::class,
        QuizAttemptEntity::class,
        LabReportEntity::class,
        VirtualLabProgressEntity::class,
        StudentProfileEntity::class,
        LocalChatMessageEntity::class,
        LessonStudyNoteEntity::class,
        GameScoreEntity::class,
        TeacherAssignmentEntity::class,
        TeacherClassEntity::class,
        SavedCertificateEntity::class,
        DailyChallengeLogEntity::class
    ],
    version = 6,
    exportSchema = false
)
abstract class ChemDatabase : RoomDatabase() {
    abstract fun unitDao(): UnitDao
    abstract fun lessonDao(): LessonDao
    abstract fun lessonPlanDao(): LessonPlanDao
    abstract fun quizQuestionDao(): QuizQuestionDao
    abstract fun quizAttemptDao(): QuizAttemptDao
    abstract fun labReportDao(): LabReportDao
    abstract fun virtualLabDao(): VirtualLabDao
    abstract fun studentProfileDao(): StudentProfileDao
    abstract fun localChatDao(): LocalChatDao
    abstract fun lessonStudyNoteDao(): LessonStudyNoteDao
    abstract fun gameScoreDao(): GameScoreDao
    abstract fun teacherAssignmentDao(): TeacherAssignmentDao
    abstract fun teacherClassDao(): TeacherClassDao
    abstract fun savedCertificateDao(): SavedCertificateDao
    abstract fun dailyChallengeDao(): DailyChallengeDao

    companion object {
        @Volatile
        private var INSTANCE: ChemDatabase? = null

        private fun tableHasColumn(db: SupportSQLiteDatabase, table: String, column: String): Boolean {
            db.query("PRAGMA table_info($table)").use { cursor ->
                val nameIndex = cursor.getColumnIndex("name")
                while (cursor.moveToNext()) {
                    if (nameIndex >= 0 && cursor.getString(nameIndex) == column) {
                        return true
                    }
                }
            }
            return false
        }

        private fun addColumnIfMissing(
            db: SupportSQLiteDatabase,
            table: String,
            column: String,
            definition: String
        ) {
            if (!tableHasColumn(db, table, column)) {
                db.execSQL("ALTER TABLE $table ADD COLUMN $column $definition")
            }
        }

        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS student_profiles (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        name TEXT NOT NULL,
                        gradeSection TEXT NOT NULL,
                        localNotes TEXT NOT NULL DEFAULT '',
                        xpBonus INTEGER NOT NULL DEFAULT 0,
                        isSelected INTEGER NOT NULL DEFAULT 0
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS local_chat_messages (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        senderName TEXT NOT NULL,
                        senderRole TEXT NOT NULL,
                        messageText TEXT NOT NULL,
                        timestampMillis INTEGER NOT NULL DEFAULT 0
                    )
                    """.trimIndent()
                )
                addColumnIfMissing(db, "lessons", "activityCompleted", "INTEGER NOT NULL DEFAULT 0")
                addColumnIfMissing(db, "lessons", "updatedAt", "INTEGER NOT NULL DEFAULT 0")
                addColumnIfMissing(db, "units", "updatedAt", "INTEGER NOT NULL DEFAULT 0")
                addColumnIfMissing(db, "quiz_attempts", "autoSubmitted", "INTEGER NOT NULL DEFAULT 0")
            }
        }

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                val textCols = listOf(
                    "studentObjective",
                    "studentPrediction",
                    "predictionReasoning",
                    "selectedMaterials",
                    "selectedStepsOrder",
                    "independentVar",
                    "dependentVar",
                    "controlledVar",
                    "recordedMeasurements",
                    "predictionComparison",
                    "evidenceExplanation",
                    "studentConclusion",
                    "errorOrImprovement",
                    "lastMeasuredTemp",
                    "lastMeasuredPh",
                    "lastMeasuredPrimary"
                )
                textCols.forEach { col ->
                    addColumnIfMissing(db, "virtual_lab_progress", col, "TEXT NOT NULL DEFAULT ''")
                }
                addColumnIfMissing(db, "virtual_lab_progress", "plannedStepProgress", "INTEGER NOT NULL DEFAULT 0")
            }
        }

        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS lesson_study_notes (
                        lessonId TEXT NOT NULL PRIMARY KEY,
                        isBookmarked INTEGER NOT NULL DEFAULT 0,
                        isHighlighted INTEGER NOT NULL DEFAULT 0,
                        personalNote TEXT NOT NULL DEFAULT '',
                        exitTicketDone INTEGER NOT NULL DEFAULT 0,
                        stage5eMask INTEGER NOT NULL DEFAULT 0,
                        updatedAt INTEGER NOT NULL DEFAULT 0
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS game_scores (
                        gameId TEXT NOT NULL PRIMARY KEY,
                        bestScore INTEGER NOT NULL DEFAULT 0,
                        highestDifficulty TEXT NOT NULL DEFAULT 'EASY',
                        playCount INTEGER NOT NULL DEFAULT 0,
                        starsEarned INTEGER NOT NULL DEFAULT 0,
                        lastPlayedAt INTEGER NOT NULL DEFAULT 0
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS teacher_assignments (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        titleEn TEXT NOT NULL,
                        titleAr TEXT NOT NULL,
                        unitId TEXT NOT NULL,
                        descriptionEn TEXT NOT NULL,
                        descriptionAr TEXT NOT NULL,
                        dueDateText TEXT NOT NULL,
                        targetStudentName TEXT NOT NULL DEFAULT 'ALL',
                        differentiationTrack TEXT NOT NULL DEFAULT 'STANDARD',
                        attachmentSummary TEXT NOT NULL DEFAULT '',
                        isSubmitted INTEGER NOT NULL DEFAULT 0,
                        studentSubmissionText TEXT NOT NULL DEFAULT '',
                        teacherGrade TEXT NOT NULL DEFAULT '',
                        teacherFeedback TEXT NOT NULL DEFAULT '',
                        updatedAt INTEGER NOT NULL DEFAULT 0
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS teacher_classes (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        className TEXT NOT NULL,
                        gradeSection TEXT NOT NULL,
                        joinCode TEXT NOT NULL,
                        teacherNotes TEXT NOT NULL DEFAULT '',
                        announcementText TEXT NOT NULL DEFAULT ''
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS saved_certificates (
                        certificateId TEXT NOT NULL PRIMARY KEY,
                        studentName TEXT NOT NULL,
                        teacherName TEXT NOT NULL,
                        achievementTitle TEXT NOT NULL,
                        scoreSummary TEXT NOT NULL,
                        dateText TEXT NOT NULL,
                        issuedAt INTEGER NOT NULL DEFAULT 0
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS daily_challenge_logs (
                        dateKey TEXT NOT NULL PRIMARY KEY,
                        questionId TEXT NOT NULL,
                        isCorrect INTEGER NOT NULL DEFAULT 0,
                        xpAwarded INTEGER NOT NULL DEFAULT 0,
                        completedAt INTEGER NOT NULL DEFAULT 0
                    )
                    """.trimIndent()
                )
            }
        }

        val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                addColumnIfMissing(db, "lesson_study_notes", "lastPageIndex", "INTEGER NOT NULL DEFAULT 0")
            }
        }

        val MIGRATION_5_6 = object : Migration(5, 6) {
            override fun migrate(db: SupportSQLiteDatabase) {
                addColumnIfMissing(db, "quiz_questions", "lessonId", "TEXT NOT NULL DEFAULT ''")
                addColumnIfMissing(db, "quiz_questions", "difficultyLevel", "TEXT NOT NULL DEFAULT 'MEDIUM'")
                addColumnIfMissing(db, "quiz_questions", "dokLevel", "TEXT NOT NULL DEFAULT 'DOK2'")
                addColumnIfMissing(db, "quiz_questions", "visualAssetId", "TEXT NOT NULL DEFAULT ''")
            }
        }

        val ALL_MIGRATIONS = arrayOf(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5, MIGRATION_5_6)

        fun getInstance(context: Context): ChemDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ChemDatabase::class.java,
                    "chemistry_universe.db"
                )
                    .addMigrations(*ALL_MIGRATIONS)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
