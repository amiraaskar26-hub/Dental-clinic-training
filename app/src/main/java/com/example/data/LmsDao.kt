package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface LmsDao {

    // === USERS ===
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): UserEntity?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    fun getUserById(id: Int): Flow<UserEntity?>

    @Query("SELECT * FROM users ORDER BY registeredAt DESC")
    fun getAllUsers(): Flow<List<UserEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity): Long

    @Update
    suspend fun updateUser(user: UserEntity)

    @Query("DELETE FROM users WHERE id = :id")
    suspend fun deleteUserById(id: Int)


    // === SECTIONS ===
    @Query("SELECT * FROM sections ORDER BY orderIndex ASC")
    fun getAllSections(): Flow<List<SectionEntity>>

    @Query("SELECT * FROM sections ORDER BY orderIndex ASC")
    suspend fun getAllSectionsSync(): List<SectionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSection(section: SectionEntity)

    @Update
    suspend fun updateSection(section: SectionEntity)

    @Query("DELETE FROM sections WHERE id = :id")
    suspend fun deleteSectionById(id: String)


    // === LESSONS ===
    @Query("SELECT * FROM lessons ORDER BY orderIndex ASC")
    fun getAllLessons(): Flow<List<LessonEntity>>

    @Query("SELECT * FROM lessons ORDER BY orderIndex ASC")
    suspend fun getAllLessonsSync(): List<LessonEntity>

    @Query("SELECT * FROM lessons WHERE sectionId = :sectionId ORDER BY orderIndex ASC")
    fun getLessonsBySection(sectionId: String): Flow<List<LessonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLesson(lesson: LessonEntity)

    @Update
    suspend fun updateLesson(lesson: LessonEntity)

    @Query("DELETE FROM lessons WHERE id = :id")
    suspend fun deleteLessonById(id: String)


    // === QUIZ QUESTIONS ===
    @Query("SELECT * FROM quiz_questions WHERE lessonId = :lessonId")
    fun getQuizzesForLesson(lessonId: String): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions WHERE lessonId = :lessonId")
    suspend fun getQuizzesForLessonSync(lessonId: String): List<QuizQuestionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizQuestion(question: QuizQuestionEntity)

    @Query("DELETE FROM quiz_questions WHERE id = :id")
    suspend fun deleteQuizQuestionById(id: String)

    @Query("DELETE FROM quiz_questions WHERE lessonId = :lessonId")
    suspend fun deleteQuizzesByLessonId(lessonId: String)


    // === CHECKLIST ITEMS ===
    @Query("SELECT * FROM checklist_items WHERE lessonId = :lessonId")
    fun getChecklistForLesson(lessonId: String): Flow<List<ChecklistItemEntity>>

    @Query("SELECT * FROM checklist_items WHERE lessonId = :lessonId")
    suspend fun getChecklistForLessonSync(lessonId: String): List<ChecklistItemEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChecklistItem(item: ChecklistItemEntity)

    @Query("DELETE FROM checklist_items WHERE id = :id")
    suspend fun deleteChecklistItemById(id: String)

    @Query("DELETE FROM checklist_items WHERE lessonId = :lessonId")
    suspend fun deleteChecklistsByLessonId(lessonId: String)


    // === TRAINEE PROGRESS ===
    @Query("SELECT * FROM trainee_progress WHERE userId = :userId")
    fun getProgressForUser(userId: Int): Flow<List<TraineeProgressEntity>>

    @Query("SELECT * FROM trainee_progress WHERE userId = :userId")
    suspend fun getProgressForUserSync(userId: Int): List<TraineeProgressEntity>

    @Query("SELECT * FROM trainee_progress WHERE userId = :userId AND lessonId = :lessonId LIMIT 1")
    suspend fun getProgressForUserAndLesson(userId: Int, lessonId: String): TraineeProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: TraineeProgressEntity)


    // === QUIZ SCORES ===
    @Query("SELECT * FROM quiz_scores WHERE userId = :userId ORDER BY completedAt DESC")
    fun getScoresForUser(userId: Int): Flow<List<QuizScoreEntity>>

    @Query("SELECT * FROM quiz_scores WHERE userId = :userId ORDER BY completedAt DESC")
    suspend fun getScoresForUserSync(userId: Int): List<QuizScoreEntity>

    @Query("SELECT * FROM quiz_scores ORDER BY completedAt DESC")
    fun getAllScores(): Flow<List<QuizScoreEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizScore(score: QuizScoreEntity)
}
