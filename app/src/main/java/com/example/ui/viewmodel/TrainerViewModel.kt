package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class AppScreen {
    LOGIN,
    REGISTER,
    HOME,
    FOUNDATIONS,
    CLINICAL,
    TOOLKIT,
    SETTINGS,
    TOPIC_DETAIL,
    ADMIN_DASHBOARD,
    CERTIFICATE
}

class TrainerViewModel(val repository: TopicRepository) : ViewModel() {

    // Initialize Seeding on startup
    init {
        viewModelScope.launch {
            repository.initializeDatabaseIfEmpty()
        }
    }

    // Language setting: "en" (English) or "ar" (Arabic / العربية)
    private val _currentLang = MutableStateFlow("en")
    val currentLang: StateFlow<String> = _currentLang.asStateFlow()

    // Current navigation state
    private val _currentScreen = MutableStateFlow(AppScreen.LOGIN)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    // Current logged-in user
    private val _currentUser = MutableStateFlow<UserEntity?>(null)
    val currentUser: StateFlow<UserEntity?> = _currentUser.asStateFlow()

    // Trainee-specific status tracking
    private val _userProgress = MutableStateFlow<List<TraineeProgressEntity>>(emptyList())
    val userProgress: StateFlow<List<TraineeProgressEntity>> = _userProgress.asStateFlow()

    private val _userScores = MutableStateFlow<List<QuizScoreEntity>>(emptyList())
    val userScores: StateFlow<List<QuizScoreEntity>> = _userScores.asStateFlow()

    // Loaded/selected topic for detail view
    private val _selectedTopicId = MutableStateFlow<String?>(null)
    val selectedTopicId: StateFlow<String?> = _selectedTopicId.asStateFlow()

    // Accordion expand/collapse set of category names
    private val _expandedCategories = MutableStateFlow<Set<String>>(
        setOf("Operative Dentistry", "Endodontics", "Oral Surgery", "Dental Devices", "Small Dental Tools & Accessories")
    )
    val expandedCategories: StateFlow<Set<String>> = _expandedCategories.asStateFlow()

