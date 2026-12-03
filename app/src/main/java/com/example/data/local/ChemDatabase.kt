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
        LocalChatMessageEntity::class
    ],
    version = 3,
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

    companion object {
        @Volatile
        private var INSTANCE: ChemDatabase? = null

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
                    db.execSQL("ALTER TABLE virtual_lab_progress ADD COLUMN $col TEXT NOT NULL DEFAULT ''")
                }
                db.execSQL("ALTER TABLE virtual_lab_progress ADD COLUMN plannedStepProgress INTEGER NOT NULL DEFAULT 0")
            }
        }

        fun getInstance(context: Context): ChemDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ChemDatabase::class.java,
                    "chemistry_universe.db"
                )
                    .addMigrations(MIGRATION_2_3)
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
