package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class Section {
    FOUNDATIONS,
    CLINICAL,
    TOOLKIT
}

data class Topic(
    val id: String,
    val name: String, // Always kept in English as requested
    val section: Section,
    val categoryName: String?, // Category name like "Operative Dentistry", "Endodontics", etc.
    val overviewEn: String,
    val overviewAr: String,
    val toolsEn: List<String>,
    val toolsAr: List<String>,
    val prepEn: List<String>,
    val prepAr: List<String>,
    val stepsEn: List<String>,
    val stepsAr: List<String>,
    val isCustom: Boolean = false,
    val isPublished: Boolean = true,
    val orderIndex: Int = 0,
    val videoUrl: String? = null,
    val pdfUrl: String? = null,
    val clinicalNotes: String? = null,
    val externalLinks: String? = null,
    val imagesUrl: String? = null
)

@Entity(tableName = "custom_topics")
data class CustomTopicEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val uuid: String,
    val name: String,
    val sectionStr: String, // "FOUNDATIONS", "CLINICAL", "TOOLKIT"
    val categoryName: String?,
    val overviewEn: String,
    val overviewAr: String,
    val toolsEnLines: String, // Joined with newlines
    val toolsArLines: String,
    val prepEnLines: String,
    val prepArLines: String,
    val stepsEnLines: String,
    val stepsArLines: String
) {
    fun toTopic(): Topic {
        return Topic(
            id = uuid,
            name = name,
            section = try { Section.valueOf(sectionStr) } catch(e: Exception) { Section.CLINICAL },
            categoryName = categoryName,
            overviewEn = overviewEn,
            overviewAr = overviewAr,
            toolsEn = toolsEnLines.split("\n").filter { it.isNotBlank() },
            toolsAr = toolsArLines.split("\n").filter { it.isNotBlank() },
            prepEn = prepEnLines.split("\n").filter { it.isNotBlank() },
            prepAr = prepArLines.split("\n").filter { it.isNotBlank() },
            stepsEn = stepsEnLines.split("\n").filter { it.isNotBlank() },
            stepsAr = stepsArLines.split("\n").filter { it.isNotBlank() },
            isCustom = true
        )
    }
}
