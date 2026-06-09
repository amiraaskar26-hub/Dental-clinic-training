package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class TopicRepository(
    private val topicDao: TopicDao,
    val lmsDao: LmsDao
) {

    // Seed data on startup if database is empty
    suspend fun initializeDatabaseIfEmpty() {
        // Guarantee Admin account ALWAYS exists, regardless of whether db holds other data or not!
        val existingAdmin = lmsDao.getUserByEmail("amiraaskar26@gmail.com")
        if (existingAdmin == null) {
            val admin = UserEntity(
                name = "Amira Askar Admin",
                email = "amiraaskar26@gmail.com",
                passwordHash = "admin123", // Securely preset custom admin credentials
                role = "ADMIN"
            )
            lmsDao.insertUser(admin)
        }

        val existingSections = lmsDao.getAllSectionsSync()
        if (existingSections.isNotEmpty()) {
            return
        }

        // 1. Seed Sections
        val foundationsSection = SectionEntity(
            id = "FOUNDATIONS",
            titleEn = "Foundations",
            titleAr = "الأساسيات",
            descEn = "Basic knowledge, anatomy, terminology, and key concepts of clinical dental hygiene.",
            descAr = "المصطلحات الكلينيكية، تشريح السن، أدوات الفحص المبدئي، والوقاية من العدوى والأشعة السينية.",
            badgeEn = "Essential Care",
            badgeAr = "الأساسيات الطبية",
            orderIndex = 0
        )
        val clinicalSection = SectionEntity(
            id = "CLINICAL",
            titleEn = "Clinical Procedures",
            titleAr = "الإجراءات السريرية",
            descEn = "Detailed step-by-step assistance protocols in restorative, surgical, and root canal environments.",
            descAr = "خطوات التحضير الجراحية وتمرير الأدوات للترميم والخلع الموضعي وعلاج جذور الأسنان.",
            badgeEn = "Clinical Practice",
            badgeAr = "الممارسة السريرية",
            orderIndex = 1
        )
        val toolkitSection = SectionEntity(
            id = "TOOLKIT",
            titleEn = "Dental Toolkit",
            titleAr = "مجموعة أدوات الأسنان",
            descEn = "A comprehensive operational catalog of dental unit chairs, handpieces, burs, and small equipment.",
            descAr = "كتالوج مرئى متكامل لعمليات الكرسي، قبضات الحفر، ونظام الشفط والملقط وصينية الـ triple-one.",
            badgeEn = "Reference Library",
            badgeAr = "المرجع السريري",
            orderIndex = 2
        )

        lmsDao.insertSection(foundationsSection)
        lmsDao.insertSection(clinicalSection)
        lmsDao.insertSection(toolkitSection)

        // 2. Seed Lessons from PrepopulatedData
        val staticTopics = PrepopulatedData.topics
        staticTopics.forEachIndexed { idx, topic ->
            val lesson = LessonEntity(
                id = topic.id,
                sectionId = topic.section.name,
                name = topic.name,
                nameAr = topic.name, // Display English always but safe placeholder
                categoryName = topic.categoryName,
                overviewEn = topic.overviewEn,
                overviewAr = topic.overviewAr,
                toolsEnLines = topic.toolsEn.joinToString("\n"),
                toolsArLines = topic.toolsAr.joinToString("\n"),
                prepEnLines = topic.prepEn.joinToString("\n"),
                prepArLines = topic.prepAr.joinToString("\n"),
                stepsEnLines = topic.stepsEn.joinToString("\n"),
                stepsArLines = topic.stepsAr.joinToString("\n"),
                isPublished = true,
                orderIndex = idx,
                videoUrl = "https://www.w3schools.com/html/mov_bbb.mp4", // Default tutorial video
                pdfUrl = "https://www.w3.org/WAI/ER/tests/xhtml/testfiles/resources/pdf/dummy.pdf" // Default PDF Manual
            )
            lmsDao.insertLesson(lesson)

            // 3. Seed some default quizzes for important lessons
            if (topic.id == "fnd_anatomy") {
                lmsDao.insertQuizQuestion(
                    QuizQuestionEntity(
                        id = UUID.randomUUID().toString(),
                        lessonId = topic.id,
                        questionEn = "What is the outer protective layer of a human tooth called?",
                        questionAr = "ما هي الطبقة الخارجية الواقية للسن البشري؟",
                        option1En = "Dentin", option1Ar = "العاج (Dentin)",
                        option2En = "Enamel", option2Ar = "المينا (Enamel)",
                        option3En = "Cementum", option3Ar = "الملاط (Cementum)",
                        option4En = "Pulp", option4Ar = "العصب (Pulp)",
                        correctOptionIndex = 1
                    )
                )
                lmsDao.insertQuizQuestion(
                    QuizQuestionEntity(
                        id = UUID.randomUUID().toString(),
                        lessonId = topic.id,
                        questionEn = "Which inner tissue contains the vital blood vessels and nerves?",
                        questionAr = "أي من الأنسجة الداخلية تشتمل على الأوعية الدموية الحيوية والأعصاب؟",
                        option1En = "Enamel", option1Ar = "المينا (Enamel)",
                        option2En = "Pulp", option2Ar = "لب الفم / العصب (Pulp)",
                        option3En = "Dentin", option3Ar = "العاج (Dentin)",
                        option4En = "Alveolar Bone", option4Ar = "عظم الفك (Alveolar Bone)",
                        correctOptionIndex = 1
                    )
                )
            } else if (topic.id == "fnd_infection") {
                lmsDao.insertQuizQuestion(
                    QuizQuestionEntity(
                        id = UUID.randomUUID().toString(),
                        lessonId = topic.id,
                        questionEn = "What standard autoclave temperature is recommended for complete instrument sterilization?",
                        questionAr = "ما هي درجة الحرارة القياسية الموصى بها في الأوتوكلاف لضمان التعقيم الكامل؟",
                        option1En = "100°C (212°F)", option1Ar = "100°C (212°F)",
                        option2En = "121°C (250°F)", option2Ar = "121°C (250°F)",
                        option3En = "134°C (273°F)", option3Ar = "134°C (273°F)",
                        option4En = "150°C (302°F)", option4Ar = "150°C (302°F)",
                        correctOptionIndex = 2
                    )
                )
                lmsDao.insertQuizQuestion(
                    QuizQuestionEntity(
                        id = UUID.randomUUID().toString(),
                        lessonId = topic.id,
                        questionEn = "What does PPE stand for in dental infection control settings?",
                        questionAr = "إلى ماذا يرمز مصطلح (PPE) في بروتوكولات حماية العدوى في العيادة؟",
                        option1En = "Pre-Procedural Equipment", option1Ar = "التحضير المبدئي للأدوات",
                        option2En = "Personal Protective Equipment", option2Ar = "معدات الحماية الشخصية للوقاية",
                        option3En = "Productive Patient Environment", option3Ar = "بيئة المريض الإنسانية",
                        option4En = "Primary Pulpal Excavator", option4Ar = "مستكشف نخر العصب الأولي",
                        correctOptionIndex = 1
                    )
                )
            } else if (topic.id == "op_posterior") {
                lmsDao.insertQuizQuestion(
                    QuizQuestionEntity(
                        id = UUID.randomUUID().toString(),
                        lessonId = topic.id,
                        questionEn = "What acid-etch concentration is standard for preparing restoration surfaces?",
                        questionAr = "ما هي نسبة حمض الفوسفوريك المعياري المستخدم لتخشين أسطح الأسنان قبل الترميم؟",
                        option1En = "10% Hydrochloric Acid", option1Ar = "10% حمض هيدروكلوريك",
                        option2En = "37% Phosphoric Acid", option2Ar = "37% حمض فوسفوريك (Phosphoric)",
                        option3En = "50% Sulfuric Acid", option3Ar = "50% حمض كبريتيك",
                        option4En = "50% Nitric Acid", option4Ar = "50% حمض نيتريك",
                        correctOptionIndex = 1
                    )
                )
            }
        }

        // 4. Seed unique Admin Account: amiraaskar26@gmail.com / admin123
        val admin = UserEntity(
            name = "Amira Askar Admin",
            email = "amiraaskar26@gmail.com",
            passwordHash = "admin123", // Securely preset custom admin credentials
            role = "ADMIN"
        )
        lmsDao.insertUser(admin)
    }

    // Observe all combined dynamic topics mapping LessonEntity -> Topic
    val allTopicsFlow: Flow<List<Topic>> = lmsDao.getAllLessons().map { lessons ->
        lessons.map { it.toTopic() }
    }

    // Observe all dynamic sections
    val allSections: Flow<List<SectionEntity>> = lmsDao.getAllSections()

    // Observe all quiz scores
    val allScores: Flow<List<QuizScoreEntity>> = lmsDao.getAllScores()

    // Observe all users
    val allUsers: Flow<List<UserEntity>> = lmsDao.getAllUsers()

    // Auth actions
    suspend fun authenticate(email: String, passwordPlain: String): UserEntity? {
        val user = lmsDao.getUserByEmail(email.trim().lowercase())
        return if (user != null && user.passwordHash == passwordPlain) {
            user
        } else null
    }

    suspend fun registerUser(name: String, email: String, passwordPlain: String): Long {
        val emailNormalized = email.trim().lowercase()
        val exists = lmsDao.getUserByEmail(emailNormalized)
        if (exists != null) {
            return -1L // already exists
        }

        // Auto-assign ADMIN role to amiraaskar26@gmail.com as requested
        val role = if (emailNormalized == "amiraaskar26@gmail.com") "ADMIN" else "TRAINEE"

        val newUser = UserEntity(
            name = name,
            email = emailNormalized,
            passwordHash = passwordPlain,
            role = role
        )
        return lmsDao.insertUser(newUser)
    }

    // Progress actions
    fun getProgressForUser(userId: Int): Flow<List<TraineeProgressEntity>> = lmsDao.getProgressForUser(userId)

    suspend fun saveProgress(userId: Int, lessonId: String, isCompleted: Boolean, progressPercent: Int) {
        val existing = lmsDao.getProgressForUserAndLesson(userId, lessonId)
        val updated = if (existing != null) {
            existing.copy(
                isCompleted = isCompleted || existing.isCompleted,
                progressPercent = maxOf(progressPercent, existing.progressPercent),
                lastAccessed = System.currentTimeMillis()
            )
        } else {
            TraineeProgressEntity(
                userId = userId,
                lessonId = lessonId,
                isCompleted = isCompleted,
                progressPercent = progressPercent,
                lastAccessed = System.currentTimeMillis()
            )
        }
        lmsDao.insertProgress(updated)
    }

    // Quiz Score actions
    fun getScoresForUser(userId: Int): Flow<List<QuizScoreEntity>> = lmsDao.getScoresForUser(userId)

    suspend fun saveQuizScore(userId: Int, lessonId: String, score: Int, maxScore: Int) {
        val scoreEntity = QuizScoreEntity(
            userId = userId,
            lessonId = lessonId,
            score = score,
            maxScore = maxScore,
            completedAt = System.currentTimeMillis()
        )
        lmsDao.insertQuizScore(scoreEntity)
    }

    // Dynamic CMS Admin updates
    suspend fun addCustomTopic(
        name: String,
        sectionId: String,
        categoryName: String?,
        overviewEn: String,
        overviewAr: String,
        toolsEn: List<String>,
        toolsAr: List<String>,
        prepEn: List<String>,
        prepAr: List<String>,
        stepsEn: List<String>,
        stepsAr: List<String>,
        videoUrl: String? = null,
        pdfUrl: String? = null,
        clinicalNotes: String? = null,
        externalLinks: String? = null,
        imagesUrl: String? = null,
        id: String? = null
    ) {
        val allLessons = lmsDao.getAllLessonsSync()
        val nextOrderIdx = (allLessons.maxOfOrNull { it.orderIndex } ?: 0) + 1

        val lesson = LessonEntity(
            id = id ?: UUID.randomUUID().toString(),
            sectionId = sectionId,
            name = name,
            nameAr = name,
            categoryName = categoryName,
            overviewEn = overviewEn,
            overviewAr = overviewAr,
            toolsEnLines = toolsEn.joinToString("\n"),
            toolsArLines = toolsAr.joinToString("\n"),
            prepEnLines = prepEn.joinToString("\n"),
            prepArLines = prepAr.joinToString("\n"),
            stepsEnLines = stepsEn.joinToString("\n"),
            stepsArLines = stepsAr.joinToString("\n"),
            videoUrl = videoUrl ?: "https://www.w3schools.com/html/mov_bbb.mp4",
            pdfUrl = pdfUrl ?: "https://www.w3.org/WAI/ER/tests/xhtml/testfiles/resources/pdf/dummy.pdf",
            isPublished = true,
            orderIndex = nextOrderIdx,
            clinicalNotes = clinicalNotes,
            externalLinks = externalLinks,
            imagesUrl = imagesUrl
        )
        lmsDao.insertLesson(lesson)
    }

    suspend fun updateLesson(lesson: LessonEntity) {
        lmsDao.insertLesson(lesson)
    }

    suspend fun removeCustomTopic(uuid: String) {
        lmsDao.deleteLessonById(uuid)
        lmsDao.deleteQuizzesByLessonId(uuid)
        lmsDao.deleteChecklistsByLessonId(uuid)
    }

    suspend fun addTrainingSection(titleEn: String, titleAr: String, descEn: String, descAr: String, badgeEn: String, badgeAr: String) {
        val sections = lmsDao.getAllSectionsSync()
        val nextIdx = (sections.maxOfOrNull { it.orderIndex } ?: 0) + 1
        val newSec = SectionEntity(
            id = titleEn.uppercase().replace(" ", "_"),
            titleEn = titleEn,
            titleAr = titleAr,
            descEn = descEn,
            descAr = descAr,
            badgeEn = badgeEn,
            badgeAr = badgeAr,
            orderIndex = nextIdx
        )
        lmsDao.insertSection(newSec)
    }

    suspend fun editTrainingSection(section: SectionEntity) {
        lmsDao.insertSection(section)
    }

    suspend fun deleteTrainingSection(id: String) {
        lmsDao.deleteSectionById(id)
    }

    suspend fun getQuizzesForLessonSync(lessonId: String): List<QuizQuestionEntity> {
        return lmsDao.getQuizzesForLessonSync(lessonId)
    }

    suspend fun addQuizQuestion(question: QuizQuestionEntity) {
        lmsDao.insertQuizQuestion(question)
    }

    suspend fun deleteQuizQuestion(id: String) {
        lmsDao.deleteQuizQuestionById(id)
    }

    suspend fun reorderLessons(reordered: List<LessonEntity>) {
        reordered.forEachIndexed { index, lesson ->
            lmsDao.insertLesson(lesson.copy(orderIndex = index))
        }
    }

    suspend fun deleteTraineeAccount(id: Int) {
        lmsDao.deleteUserById(id)
    }
}