    // Real-time search string
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Live streams of LMS database entities
    val allSections: StateFlow<List<SectionEntity>> = repository.allSections
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val allTopics: StateFlow<List<Topic>> = repository.allTopicsFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val allScores: StateFlow<List<QuizScoreEntity>> = repository.allScores
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val allUsers: StateFlow<List<UserEntity>> = repository.allUsers
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Current detailed topic selected
    val selectedTopic: StateFlow<Topic?> = combine(allTopics, _selectedTopicId) { list, id ->
        list.firstOrNull { it.id == id }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    // Current selected topic quizzes
    private val _currentLessonQuizzes = MutableStateFlow<List<QuizQuestionEntity>>(emptyList())
    val currentLessonQuizzes: StateFlow<List<QuizQuestionEntity>> = _currentLessonQuizzes.asStateFlow()

    // Filtered topics based on search query
    val searchResults: StateFlow<List<Topic>> = combine(allTopics, _searchQuery) { list, query ->
        if (query.isBlank()) {
            emptyList()
        } else {
            list.filter { topic ->
                topic.name.contains(query, ignoreCase = true) ||
                (topic.categoryName != null && topic.categoryName.contains(query, ignoreCase = true)) ||
                topic.overviewEn.contains(query, ignoreCase = true) ||
                topic.overviewAr.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun changeLanguage(lang: String) {
        if (lang == "en" || lang == "ar") {
            _currentLang.value = lang
        }
    }

    fun navigateTo(screen: AppScreen, topicId: String? = null) {
        if (topicId != null) {
            _selectedTopicId.value = topicId
            viewModelScope.launch {
                loadLessonQuizzes(topicId)
                // Record progress access for currently logged in user
                _currentUser.value?.let { user ->
                    repository.saveProgress(user.id, topicId, isCompleted = false, progressPercent = 10)
                    loadUserStats(user.id)
                }
            }
        }
        _currentScreen.value = screen
    }

    private suspend fun loadLessonQuizzes(lessonId: String) {
        val list = repository.getQuizzesForLessonSync(lessonId)
        _currentLessonQuizzes.value = list
    }

    fun toggleCategory(category: String) {
        val current = _expandedCategories.value
        _expandedCategories.value = if (current.contains(category)) {
            current - category
        } else {
            current + category
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun clearSearch() {
        _searchQuery.value = ""
    }

    // Authentications
    fun login(email: String, passwordPlain: String, onResult: (Boolean, String?) -> Unit) {
        viewModelScope.launch {
            val user = repository.authenticate(email, passwordPlain)
            if (user != null) {
                _currentUser.value = user
                loadUserStats(user.id)
                if (user.role == "ADMIN") {
                    _currentScreen.value = AppScreen.ADMIN_DASHBOARD
                } else {
                    _currentScreen.value = AppScreen.HOME
                }
                onResult(true, null)
            } else {
                onResult(false, "Invalid email or password.")
            }
        }
    }

    fun register(name: String, email: String, passwordPlain: String, onResult: (Boolean, String?) -> Unit) {
        viewModelScope.launch {
            val res = repository.registerUser(name, email, passwordPlain)
            if (res > 0) {
                // Fetch the registered user and auto login
                val user = repository.authenticate(email, passwordPlain)
                if (user != null) {
                    _currentUser.value = user
                    loadUserStats(user.id)
                    _currentScreen.value = AppScreen.HOME
                }
                onResult(true, null)
            } else {
                onResult(false, "Email address already registered.")
            }
        }
    }

    fun logout() {
        _currentUser.value = null
        _userProgress.value = emptyList()
        _userScores.value = emptyList()
        _currentScreen.value = AppScreen.LOGIN
    }

    fun loadUserStats(userId: Int) {
        viewModelScope.launch {
            repository.getProgressForUser(userId).collect { progress ->
                _userProgress.value = progress
            }
        }
        viewModelScope.launch {
            repository.getScoresForUser(userId).collect { scores ->
                _userScores.value = scores
            }
        }
    }

    // Trainee submissions
    fun completeLesson(lessonId: String) {
        val user = _currentUser.value ?: return
        viewModelScope.launch {
            repository.saveProgress(user.id, lessonId, isCompleted = true, progressPercent = 100)
            loadUserStats(user.id)
        }
    }

    fun submitQuizScore(lessonId: String, score: Int, maxScore: Int) {
        val user = _currentUser.value ?: return
        viewModelScope.launch {
            repository.saveQuizScore(user.id, lessonId, score, maxScore)
            repository.saveProgress(user.id, lessonId, isCompleted = true, progressPercent = 100)
            loadUserStats(user.id)
        }
    }

    // Dynamic CMS modifications for Admin
    fun saveCustomTopic(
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
        id: String? = null,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            repository.addCustomTopic(
                name = name,
                sectionId = sectionId,
                categoryName = categoryName,
                overviewEn = overviewEn,
                overviewAr = overviewAr,
                toolsEn = toolsEn,
                toolsAr = toolsAr,
                prepEn = prepEn,
                prepAr = prepAr,
                stepsEn = stepsEn,
                stepsAr = stepsAr,
                videoUrl = videoUrl,
                pdfUrl = pdfUrl,
                clinicalNotes = clinicalNotes,
                externalLinks = externalLinks,
                imagesUrl = imagesUrl,
                id = id
            )
            onSuccess()
        }
    }

    fun editLesson(lesson: LessonEntity, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.updateLesson(lesson)
            onSuccess()
        }
    }

    fun deleteLesson(uuid: String) {
        viewModelScope.launch {
            repository.removeCustomTopic(uuid)
            if (_selectedTopicId.value == uuid) {
                _selectedTopicId.value = null
                _currentScreen.value = AppScreen.HOME
            }
        }
    }

    // Section controls
    fun createTrainingSection(titleEn: String, titleAr: String, descEn: String, descAr: String, badgeEn: String, badgeAr: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.addTrainingSection(titleEn, titleAr, descEn, descAr, badgeEn, badgeAr)
            onSuccess()
        }
    }

    fun editTrainingSection(section: SectionEntity, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.editTrainingSection(section)
            onSuccess()
        }
    }

    fun deleteTrainingSection(id: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.deleteTrainingSection(id)
            onSuccess()
        }
    }

    fun addQuizToLesson(lessonId: String, question: QuizQuestionEntity, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.addQuizQuestion(question)
            loadLessonQuizzes(lessonId)
            onSuccess()
        }
    }

    fun removeQuizFromLesson(lessonId: String, questionId: String) {
        viewModelScope.launch {
            repository.deleteQuizQuestion(questionId)
            loadLessonQuizzes(lessonId)
        }
    }

    fun updateLessonsOrdering(lessons: List<LessonEntity>) {
        viewModelScope.launch {
            repository.reorderLessons(lessons)
        }
    }

    fun deleteTraineeAccount(id: Int) {
        viewModelScope.launch {
            repository.deleteTraineeAccount(id)
        }
    }
}

class TrainerViewModelFactory(private val repository: TopicRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TrainerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TrainerViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
