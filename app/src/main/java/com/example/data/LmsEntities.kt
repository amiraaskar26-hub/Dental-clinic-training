package com.example.data

import androidx.room.*

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val email: String,
    val name: String,
    val passwordHash: String,
    val role: String, // "ADMIN" or "TRAINEE"
    val registeredAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "sections")
data class SectionEntity(
    @PrimaryKey val id: String, // "FOUNDATIONS", "CLINICAL", "TOOLKIT", or uuid
    val titleEn: String,
    val titleAr: String,
    val descEn: String,
    val descAr: String,
    val badgeEn: String,
    val badgeAr: String,
    val orderIndex: Int = 0
)

@Entity(tableName = "lessons")
data class LessonEntity(
    @PrimaryKey val id: String,
    val sectionId: String,
    val name: String,
    val nameAr: String?,
    val categoryName: String?,
    val overviewEn: String,
    val overviewAr: String,
    val toolsEnLines: String,
    val toolsArLines: String,
    val prepEnLines: String,
    val prepArLines: String,
    val stepsEnLines: String,
    val stepsArLines: String,
    val videoUrl: String? = null,
    val pdfUrl: String? = null,
    val isPublished: Boolean = true,
    val orderIndex: Int = 0,
    val clinicalNotes: String? = null,
    val externalLinks: String? = null,
    val imagesUrl: String? = null
) {
    fun toTopic(): Topic {
        return Topic(
            id = id,
            name = name,
            section = try { Section.valueOf(sectionId) } catch(e: Exception) { Section.CLINICAL },
            categoryName = categoryName,
            overviewEn = overviewEn,
            overviewAr = overviewAr,
            toolsEn = toolsEnLines.split("\n").filter { it.isNotBlank() },
            toolsAr = toolsArLines.split("\n").filter { it.isNotBlank() },
            prepEn = prepEnLines.split("\n").filter { it.isNotBlank() },
            prepAr = prepArLines.split("\n").filter { it.isNotBlank() },
            stepsEn = stepsEnLines.split("\n").filter { it.isNotBlank() },
            stepsAr = stepsArLines.split("\n").filter { it.isNotBlank() },
            isCustom = true,
            isPublished = isPublished,
            orderIndex = orderIndex,
            videoUrl = videoUrl,
            pdfUrl = pdfUrl,
            clinicalNotes = clinicalNotes,
            externalLinks = externalLinks,
            imagesUrl = imagesUrl
        )
    }
}

@Entity(tableName = "quiz_questions")
data class QuizQuestionEntity(
    @PrimaryKey val id: String,
    val lessonId: String,
    val questionEn: String,
    val questionAr: String,
    val option1En: String,
    val option1Ar: String,
    val option2En: String,
    val option2Ar: String,
    val option3En: String,
    val option3Ar: String,
    val option4En: String,
    val option4Ar: String,
    val correctOptionIndex: Int // 0, 1, 2, or 3
)

@Entity(tableName = "checklist_items")
data class ChecklistItemEntity(
    @PrimaryKey val id: String,
    val lessonId: String,
    val textEn: String,
    val textAr: String
)

@Entity(tableName = "trainee_progress")
data class TraineeProgressEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val lessonId: String,
    val isCompleted: Boolean = false,
    val progressPercent: Int = 0,
    val lastAccessed: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_scores")
data class QuizScoreEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val lessonId: String,
    val score: Int,
    val maxScore: Int,
    val completedAt: Long = System.currentTimeMillis()
)
