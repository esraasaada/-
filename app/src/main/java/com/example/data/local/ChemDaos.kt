package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface UnitDao {
    @Query("SELECT * FROM units ORDER BY orderIndex ASC")
    fun observeAllUnits(): Flow<List<UnitEntity>>

    @Query("SELECT COUNT(*) FROM units")
    suspend fun countUnits(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(units: List<UnitEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUnit(unit: UnitEntity)

    @Query("DELETE FROM units WHERE id = :id")
    suspend fun deleteUnitById(id: String)

    @Query("DELETE FROM units")
    suspend fun clearAll()
}

@Dao
interface LessonDao {
    @Query("SELECT * FROM lessons ORDER BY unitOrder ASC, lessonOrder ASC")
    fun observeAllLessons(): Flow<List<LessonEntity>>

    @Query("SELECT COUNT(*) FROM lessons")
    suspend fun countLessons(): Int

    @Query("SELECT id FROM lessons")
    suspend fun getAllIds(): List<String>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(lessons: List<LessonEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMissing(lessons: List<LessonEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLesson(lesson: LessonEntity)

    @Update
    suspend fun updateLesson(lesson: LessonEntity)

    @Query("DELETE FROM lessons WHERE id = :id")
    suspend fun deleteLessonById(id: String)

    @Query("DELETE FROM lessons")
    suspend fun clearAll()
}

@Dao
interface LessonPlanDao {
    @Query("SELECT * FROM lesson_plans ORDER BY updatedAt DESC")
    fun observeAllPlans(): Flow<List<LessonPlanEntity>>

    @Query("SELECT COUNT(*) FROM lesson_plans")
    suspend fun countPlans(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPlan(plan: LessonPlanEntity): Long

    @Query("DELETE FROM lesson_plans WHERE id = :id")
    suspend fun deletePlanById(id: Long)

    @Query("DELETE FROM lesson_plans")
    suspend fun clearAll()
}

@Dao
interface QuizQuestionDao {
    @Query("SELECT * FROM quiz_questions")
    fun observeAllQuestions(): Flow<List<QuizQuestionEntity>>

    @Query("SELECT COUNT(*) FROM quiz_questions")
    suspend fun countQuestions(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(questions: List<QuizQuestionEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMissing(questions: List<QuizQuestionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuestion(question: QuizQuestionEntity)

    @Query("SELECT COUNT(*) FROM quiz_questions WHERE isCustomByTeacher = 0 AND lessonId = ''")
    suspend fun countUnmappedSeeded(): Int

    @Query(
        "UPDATE quiz_questions SET unitId = :unitId, lessonId = :lessonId, difficultyLevel = :difficultyLevel, dokLevel = :dokLevel, visualAssetId = :visualAssetId WHERE id = :id AND isCustomByTeacher = 0"
    )
    suspend fun syncSeededMetadata(
        id: String,
        unitId: String,
        lessonId: String,
        difficultyLevel: String,
        dokLevel: String,
        visualAssetId: String
    )

    @Query("DELETE FROM quiz_questions WHERE id = :id")
    suspend fun deleteQuestionById(id: String)

    @Query("DELETE FROM quiz_questions")
    suspend fun clearAll()
}

@Dao
interface QuizAttemptDao {
    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    fun observeAllAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempt(attempt: QuizAttemptEntity): Long

    @Query("DELETE FROM quiz_attempts")
    suspend fun clearAll()
}

@Dao
interface LabReportDao {
    @Query("SELECT * FROM lab_reports ORDER BY updatedAt DESC")
    fun observeAllReports(): Flow<List<LabReportEntity>>

    @Query("SELECT COUNT(*) FROM lab_reports")
    suspend fun countReports(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertReport(report: LabReportEntity): Long

    @Query("DELETE FROM lab_reports WHERE id = :id")
    suspend fun deleteReportById(id: Long)

    @Query("DELETE FROM lab_reports")
    suspend fun clearAll()
}

@Dao
interface VirtualLabDao {
    @Query("SELECT * FROM virtual_lab_progress")
    fun observeAllLabs(): Flow<List<VirtualLabProgressEntity>>

    @Query("SELECT * FROM virtual_lab_progress WHERE id = :id LIMIT 1")
    suspend fun getLabById(id: String): VirtualLabProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLabProgress(progress: VirtualLabProgressEntity)

    @Query("DELETE FROM virtual_lab_progress")
    suspend fun clearAll()
}

@Dao
interface StudentProfileDao {
    @Query("SELECT * FROM student_profiles ORDER BY id ASC")
    fun observeAllStudents(): Flow<List<StudentProfileEntity>>

    @Query("SELECT COUNT(*) FROM student_profiles")
    suspend fun countStudents(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStudent(student: StudentProfileEntity): Long

    @Query("UPDATE student_profiles SET isSelected = (id = :selectedId)")
    suspend fun setSelectedStudent(selectedId: Long)

    @Query("DELETE FROM student_profiles WHERE id = :id")
    suspend fun deleteStudentById(id: Long)

    @Query("DELETE FROM student_profiles")
    suspend fun clearAll()
}

@Dao
interface LocalChatDao {
    @Query("SELECT * FROM local_chat_messages ORDER BY timestamp ASC")
    fun observeMessages(): Flow<List<LocalChatMessageEntity>>

    @Query("SELECT COUNT(*) FROM local_chat_messages")
    suspend fun countMessages(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(msg: LocalChatMessageEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(msgs: List<LocalChatMessageEntity>)

    @Query("DELETE FROM local_chat_messages")
    suspend fun clearAll()
}

@Dao
interface LessonStudyNoteDao {
    @Query("SELECT * FROM lesson_study_notes")
    fun observeAllNotes(): Flow<List<LessonStudyNoteEntity>>

    @Query("SELECT * FROM lesson_study_notes WHERE lessonId = :lessonId LIMIT 1")
    suspend fun getByLessonId(lessonId: String): LessonStudyNoteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(note: LessonStudyNoteEntity)

    @Query("DELETE FROM lesson_study_notes")
    suspend fun clearAll()
}

@Dao
interface GameScoreDao {
    @Query("SELECT * FROM game_scores")
    fun observeAllScores(): Flow<List<GameScoreEntity>>

    @Query("SELECT * FROM game_scores WHERE gameId = :gameId LIMIT 1")
    suspend fun getByGameId(gameId: String): GameScoreEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(score: GameScoreEntity)

    @Query("DELETE FROM game_scores")
    suspend fun clearAll()
}

@Dao
interface TeacherAssignmentDao {
    @Query("SELECT * FROM teacher_assignments ORDER BY updatedAt DESC")
    fun observeAllAssignments(): Flow<List<TeacherAssignmentEntity>>

    @Query("SELECT COUNT(*) FROM teacher_assignments")
    suspend fun countAssignments(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(assignment: TeacherAssignmentEntity): Long

    @Query("DELETE FROM teacher_assignments WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM teacher_assignments")
    suspend fun clearAll()
}

@Dao
interface TeacherClassDao {
    @Query("SELECT * FROM teacher_classes ORDER BY id ASC")
    fun observeAllClasses(): Flow<List<TeacherClassEntity>>

    @Query("SELECT COUNT(*) FROM teacher_classes")
    suspend fun countClasses(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: TeacherClassEntity): Long

    @Query("DELETE FROM teacher_classes WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM teacher_classes")
    suspend fun clearAll()
}

@Dao
interface SavedCertificateDao {
    @Query("SELECT * FROM saved_certificates ORDER BY issuedAt DESC")
    fun observeAllCertificates(): Flow<List<SavedCertificateEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(cert: SavedCertificateEntity)

    @Query("DELETE FROM saved_certificates")
    suspend fun clearAll()
}

@Dao
interface DailyChallengeDao {
    @Query("SELECT * FROM daily_challenge_logs ORDER BY completedAt DESC")
    fun observeAllLogs(): Flow<List<DailyChallengeLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(log: DailyChallengeLogEntity)

    @Query("DELETE FROM daily_challenge_logs")
    suspend fun clearAll()
}
