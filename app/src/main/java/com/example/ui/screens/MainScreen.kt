package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.*
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.TrainerViewModel
import com.example.ui.components.*

// Centralized bilingual UI strings
private val UI_STRINGS = mapOf(
    "en" to mapOf(
        "app_name" to "Mira Dental Assistant",
        "app_sub" to "TRAINING & COMPANION PROGRAM",
        "search_placeholder" to "Search foundations, topics, or tools...",
        "foundations" to "Foundations",
        "foundations_desc" to "Sterilization, anatomy, unit fundamentals...",
        "clinical" to "Clinical Procedures",
        "clinical_desc" to "Operative, endodontics, surgeries, orthodontics...",
        "toolkit" to "Dental Toolkit",
        "toolkit_desc" to "Quick reference library of clinical devices & tools",
        "topic_detail" to "Topic Details",
        "tools_materials" to "Tools & Materials Required",
        "nurse_prep" to "Assistant / Nurse Preparation",
        "procedure_steps" to "Simplified Procedure Steps",
        "custom" to "Custom Topic",
        "delete_topic" to "Delete Custom Topic",
        "add_topic" to "Add Custom Topic",
        "add_success" to "Topic saved successfully!",
        "validation_fail" to "Please fill in all English fields. Translation is optional but key terms are English.",
        "lang_switch" to "العربية",
        "back" to "Back",
        "settings" to "Settings",
        "close" to "Close",
        "clinical_term_notice" to "Note: Medical and dental terms remain in English.",
        "search_results" to "Search Results",
        "no_results" to "No results match your search.",
        "add_topic_btn" to "➕ Add Custom Topic to Category",
        "title" to "Topic Name (English)",
        "overview_en" to "Definition / Overview (English)",
        "overview_ar" to "Definition / Overview (Arabic)",
        "tools_en" to "Tools & Materials (English, one per line)",
        "tools_ar" to "Tools & Materials (Arabic, one per line)",
        "prep_en" to "Nurse Preparation Steps (English, one per line)",
        "prep_ar" to "Nurse Preparation Steps (Arabic, one per line)",
        "steps_en" to "Procedure Steps (English, one per line)",
        "steps_ar" to "Procedure Steps (Arabic, one per line)",
        "save" to "Save Topic",
        "all_fields_req" to "Please enter at least the Topic Name and the English Overview.",
        "setup" to "Setup Checklist",
        "mark_all" to "Reset Checklist",
        "interactive_hint" to "Tap items to tick off during prep/procedure simulation.",
        "category" to "Category",
        "login_title" to "Sign In to Medical Academy",
        "register_title" to "Register Trainee Profile",
        "need_account" to "Don't have an extra account? Sign Up",
        "have_account" to "Already registered? Login here",
        "admin_dash" to "Admin Control Center",
        "trainee_portal" to "Learning Center",
        "quiz_title" to "Lesson Performance Assessment",
        "cert_title" to "Bilingual Achievement Certificate",
        "certificate_unlocked" to "Achievement Unlocked! Tap below to claim yours.",
        "graduate_cert" to "Graduate Certificate",
        "reorder_up" to "Move Up",
        "reorder_down" to "Move Down",
        "publish" to "Published",
        "unpublish" to "Draft",
        "clinical_simulator" to "Clinical Radiograph Diagnostic Simulator",
        "mock_video_player" to "Procedural Video Tutorial Stream",
        "mock_pdf_viewer" to "Interactive PDF Clinical Reference Manual"
    ),
    "ar" to mapOf(
        "app_name" to "ميرا لتدريب مساعد الأسنان",
        "app_sub" to "برنامج التدريب والمرافقة المتقدم",
        "search_placeholder" to "ابحث في الأساسيات، المواضيع، أو الأدوات...",
        "foundations" to "أساسيات طب الأسنان",
        "foundations_desc" to "التعقيم، تشريح الأسنان، أساسيات وحدة العمل...",
        "clinical" to "الإجراءات العلاجية",
        "clinical_desc" to "الحشوات، علاج العصب، الجراحة، التقويم، الأطفال...",
        "toolkit" to "حقيبة أدوات الأسنان",
        "toolkit_desc" to "مرجع سريع للأجهزة الطبية، السنابل ومستلزمات العيادة",
        "topic_detail" to "تفاصيل الموضوع",
        "tools_materials" to "الأدوات والمواد المطلوبة (في English)",
        "nurse_prep" to "تحضير مساعد الأسنان / الممرضة",
        "procedure_steps" to "خطوات الإجراء العلاجي المبسطة",
        "custom" to "موضوع مخصص مضاف",
        "delete_topic" to "حذف هذه الموضوع المخصص",
        "add_topic" to "إضافة موضوع تدريبي مخصص",
        "add_success" to "تم حفظ الموضوع بنجاح!",
        "validation_fail" to "يرجى تعبئة الحقول الإنجليزية بالكامل. المصطلحات الطبية بالإنجليزية.",
        "lang_switch" to "English",
        "back" to "رجوع",
        "settings" to "الإعدادات",
        "close" to "إغلاق",
        "clinical_term_notice" to "تنبيه: تظل المصطلحات الطبية وعناوين الأدوات باللغة الإنجليزية كمعيار طبي.",
        "search_results" to "نتائج البحث",
        "no_results" to "لا توجد نتائج تطابق بحثك.",
        "add_topic_btn" to "➕ إضافة موضوع جراحي/علاجي للفئة",
        "title" to "اسم الإجراء (باللغة الإنجليزية)",
        "overview_en" to "نبذة عامة / التعريف (باللغة الإنجليزية)",
        "overview_ar" to "نبذة عامة / التعريف (باللغة العربية)",
        "tools_en" to "الأدوات والمواد (باللغة الإنجليزية، سطر لكل مادة)",
        "tools_ar" to "الأدوات والمواد (باللغة العربية، سطر لكل مادة)",
        "prep_en" to "خطوات تحضير الجلسة (باللغة الإنجليزية، سطر لكل خطوة)",
        "prep_ar" to "خطوات تحضير الجلسة (باللغة العربية، سطر لكل خطوة)",
        "steps_en" to "خطوات العمل السريرية (باللغة الإنجليزية، سطر لكل عمل)",
        "steps_ar" to "خطوات العمل السريرية (باللغة العربية، سطر لكل عمل)",
        "save" to "حفظ الموضوع",
        "all_fields_req" to "يجب كتابة اسم الموضوع والنبذة الإنجليزية على الأقل لحفظ البيانات.",
        "setup" to "قائمة التحضير التفاعلية",
        "mark_all" to "إعادة تهيئة القائمة",
        "interactive_hint" to "انقر لتحديد المهام المنجزة أثناء محاكاة تحضير الجلسة العلاجية.",
        "category" to "الفئة",
        "login_title" to "تسجيل دخول الأكاديمية الطبية",
        "register_title" to "إنشاء حساب متدرب جديد",
        "need_account" to "ليس لديك حساب؟ سجل هنا كمتدرب",
        "have_account" to "مسجل بالفعل؟ سجل الدخول هنا",
        "admin_dash" to "لوحة تحكم المشرف",
        "trainee_portal" to "المركز التعليمي",
        "quiz_title" to "اختبار تقييم أداء الدرس",
        "cert_title" to "شهادة الإنجاز ثنائية اللغة",
        "certificate_unlocked" to "تم التخرج بنجاح! انقر أدناه للحصول على شهادتك الطبية المعتمدة.",
        "graduate_cert" to "طلب شهادة التخرج المعتمدة",
        "reorder_up" to "نقل للأعلى",
        "reorder_down" to "نقل للأسفل",
        "publish" to "منشور",
        "unpublish" to "مسودة",
        "clinical_simulator" to "محاكاة الفحص السريري الشعاعي",
        "mock_video_player" to "فيديو المحاكاة والتدريب السريري المتدفق",
        "mock_pdf_viewer" to "دليل مرجع الإجراءات الطبية المعتمد PDF"
    )
)

@OptIn(ExperimentalAnimationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: TrainerViewModel) {
    val currentLang by viewModel.currentLang.collectAsState()
    val currentScreen by viewModel.currentScreen.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()
    val allTopics by viewModel.allTopics.collectAsState()
    val selectedTopic by viewModel.selectedTopic.collectAsState()
    val expandedCategories by viewModel.expandedCategories.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()

    val context = LocalContext.current
    var showAddDialog by remember { mutableStateOf(false) }
    var targetAddSection by remember { mutableStateOf("CLINICAL") }
    var targetAddCategory by remember { mutableStateOf<String?>(null) }

    // RTL dynamic support
    val layoutDirection = if (currentLang == "ar") LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        val strings = UI_STRINGS[currentLang] ?: UI_STRINGS["en"]!!

        Scaffold(
            topBar = {
                if (currentScreen != AppScreen.LOGIN && currentScreen != AppScreen.REGISTER) {
                    TopAppBar(
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (currentScreen == AppScreen.HOME) {
                                    MolarToothIcon(
                                        modifier = Modifier.size(28.dp),
                                        primaryColor = MaterialTheme.colorScheme.primary,
                                        accentColor = MaterialTheme.colorScheme.tertiary
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                }
                                Column {
                                    Text(
                                        text = strings["app_name"] ?: "Mira Dental Assistant",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = strings["app_sub"] ?: "",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        letterSpacing = 1.sp,
                                        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.8f)
                                    )
                                }
                            }
                        },
                        navigationIcon = {
                            if (currentScreen != AppScreen.HOME && currentScreen != AppScreen.ADMIN_DASHBOARD) {
                                IconButton(
                                    onClick = { viewModel.navigateTo(AppScreen.HOME) },
                                    modifier = Modifier.testTag("appbar_back_btn")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ArrowBack,
                                        contentDescription = "Go Home",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        },
                        actions = {
                            // Current Active Role Label or Dashboard switch
                            if (currentUser?.role == "ADMIN") {
                                Button(
                                    onClick = {
                                        if (currentScreen == AppScreen.ADMIN_DASHBOARD) {
                                            viewModel.navigateTo(AppScreen.HOME)
                                        } else {
                                            viewModel.navigateTo(AppScreen.ADMIN_DASHBOARD)
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                                    ),
                                    modifier = Modifier.padding(end = 4.dp),
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = if (currentScreen == AppScreen.ADMIN_DASHBOARD) (strings["trainee_portal"] ?: "Trainee Portal") else (strings["admin_dash"] ?: "Admin Dash"),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            // Language Selector
                            Button(
                                onClick = {
                                    viewModel.changeLanguage(if (currentLang == "en") "ar" else "en")
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                                    contentColor = MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier
                                    .padding(end = 4.dp)
                                    .testTag("lang_toggle_btn"),
                                shape = RoundedCornerShape(20.dp),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = strings["lang_switch"] ?: "العربية",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            // Settings Screen Button
                            IconButton(
                                onClick = { viewModel.navigateTo(AppScreen.SETTINGS) },
                                modifier = Modifier.testTag("settings_btn")
                            ) {
                                CrossedInstrumentsIcon(
                                    modifier = Modifier.size(24.dp),
                                    instrumentColor = MaterialTheme.colorScheme.primary
                                )
                            }

                            // Logout Button
                            IconButton(onClick = { viewModel.logout() }) {
                                Icon(Icons.Default.ExitToApp, contentDescription = "Logout", tint = MaterialTheme.colorScheme.error)
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(MaterialTheme.colorScheme.background)
            ) {
                AnimatedContent(
                    targetState = currentScreen,
                    transitionSpec = {
                        slideInHorizontally { width -> if (layoutDirection == LayoutDirection.Rtl) -width else width } + fadeIn() togetherWith
                                slideOutHorizontally { width -> if (layoutDirection == LayoutDirection.Rtl) width else -width } + fadeOut()
                    }
                ) { screen ->
                    when (screen) {
                        AppScreen.LOGIN -> LoginScreen(viewModel = viewModel, strings = strings)
                        AppScreen.REGISTER -> RegisterScreen(viewModel = viewModel, strings = strings)
                        AppScreen.ADMIN_DASHBOARD -> AdminDashboardScreen(viewModel = viewModel, strings = strings)
                        AppScreen.CERTIFICATE -> CertificateScreen(viewModel = viewModel, strings = strings)
                        AppScreen.SETTINGS -> SettingsScreen(viewModel = viewModel, strings = strings, currentLang = currentLang)
                        AppScreen.TOPIC_DETAIL -> TopicDetailScreen(viewModel = viewModel, strings = strings, selectedTopic = selectedTopic, currentLang = currentLang)
                        AppScreen.FOUNDATIONS -> FoundationsScreen(viewModel = viewModel, strings = strings, allTopics = allTopics)
                        AppScreen.CLINICAL -> ClinicalScreen(
                            viewModel = viewModel,
                            strings = strings,
                            allTopics = allTopics,
                            expandedCategories = expandedCategories,
                            onAddClick = { category ->
                                if (currentUser?.role == "ADMIN") {
                                    targetAddSection = "CLINICAL"
                                    targetAddCategory = category
                                    showAddDialog = true
                                } else {
                                    Toast.makeText(context, "Access Denied. Admins only.", Toast.LENGTH_SHORT).show()
                                }
                            }
                        )
                        AppScreen.TOOLKIT -> ToolkitScreen(
                            viewModel = viewModel,
                            strings = strings,
                            allTopics = allTopics,
                            expandedCategories = expandedCategories,
                            onAddClick = { category ->
                                if (currentUser?.role == "ADMIN") {
                                    targetAddSection = "TOOLKIT"
                                    targetAddCategory = category
                                    showAddDialog = true
                                } else {
                                    Toast.makeText(context, "Access Denied. Admins only.", Toast.LENGTH_SHORT).show()
                                }
                            }
                        )
                        AppScreen.HOME -> HomeScreen(
                            viewModel = viewModel,
                            strings = strings,
                            searchQuery = searchQuery,
                            searchResults = searchResults,
                            onAddCustomTopic = { sectionText, category ->
                                if (currentUser?.role == "ADMIN") {
                                    targetAddSection = sectionText
                                    targetAddCategory = category
                                    showAddDialog = true
                                } else {
                                    Toast.makeText(context, "Access Denied. Admins only.", Toast.LENGTH_SHORT).show()
                                }
                            }
                        )
                    }
                }

                // Add Topic Dialog Overlay
                if (showAddDialog) {
                    AddTopicDialog(
                        strings = strings,
                        sectionId = targetAddSection,
                        categoryName = targetAddCategory,
                        onDismiss = { showAddDialog = false },
                        onSave = { name, overviewEn, overviewAr, toolsE, toolsA, prepE, prepA, stepsE, stepsA ->
                            viewModel.saveCustomTopic(
                                name = name,
                                sectionId = targetAddSection,
                                categoryName = targetAddCategory,
                                overviewEn = overviewEn,
                                overviewAr = overviewAr,
                                toolsEn = toolsE,
                                toolsAr = toolsA,
                                prepEn = prepE,
                                prepAr = prepA,
                                stepsEn = stepsE,
                                stepsAr = stepsA,
                                onSuccess = {
                                    showAddDialog = false
                                    Toast.makeText(context, strings["add_success"], Toast.LENGTH_SHORT).show()
                                }
                            )
                        }
                    )
                }
            }
        }
    }
}

// ==================== AUTH SCREEN 1: LOGIN ====================
@Composable
fun LoginScreen(viewModel: TrainerViewModel, strings: Map<String, String>) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                        MaterialTheme.colorScheme.surface
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                MolarToothIcon(
                    modifier = Modifier.size(64.dp),
                    primaryColor = MaterialTheme.colorScheme.primary,
                    accentColor = MaterialTheme.colorScheme.tertiary
                )

                Text(
                    text = strings["login_title"] ?: "Sign In to Medical Academy",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )

                if (errorMessage != null) {
                    Text(
                        text = errorMessage!!,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it; errorMessage = null },
                    label = { Text(strings["email"] ?: "Email Address") },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth().testTag("login_email_input"),
                    singleLine = true
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it; errorMessage = null },
                    label = { Text(strings["password"] ?: "Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    modifier = Modifier.fillMaxWidth().testTag("login_password_input"),
                    singleLine = true
                )

                Button(
                    onClick = {
                        if (email.isBlank() || password.isBlank()) {
                            errorMessage = "Please enter email and password."
                            return@Button
                        }
                        loading = true
                        viewModel.login(email, password) { success, msg ->
                            loading = false
                            if (!success) {
                                errorMessage = msg
                            } else {
                                Toast.makeText(context, "Welcome back!", Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("login_btn_submit"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    if (loading) {
                        CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(24.dp))
                    } else {
                        Text(text = "LOGIN", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }

                TextButton(
                    onClick = { viewModel.navigateTo(AppScreen.REGISTER) },
                    modifier = Modifier.testTag("go_to_register_btn")
                ) {
                    Text(text = strings["need_account"] ?: "Don't have an account? Sign Up")
                }

                // Clinical Testing Helpers
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "DEVELOPER CLINICAL QUICK ACCESS",
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    email = "student@mira.com"
                                    password = "password"
                                    loading = true
                                    viewModel.register("Clinical Trainee", email, password) { _, _ ->
                                        viewModel.login(email, password) { _, _ -> loading = false }
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                contentPadding = PaddingValues(horizontal = 4.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                            ) {
                                Text("Trainee Guest", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }

                            Button(
                                onClick = {
                                    email = "amiraaskar26@gmail.com"
                                    password = "admin123"
                                    loading = true
                                    viewModel.login(email, password) { _, _ -> loading = false }
                                },
                                modifier = Modifier.weight(1f),
                                contentPadding = PaddingValues(horizontal = 4.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                            ) {
                                Text("Amira Admin", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==================== AUTH SCREEN 2: REGISTER ====================
@Composable
fun RegisterScreen(viewModel: TrainerViewModel, strings: Map<String, String>) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f),
                        MaterialTheme.colorScheme.surface
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                MolarToothIcon(
                    modifier = Modifier.size(64.dp),
                    primaryColor = MaterialTheme.colorScheme.secondary,
                    accentColor = MaterialTheme.colorScheme.tertiary
                )

                Text(
                    text = strings["register_title"] ?: "Register Trainee Profile",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Center
                )

                if (errorMessage != null) {
                    Text(
                        text = errorMessage!!,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it; errorMessage = null },
                    label = { Text(strings["username"] ?: "Full Name") },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth().testTag("register_name_input"),
                    singleLine = true
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it; errorMessage = null },
                    label = { Text(strings["email"] ?: "Email Address") },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth().testTag("register_email_input"),
                    singleLine = true
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it; errorMessage = null },
                    label = { Text(strings["password"] ?: "Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    modifier = Modifier.fillMaxWidth().testTag("register_password_input"),
                    singleLine = true
                )

                Button(
                    onClick = {
                        if (name.isBlank() || email.isBlank() || password.isBlank()) {
                            errorMessage = "All fields are required."
                            return@Button
                        }
                        loading = true
                        viewModel.register(name, email, password) { success, msg ->
                            loading = false
                            if (!success) {
                                errorMessage = msg
                            } else {
                                Toast.makeText(context, "Account created successfully!", Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("register_btn_submit"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) {
                    if (loading) {
                        CircularProgressIndicator(color = MaterialTheme.colorScheme.onSecondary, modifier = Modifier.size(24.dp))
                    } else {
                        Text(text = "REGISTER", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }

                TextButton(
                    onClick = { viewModel.navigateTo(AppScreen.LOGIN) },
                    modifier = Modifier.testTag("go_to_login_btn")
                ) {
                    Text(text = strings["have_account"] ?: "Already registered? Login here")
                }
            }
        }
    }
}

// ==================== SCREEN 1: HOME ====================
@Composable
fun HomeScreen(
    viewModel: TrainerViewModel,
    strings: Map<String, String>,
    searchQuery: String,
    searchResults: List<Topic>,
    onAddCustomTopic: (String, String?) -> Unit
) {
    val allTopics by viewModel.allTopics.collectAsState()
    val allSections by viewModel.allSections.collectAsState()
    val userProgress by viewModel.userProgress.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()

    // Real progress bar calculation
    val completedCount = userProgress.count { it.isCompleted }
    val progressPercent = if (allTopics.isNotEmpty()) (completedCount * 100) / allTopics.size else 0

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .drawBehind {
                val primaryTeal = Color(0xFF0D9488)
                val lightPaint = primaryTeal.copy(alpha = 0.035f)
                val toothSize = 120.dp.toPx()
                drawContext.canvas.save()
                drawContext.canvas.clipRect(0f, 0f, size.width, size.height)
                val customToothPath = Path().apply {
                    moveTo(30f, 10f)
                    cubicTo(50f, 5f, 70f, 5f, 90f, 10f)
                    lineTo(100f, 40f)
                    cubicTo(95f, 60f, 85f, 80f, 80f, 110f)
                    cubicTo(70f, 105f, 60f, 100f, 50f, 108f)
                    lineTo(20f, 110f)
                    cubicTo(15f, 80f, 5f, 60f, 0f, 40f)
                    cubicTo(10f, 25f, 15f, 13f, 30f, 10f)
                    close()
                }
                drawPath(customToothPath, color = lightPaint)
                drawContext.canvas.translate(size.width - toothSize - 20f, size.height - toothSize - 40f)
                drawPath(customToothPath, color = lightPaint)
                drawContext.canvas.restore()
            }
            .padding(16.dp)
            .testTag("home_screen_lazy_list"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // App Header / Hero Area
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("banner_welcome_card"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = strings["app_name"] ?: "Mira Dental Assistant",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = strings["app_sub"] ?: "",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.8f)
                        )

                        Spacer(modifier = Modifier.height(4.dp))
                        
                        // Active trainee progress
                        Text(
                            text = "${strings["progress"] ?: "Course Progress"}: $progressPercent% ($completedCount / ${allTopics.size})",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        LinearProgressIndicator(
                            progress = { progressPercent / 100f },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                        )

                        // Unlock certificate
                        if (progressPercent >= 80) {
                            Button(
                                onClick = { viewModel.navigateTo(AppScreen.CERTIFICATE) },
                                modifier = Modifier.padding(top = 8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                            ) {
                                Icon(Icons.Default.Star, contentDescription = "Star")
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings["graduate_cert"] ?: "Claim Certificate", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        } else {
                            Text(
                                text = "Complete 80% to claim Graduate Certificate",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = androidx.compose.ui.text.TextStyle(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    FriendlyToothIllustration(modifier = Modifier.size(80.dp))
                }
            }
        }

        // Search Bar Area
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.updateSearchQuery(it) },
                placeholder = { Text(strings["search_placeholder"] ?: "Search foundations, topics...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_text_input"),
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search icon") },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.clearSearch() }, modifier = Modifier.testTag("clear_search_btn")) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear search")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )
        }

        // Search Results Section
        if (searchQuery.isNotEmpty()) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings["search_results"] ?: "Search Results",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                    Badge(containerColor = MaterialTheme.colorScheme.secondaryContainer) {
                        Text(
                            text = "${searchResults.size}",
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 6.dp)
                        )
                    }
                }
            }

            if (searchResults.isEmpty()) {
                item {
                    Text(
                        text = strings["no_results"] ?: "No results match your search.",
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp)
                    )
                }
            } else {
                items(searchResults) { topic ->
                    val sectionLabel = allSections.firstOrNull { it.id == topic.id }?.titleEn ?: topic.section.name
                    val isAr = strings["lang_switch"] == "English"
                    val desc = if (isAr) topic.overviewAr else topic.overviewEn

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.navigateTo(AppScreen.TOPIC_DETAIL, topic.id) }
                            .testTag("search_result_card_${topic.id}"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = topic.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = sectionLabel,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier
                                        .background(
                                            MaterialTheme.colorScheme.secondaryContainer,
                                            RoundedCornerShape(8.dp)
                                        )
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            if (topic.categoryName != null) {
                                Text(
                                    text = topic.categoryName,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }
                            Text(
                                text = desc,
                                fontSize = 13.sp,
                                overflow = TextOverflow.Ellipsis,
                                maxLines = 2,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            item { HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp)) }
        }

        // Section Cards based on dynamic database SectionEntity
        items(allSections) { sec ->
            val title = if (strings["lang_switch"] == "English") sec.titleAr else sec.titleEn
            val desc = if (strings["lang_switch"] == "English") sec.descAr else sec.descEn
            val badge = if (strings["lang_switch"] == "English") sec.badgeAr else sec.badgeEn

            NavigationOptionCard(
                title = title,
                desc = desc,
                badge = badge,
                icon = {
                    when (sec.id) {
                        "FOUNDATIONS" -> MolarToothIcon(modifier = Modifier.size(28.dp), primaryColor = MaterialTheme.colorScheme.primary, accentColor = MaterialTheme.colorScheme.tertiary)
                        "CLINICAL" -> SmileIcon(modifier = Modifier.size(28.dp), primaryColor = MaterialTheme.colorScheme.secondary, smileColor = MaterialTheme.colorScheme.tertiary)
                        else -> InstrumentTrayIcon(modifier = Modifier.size(28.dp), trayColor = MaterialTheme.colorScheme.tertiary)
                    }
                },
                color = when (sec.id) {
                    "FOUNDATIONS" -> MaterialTheme.colorScheme.primary
                    "CLINICAL" -> MaterialTheme.colorScheme.secondary
                    else -> MaterialTheme.colorScheme.tertiary
                },
                onClick = {
                    when (sec.id) {
                        "FOUNDATIONS" -> viewModel.navigateTo(AppScreen.FOUNDATIONS)
                        "CLINICAL" -> viewModel.navigateTo(AppScreen.CLINICAL)
                        else -> viewModel.navigateTo(AppScreen.TOOLKIT)
                    }
                },
                tag = "section_card_${sec.id}"
            )
        }
    }
}

// Simple Home Navigation Card
@Composable
fun NavigationOptionCard(
    title: String,
    desc: String,
    badge: String,
    icon: @Composable () -> Unit,
    color: Color,
    onClick: () -> Unit,
    tag: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag(tag),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(color.copy(alpha = 0.12f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                icon()
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = color
                    )
                    Text(
                        text = badge,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .background(color.copy(alpha = 0.08f), RoundedCornerShape(10.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                        color = color
                    )
                }
                Text(
                    text = desc,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 16.sp
                )
            }
        }
    }
}

// ==================== SCREEN 2: FOUNDATIONS ====================
@Composable
fun FoundationsScreen(
    viewModel: TrainerViewModel,
    strings: Map<String, String>,
    allTopics: List<Topic>
) {
    val fndList = allTopics.filter { it.section.name == "FOUNDATIONS" }
    val userProgress by viewModel.userProgress.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("foundations_screen_container"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = strings["foundations"] ?: "Foundations of Assisting",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 22.sp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        items(fndList) { topic ->
            val isCompleted = userProgress.any { it.lessonId == topic.id && it.isCompleted }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.navigateTo(AppScreen.TOPIC_DETAIL, topic.id) }
                    .testTag("fnd_topic_${topic.id}"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isCompleted) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.15f)
                    else MaterialTheme.colorScheme.surface
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = topic.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (strings["lang_switch"] == "English") topic.overviewAr else topic.overviewEn,
                            fontSize = 13.sp,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Completed",
                            tint = Color(0xFF0D9488),
                            modifier = Modifier.size(24.dp).padding(start = 8.dp)
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowRight,
                            contentDescription = "Arrow",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

// ==================== SCREEN 3: CLINICAL PROCEDURES ====================
@Composable
fun ClinicalScreen(
    viewModel: TrainerViewModel,
    strings: Map<String, String>,
    allTopics: List<Topic>,
    expandedCategories: Set<String>,
    onAddClick: (String) -> Unit
) {
    val clinicalTopics = allTopics.filter { it.section.name == "CLINICAL" }
    val categories = listOf("Operative Dentistry", "Endodontics", "Oral Surgery", "Crowns & Prosthodontics")
    val userProgress by viewModel.userProgress.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("clinical_screen_container"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = strings["clinical"] ?: "Clinical Procedures",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 22.sp,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.padding(bottom = 2.dp)
            )
        }

        categories.forEach { category ->
            val list = clinicalTopics.filter { it.categoryName == category }
            val isExpanded = expandedCategories.contains(category)

            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.toggleCategory(category) }
                        .testTag("clinical_cat_card_${category.lowercase().replace(" ", "_")}"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = category,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.KeyboardArrowDown else Icons.Default.KeyboardArrowRight,
                                contentDescription = "Expand toggle",
                                tint = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }

                        if (isExpanded) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                list.forEach { topic ->
                                    val isCompleted = userProgress.any { it.lessonId == topic.id && it.isCompleted }
                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { viewModel.navigateTo(AppScreen.TOPIC_DETAIL, topic.id) }
                                            .testTag("clinical_topic_${topic.id}"),
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (isCompleted) Color(0xFFE0F2F1) else MaterialTheme.colorScheme.surface
                                        ),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = topic.name,
                                                    fontSize = 14.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (topic.isPublished == false) {
                                                    Text("DRAFT", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.Red)
                                                }
                                            }

                                            if (isCompleted) {
                                                Icon(
                                                    Icons.Default.Check,
                                                    contentDescription = "Check",
                                                    tint = Color(0xFF0D9488),
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            } else {
                                                Icon(
                                                    Icons.Default.KeyboardArrowRight,
                                                    contentDescription = "Arrow",
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                    }
                                }

                                // Quick Creator
                                if (currentUser?.role == "ADMIN") {
                                    OutlinedButton(
                                        onClick = { onAddClick(category) },
                                        modifier = Modifier.fillMaxWidth().testTag("add_topic_btn_$category"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(Icons.Default.Add, contentDescription = "Add Icon", modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = strings["add_topic_btn"] ?: "➕ Add Tool/Device",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==================== SCREEN 4: DENTAL TOOLKIT ====================
@Composable
fun ToolkitScreen(
    viewModel: TrainerViewModel,
    strings: Map<String, String>,
    allTopics: List<Topic>,
    expandedCategories: Set<String>,
    onAddClick: (String) -> Unit
) {
    val toolkitTopics = allTopics.filter { it.section.name == "TOOLKIT" }
    val categories = listOf("Dental Devices", "Small Dental Tools & Accessories")
    val userProgress by viewModel.userProgress.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("toolkit_screen_container"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = strings["toolkit"] ?: "Dental Toolkit",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 22.sp,
                color = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.padding(bottom = 2.dp)
            )
        }

        categories.forEach { category ->
            val list = toolkitTopics.filter { it.categoryName == category }
            val isExpanded = expandedCategories.contains(category)

            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.toggleCategory(category) }
                        .testTag("toolkit_cat_card_${category.lowercase().replace(" ", "_")}"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = category,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.KeyboardArrowDown else Icons.Default.KeyboardArrowRight,
                                contentDescription = "Expand toggle",
                                tint = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }

                        if (isExpanded) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                list.forEach { topic ->
                                    val isCompleted = userProgress.any { it.lessonId == topic.id && it.isCompleted }
                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { viewModel.navigateTo(AppScreen.TOPIC_DETAIL, topic.id) }
                                            .testTag("toolkit_topic_${topic.id}"),
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (isCompleted) Color(0xFFF1F8E9) else MaterialTheme.colorScheme.surface
                                        ),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = topic.name,
                                                    fontSize = 14.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }

                                            if (isCompleted) {
                                                Icon(
                                                    Icons.Default.CheckCircle,
                                                    contentDescription = "Check",
                                                    tint = Color(0xFF0D9488),
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            } else {
                                                Icon(
                                                    Icons.Default.KeyboardArrowRight,
                                                    contentDescription = "Arrow",
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                    }
                                }

                                // Quick Creator
                                if (currentUser?.role == "ADMIN") {
                                    OutlinedButton(
                                        onClick = { onAddClick(category) },
                                        modifier = Modifier.fillMaxWidth().testTag("add_topic_btn_$category"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(Icons.Default.Add, contentDescription = "Add Icon", modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = strings["add_topic_btn"] ?: "➕ Add Tool/Device",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==================== SCREEN 5: TOPIC DETAIL (UNIVERSAL TEMPLATE) ====================
@Composable
fun TopicDetailScreen(
    viewModel: TrainerViewModel,
    strings: Map<String, String>,
    selectedTopic: Topic?,
    currentLang: String
) {
    if (selectedTopic == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    val context = LocalContext.current
    val isAr = currentLang == "ar"
    val title = selectedTopic.name
    val overview = if (isAr) selectedTopic.overviewAr else selectedTopic.overviewEn
    val toolsList = if (isAr) selectedTopic.toolsAr else selectedTopic.toolsEn
    val prepList = if (isAr) selectedTopic.prepAr else selectedTopic.prepEn
    val stepsList = if (isAr) selectedTopic.stepsAr else selectedTopic.stepsEn

    // Checkbox states
    val checkedTools = remember(selectedTopic.id) { mutableStateMapOf<Int, Boolean>() }
    val checkedPrep = remember(selectedTopic.id) { mutableStateMapOf<Int, Boolean>() }
    val checkedSteps = remember(selectedTopic.id) { mutableStateMapOf<Int, Boolean>() }

    // Quiz states
    val quizzes by viewModel.currentLessonQuizzes.collectAsState()
    val quizAnswers = remember(selectedTopic.id) { mutableStateMapOf<String, Int>() }
    var quizSubmitted by remember(selectedTopic.id) { mutableStateOf(false) }
    var quizScore by remember(selectedTopic.id) { mutableStateOf(0) }

    // Video states
    var isVideoPlaying by remember { mutableStateOf(false) }
    var videoProgress by remember { mutableStateOf(0.4f) }

    // PDF States
    var isPdfDownloaded by remember { mutableStateOf(false) }

    val currentUser by viewModel.currentUser.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("topic_detail_container"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Back Button & Deletion row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { viewModel.navigateTo(AppScreen.HOME) },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("detail_back_btn")
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = strings["back"] ?: "Back")
                }

                Spacer(modifier = Modifier.weight(1f))

                // Delete button only shown to admin
                if (currentUser?.role == "ADMIN" && selectedTopic.isCustom) {
                    IconButton(
                        onClick = { viewModel.deleteLesson(selectedTopic.id) },
                        modifier = Modifier
                            .background(
                                MaterialTheme.colorScheme.errorContainer,
                                RoundedCornerShape(8.dp)
                             )
                            .testTag("delete_topic_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete custom topic",
                            tint = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }
        }

        // Title and Section
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary
                )
                if (selectedTopic.categoryName != null) {
                    Text(
                        text = "${strings["category"]}: ${selectedTopic.categoryName}",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Procedural Video Tutorial Player
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Black)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings["mock_video_player"] ?: "Video Lecture Stream",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Badge(containerColor = MaterialTheme.colorScheme.tertiary) {
                            Text("HD LIVE", color = MaterialTheme.colorScheme.onTertiary, fontSize = 8.sp, modifier = Modifier.padding(2.dp))
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .padding(vertical = 8.dp)
                            .background(Color(0xFF1A1A1A), RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            IconButton(
                                onClick = { isVideoPlaying = !isVideoPlaying },
                                modifier = Modifier
                                    .size(48.dp)
                                    .background(MaterialTheme.colorScheme.primary, CircleShape)
                            ) {
                                Icon(
                                    imageVector = if (isVideoPlaying) Icons.Default.Lock else Icons.Default.PlayArrow,
                                    contentDescription = "Play Button",
                                    tint = Color.White
                                )
                            }
                            Text(
                                text = if (isVideoPlaying) "Streaming dental surgical footage... (Tap to Pause)" else "Click Play to Stream Demo",
                                color = Color.Gray,
                                fontSize = 11.sp
                            )
                        }
                    }

                    // Scrubber Bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("1:15", color = Color.LightGray, fontSize = 10.sp)
                        Slider(
                            value = videoProgress,
                            onValueChange = { videoProgress = it },
                            modifier = Modifier.weight(1f).height(12.dp),
                            colors = SliderDefaults.colors(thumbColor = MaterialTheme.colorScheme.primary, activeTrackColor = MaterialTheme.colorScheme.primary)
                        )
                        Text("3:45", color = Color.LightGray, fontSize = 10.sp)
                    }
                }
            }
        }

        // Diagnostic radiograph
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp)
                    ) {
                        DentalXrayPlaceholder(modifier = Modifier.fillMaxSize())
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MolarToothIcon(
                            modifier = Modifier.size(16.dp),
                            primaryColor = MaterialTheme.colorScheme.primary,
                            accentColor = MaterialTheme.colorScheme.tertiary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings["clinical_simulator"] ?: "Clinical Radiograph Diagnostic Simulator",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Section 1: Definition / Overview
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isAr) "نظرة عامة على الإجراء" else "Procedure Overview",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = overview,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 20.sp
                    )
                }
            }
        }

        // Custom Images Display block
        selectedTopic.imagesUrl?.let { imgUrlString ->
            if (imgUrlString.isNotBlank()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = if (isAr) "الصور الإجرائية المرفقة" else "Procedural Images & Diagrams",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            val urls = imgUrlString.split(Regex("[\n,;]")).map { it.trim() }.filter { it.isNotBlank() }
                            urls.forEach { url ->
                                if (url.startsWith("http://") || url.startsWith("https://") || url.startsWith("content://") || url.startsWith("file://")) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(200.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(MaterialTheme.colorScheme.surfaceVariant),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        coil.compose.AsyncImage(
                                            model = url,
                                            contentDescription = "Procedural Image",
                                            modifier = Modifier.fillMaxSize(),
                                            contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                                            error = androidx.compose.ui.graphics.vector.rememberVectorPainter(Icons.Default.Place)
                                        )
                                    }
                                } else {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.PlayArrow, contentDescription = "Image Reference", tint = MaterialTheme.colorScheme.primary)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(url, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Clinical Notes display block
        selectedTopic.clinicalNotes?.let { notes ->
            if (notes.isNotBlank()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.35f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Info,
                                    contentDescription = "Clinical Notes Alert",
                                    tint = MaterialTheme.colorScheme.tertiary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isAr) "ملاحظات سريرية هامة" else "Critical Clinical Notes",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                            }
                            Text(
                                text = notes,
                                fontSize = 13.sp,
                                lineHeight = 18.sp,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }
        }

        // External Links display block
        selectedTopic.externalLinks?.let { links ->
            if (links.isNotBlank()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Share,
                                    contentDescription = "External Links",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isAr) "روابط خارجية ومراجع" else "External References & Links",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            val separatedLinks = links.split(Regex("[\n,;]")).map { it.trim() }.filter { it.isNotBlank() }
                            separatedLinks.forEach { link ->
                                val label = if (link.startsWith("http")) link else "https://$link"
                                Text(
                                    text = link,
                                    color = MaterialTheme.colorScheme.secondary,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            try {
                                                val intent = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(label))
                                                context.startActivity(intent)
                                            } catch(e: Exception) {
                                                Toast.makeText(context, "Cannot open: $link", Toast.LENGTH_SHORT).show()
                                            }
                                        }
                                        .padding(vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Reference PDF Manual Reader
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.2f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings["mock_pdf_viewer"] ?: "Interactive PDF Reference Manual",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = if (isPdfDownloaded) "Document Cached (Local Reference PDF)" else "Click loader to retrieve medical guide",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.7f)
                        )
                    }
                    Button(
                        onClick = { isPdfDownloaded = !isPdfDownloaded },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = "PDF Icon", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (isPdfDownloaded) "OPEN" else "LOAD", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Section 2: Tools & Materials Checklist
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = strings["tools_materials"] ?: "Tools & Materials Required",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { checkedTools.clear() },
                            modifier = Modifier.size(24.dp).testTag("reset_tools_checklist")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = "Reset checklist", modifier = Modifier.size(16.dp))
                        }
                    }

                    if (toolsList.isEmpty()) {
                        Text(text = "No tools listed for this topic.", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    } else {
                        toolsList.forEachIndexed { index, tool ->
                            val isChecked = checkedTools[index] ?: false
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { checkedTools[index] = !isChecked }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { checkedTools[index] = it },
                                    modifier = Modifier.testTag("tool_checkbox_$index")
                                )
                                Text(
                                    text = tool,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (isChecked) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }

        // Section 3: Nurse Preparation
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = strings["nurse_prep"] ?: "Assistant / Nurse Preparation",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { checkedPrep.clear() },
                            modifier = Modifier.size(24.dp).testTag("reset_prep_checklist")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = "Reset checklist", modifier = Modifier.size(16.dp))
                        }
                    }

                    if (prepList.isEmpty()) {
                        Text(text = "No preparation steps listed.", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    } else {
                        prepList.forEachIndexed { index, step ->
                            val isChecked = checkedPrep[index] ?: false
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { checkedPrep[index] = !isChecked }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { checkedPrep[index] = it },
                                    modifier = Modifier.testTag("prep_checkbox_$index")
                                )
                                Text(
                                    text = step,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (isChecked) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }

        // Section 4: Procedure Steps
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = strings["procedure_steps"] ?: "Simplified Procedure Steps",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { checkedSteps.clear() },
                            modifier = Modifier.size(24.dp).testTag("reset_steps_checklist")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = "Reset checklist", modifier = Modifier.size(16.dp))
                        }
                    }

                    if (stepsList.isEmpty()) {
                        Text(text = "No clinical steps listed.", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    } else {
                        stepsList.forEachIndexed { index, step ->
                            val isChecked = checkedSteps[index] ?: false
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { checkedSteps[index] = !isChecked }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { checkedSteps[index] = it },
                                    modifier = Modifier.testTag("step_checkbox_$index")
                                )
                                Text(
                                    text = step,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (isChecked) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }

        // ASSESSMENT QUIZZES PANEL
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = strings["quiz_title"] ?: "Assessment Quizzing",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    if (quizzes.isEmpty()) {
                        Text("No assessment questions registered for this topic.", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        if (currentUser?.role == "ADMIN") {
                            Button(onClick = {
                                // Dynamic quick quiz question creation for Admin inside CMS
                                val demoQuestion = QuizQuestionEntity(
                                    id = java.util.UUID.randomUUID().toString(),
                                    lessonId = selectedTopic.id,
                                    questionEn = "What is the primary action of a composite curing light?",
                                    questionAr = "ما هو الإجراء الأساسي للمصلب الضوئي للكومبوزيت؟",
                                    option1En = "Cools the tooth structure", option1Ar = "تبريد السن",
                                    option2En = "Etches the cavity margins", option2Ar = "تخريش الحواف",
                                    option3En = "Initiates polymerization / hardening", option3Ar = "تحفيز وتصلب الراتنج بالبلمرة",
                                    option4En = "Drills the decays", option4Ar = "حفر التسوس",
                                    correctOptionIndex = 2
                                )
                                viewModel.addQuizToLesson(selectedTopic.id, demoQuestion) {}
                            }) {
                                Text("+ Enable Live Demo Quiz Question")
                            }
                        }
                    } else {
                        quizzes.forEachIndexed { qIdx, quiz ->
                            val qText = if (isAr) quiz.questionAr else quiz.questionEn
                            val opt1 = if (isAr) quiz.option1Ar else quiz.option1En
                            val opt2 = if (isAr) quiz.option2Ar else quiz.option2En
                            val opt3 = if (isAr) quiz.option3Ar else quiz.option3En
                            val opt4 = if (isAr) quiz.option4Ar else quiz.option4En
                            val selectedOptIndex = quizAnswers[quiz.id]

                            Column(modifier = Modifier.padding(vertical = 4.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("${qIdx + 1}. $qText", fontWeight = FontWeight.Bold, fontSize = 14.sp)

                                listOf(opt1 to 0, opt2 to 1, opt3 to 2, opt4 to 3).forEach { (optText, idx) ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { if (!quizSubmitted) quizAnswers[quiz.id] = idx }
                                            .background(
                                                if (quizSubmitted && idx == quiz.correctOptionIndex) Color(0xFFC8E6C9)
                                                else if (quizSubmitted && selectedOptIndex == idx && idx != quiz.correctOptionIndex) Color(0xFFFFCDD2)
                                                else if (selectedOptIndex == idx) MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                                                else Color.Transparent,
                                                RoundedCornerShape(8.dp)
                                            )
                                            .padding(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(
                                            selected = selectedOptIndex == idx,
                                            onClick = { if (!quizSubmitted) quizAnswers[quiz.id] = idx },
                                            enabled = !quizSubmitted
                                        )
                                        Text(optText, fontSize = 13.sp)
                                    }
                                }
                            }
                            HorizontalDivider()
                        }

                        if (!quizSubmitted) {
                            Button(
                                onClick = {
                                    var score = 0
                                    quizzes.forEach { q ->
                                        if (quizAnswers[q.id] == q.correctOptionIndex) {
                                            score++
                                        }
                                    }
                                    quizScore = score
                                    quizSubmitted = true
                                    viewModel.submitQuizScore(selectedTopic.id, score, quizzes.size)
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Submit Quiz Performance", fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    text = "QUIZ COMPLETED: $quizScore / ${quizzes.size}",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 16.sp,
                                    color = if (quizScore == quizzes.size) Color(0xFF0D9488) else MaterialTheme.colorScheme.primary
                                )
                                TextButton(onClick = {
                                    quizSubmitted = false
                                    quizAnswers.clear()
                                }) {
                                    Text("Retake Quiz Test")
                                }
                            }
                        }
                    }
                }
            }
        }

        // LESSON MARK COMPLETION
        item {
            Button(
                onClick = {
                    viewModel.completeLesson(selectedTopic.id)
                    Toast.makeText(context, "Lesson marked as Complete!", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("mark_complete_btn"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Check, contentDescription = "Check Icon")
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "MARK DIRECT LESSON AS COMPLETED", fontWeight = FontWeight.Bold)
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

// ==================== SCREEN 6: DYNAMIC GRADUATION CERTIFICATE ====================
@Composable
fun CertificateScreen(viewModel: TrainerViewModel, strings: Map<String, String>) {
    val currentUser by viewModel.currentUser.collectAsState()
    val localDate = "June 9, 2026"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedButton(
            onClick = { viewModel.navigateTo(AppScreen.HOME) },
            modifier = Modifier.align(Alignment.Start)
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            Spacer(modifier = Modifier.width(6.dp))
            Text("Back To Home")
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9FB)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
                    .background(Color.White, RoundedCornerShape(16.dp))
                    .drawBehind {
                        // Ornamental borders represent medical quality
                        val strokeWidthPx = 4.dp.toPx()
                        drawRect(
                            color = Color(0xFF0D9488),
                            style = androidx.compose.ui.graphics.drawscope.Stroke(width = strokeWidthPx)
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MolarToothIcon(modifier = Modifier.size(50.dp), primaryColor = Color(0xFF0D9488), accentColor = Color(0xFFD97706))

                    Text(
                        text = "MIRA DENTAL HEALTH TRAINING ACADEMY",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF0D9488),
                        letterSpacing = 1.sp
                    )

                    Text(
                        text = "BILINGUAL GRADUATION DIPLOMA",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )

                    HorizontalDivider(thickness = 1.dp, color = Color.LightGray)

                    Text(
                        text = "This credential confirms that the candidate",
                        fontSize = 11.sp,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                        color = Color.DarkGray
                    )

                    Text(
                        text = currentUser?.name ?: "Professional Dental Trainee",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = FontFamily.Serif,
                        color = Color(0xFF1F2937)
                    )

                    Text(
                        text = "has completed the comprehensive clinical practice program",
                        fontSize = 11.sp,
                        color = Color.DarkGray
                    )

                    Text(
                        text = "DENTAL CHAIR & SURGICAL ASSISTANT\nمساعد ممرض عيادات جراحة وزراعة الأسنان",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0D9488),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Dean Dr. Amira Askar", fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            Text("__________________", fontSize = 9.sp, color = Color.LightGray)
                            Text("FACULTY SIGNATURE", fontSize = 8.sp, color = Color.Gray)
                        }

                        // Gold Seal representation
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(Color(0xFFD97706), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "Gold seal", tint = Color.White)
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(localDate, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            Text("__________________", fontSize = 9.sp, color = Color.LightGray)
                            Text("ACCREDITATION DATE", fontSize = 8.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

// ==================== SCREEN 6: ADMIN CONTROL DASHBOARD ====================
@Composable
fun AdminDashboardScreen(viewModel: TrainerViewModel, strings: Map<String, String>) {
    val allUsers by viewModel.allUsers.collectAsState()
    val allTopics by viewModel.allTopics.collectAsState()
    val allScores by viewModel.allScores.collectAsState()
    val allSections by viewModel.allSections.collectAsState()

    var activeTab by remember { mutableStateOf(0) } // 0: Stats & roster, 1: Manage Sections, 2: Manage Lessons

    // Add Section states
    var showSectionDialog by remember { mutableStateOf(false) }
    var secTitleEn by remember { mutableStateOf("") }
    var secTitleAr by remember { mutableStateOf("") }
    var secDescEn by remember { mutableStateOf("") }
    var secDescAr by remember { mutableStateOf("") }
    var secBadgeEn by remember { mutableStateOf("") }
    var secBadgeAr by remember { mutableStateOf("") }

    // Lesson CMS dialog states
    var showLessonDialog by remember { mutableStateOf(false) }
    var editingLessonEntity by remember { mutableStateOf<LessonEntity?>(null) }
    var activeSectionIdForNewLesson by remember { mutableStateOf("") }

    val traineesCount = allUsers.count { it.role == "TRAINEE" }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = strings["admin_dash"] ?: "Admin Control Center",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // Stats Highlights Card Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Active Trainees", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text("$traineesCount Enrolled", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
                Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Curriculum Size", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text("${allTopics.size} Lessons", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
                Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Exam Attempters", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text("${allScores.size} Quizzes", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
        }

        // Tab selection
        item {
            TabRow(selectedTabIndex = activeTab) {
                Tab(selected = activeTab == 0, onClick = { activeTab = 0 }, text = { Text("Performance", fontSize = 11.sp) })
                Tab(selected = activeTab == 1, onClick = { activeTab = 1 }, text = { Text("Sections", fontSize = 11.sp) })
                Tab(selected = activeTab == 2, onClick = { activeTab = 2 }, text = { Text("Lessons CMS", fontSize = 11.sp) })
            }
        }

        if (activeTab == 0) {
            // ROSTER & ACTIVITY
            item {
                Text("Trainee Dynamic Performance Roster", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.secondary)
            }

            if (allUsers.none { it.role == "TRAINEE" }) {
                item {
                    Text("No trainees have enrolled yet in the local database.", fontSize = 13.sp, color = Color.Gray)
                }
            } else {
                items(allUsers.filter { it.role == "TRAINEE" }) { user ->
                    val scoreList = allScores.filter { it.userId == user.id }
                    val avgScore = if (scoreList.isNotEmpty()) scoreList.map { it.score }.average() else 0.0

                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(user.name, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Email: ${user.email}", fontSize = 11.sp, color = Color.Gray)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Badge(containerColor = MaterialTheme.colorScheme.primary) {
                                    Text("Avg score: ${String.format("%.1f", avgScore)}", color = Color.White, modifier = Modifier.padding(2.dp))
                                }
                                IconButton(onClick = { viewModel.deleteTraineeAccount(user.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Delete account", tint = Color.Red)
                                }
                            }
                        }
                    }
                }
            }
        } else if (activeTab == 1) {
            // SECTIONS
            item {
                Button(onClick = { showSectionDialog = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Add")
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Create New Dynamic Section", fontWeight = FontWeight.Bold)
                }
            }

            items(allSections) { sec ->
                Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(sec.titleEn, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1f))
                            IconButton(onClick = { viewModel.deleteTrainingSection(sec.id) {} }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete Section", tint = Color.Red)
                            }
                        }
                        Text(sec.descEn, fontSize = 12.sp, color = Color.DarkGray)

                        // Expandable Lesson List representation
                        var lessonsExpanded by remember { mutableStateOf(false) }
                        val sectionLessons = allTopics.filter { it.section.name == sec.id }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { lessonsExpanded = !lessonsExpanded }
                                .padding(vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = if (lessonsExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = "Toggle",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                "Manage Lessons (${sectionLessons.size})",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        if (lessonsExpanded) {
                            if (sectionLessons.isEmpty()) {
                                Text("No lessons inside this section.", fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(start = 24.dp))
                            } else {
                                Column(
                                    modifier = Modifier.padding(start = 12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    sectionLessons.forEach { lessonTopic ->
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                                                .padding(8.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(lessonTopic.name, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                                if (lessonTopic.categoryName != null) {
                                                    Text(lessonTopic.categoryName, fontSize = 10.sp, color = Color.Gray)
                                                }
                                            }
                                            Row {
                                                IconButton(onClick = {
                                                    editingLessonEntity = LessonEntity(
                                                        id = lessonTopic.id,
                                                        sectionId = sec.id,
                                                        name = lessonTopic.name,
                                                        nameAr = lessonTopic.name,
                                                        categoryName = lessonTopic.categoryName,
                                                        overviewEn = lessonTopic.overviewEn,
                                                        overviewAr = lessonTopic.overviewAr,
                                                        toolsEnLines = lessonTopic.toolsEn.joinToString("\n"),
                                                        toolsArLines = lessonTopic.toolsAr.joinToString("\n"),
                                                        prepEnLines = lessonTopic.prepEn.joinToString("\n"),
                                                        prepArLines = lessonTopic.prepAr.joinToString("\n"),
                                                        stepsEnLines = lessonTopic.stepsEn.joinToString("\n"),
                                                        stepsArLines = lessonTopic.stepsAr.joinToString("\n"),
                                                        videoUrl = lessonTopic.videoUrl,
                                                        pdfUrl = lessonTopic.pdfUrl,
                                                        isPublished = lessonTopic.isPublished,
                                                        orderIndex = lessonTopic.orderIndex,
                                                        clinicalNotes = lessonTopic.clinicalNotes,
                                                        externalLinks = lessonTopic.externalLinks,
                                                        imagesUrl = lessonTopic.imagesUrl
                                                    )
                                                    showLessonDialog = true
                                                }) {
                                                    Icon(Icons.Default.Edit, contentDescription = "Edit Lesson", tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                                                }
                                                IconButton(onClick = { viewModel.deleteLesson(lessonTopic.id) }) {
                                                    Icon(Icons.Default.Delete, contentDescription = "Delete Lesson", tint = Color.Red, modifier = Modifier.size(16.dp))
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Button(
                                onClick = {
                                    editingLessonEntity = null
                                    activeSectionIdForNewLesson = sec.id
                                    showLessonDialog = true
                                },
                                modifier = Modifier.padding(start = 12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                            ) {
                                Icon(Icons.Default.Add, contentDescription = "Add", modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Add Lesson", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Section Dialogue Overlay
            if (showSectionDialog) {
                item {
                    Dialog(onDismissRequest = { showSectionDialog = false }) {
                        Card(modifier = Modifier.fillMaxWidth().padding(16.dp), shape = RoundedCornerShape(16.dp)) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Create Dynamic Program Section", fontWeight = FontWeight.Bold)
                                OutlinedTextField(value = secTitleEn, onValueChange = { secTitleEn = it }, label = { Text("Title (English)") }, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = secTitleAr, onValueChange = { secTitleAr = it }, label = { Text("Title (Arabic)") }, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = secDescEn, onValueChange = { secDescEn = it }, label = { Text("Description (English)") }, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = secDescAr, onValueChange = { secDescAr = it }, label = { Text("Description (Arabic)") }, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = secBadgeEn, onValueChange = { secBadgeEn = it }, label = { Text("Badge Label (English)") }, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = secBadgeAr, onValueChange = { secBadgeAr = it }, label = { Text("Badge Label (Arabic)") }, modifier = Modifier.fillMaxWidth())

                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(onClick = { showSectionDialog = false }, colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)) {
                                        Text("Cancel")
                                    }
                                    Button(onClick = {
                                        if (secTitleEn.isNotBlank()) {
                                            viewModel.createTrainingSection(secTitleEn, secTitleAr, secDescEn, secDescAr, secBadgeEn, secBadgeAr) {
                                                showSectionDialog = false
                                                secTitleEn = ""; secTitleAr = ""
                                            }
                                        }
                                    }, modifier = Modifier.weight(1f)) {
                                        Text("Save Dynamic Section")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else if (activeTab == 2) {
            // LESSONS REORDERING AND PUBLISHING CMS
            item {
                Text("Content Drag-and-Drop & Order Controller", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = MaterialTheme.colorScheme.primary)
            }

            items(allTopics) { topic ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(topic.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("Section: ${topic.section}", fontSize = 11.sp, color = Color.Gray)
                        }

                        // Reorder arrows represent drag and drop replacements safely
                        Row {
                            IconButton(onClick = {
                                val list = allTopics.toMutableList()
                                val index = list.indexOfFirst { it.id == topic.id }
                                if (index > 0) {
                                    val temp = list[index]
                                    list[index] = list[index - 1]
                                    list[index - 1] = temp
                                    // Save ordering in database
                                    val entities = list.mapIndexed { idx, t ->
                                        LessonEntity(
                                            id = t.id,
                                            sectionId = t.section.name,
                                            name = t.name,
                                            nameAr = t.name,
                                            categoryName = t.categoryName,
                                            overviewEn = t.overviewEn,
                                            overviewAr = t.overviewAr,
                                            toolsEnLines = t.toolsEn.joinToString("\n"),
                                            toolsArLines = t.toolsAr.joinToString("\n"),
                                            prepEnLines = t.prepEn.joinToString("\n"),
                                            prepArLines = t.prepAr.joinToString("\n"),
                                            stepsEnLines = t.stepsEn.joinToString("\n"),
                                            stepsArLines = t.stepsAr.joinToString("\n"),
                                            videoUrl = t.videoUrl,
                                            pdfUrl = t.pdfUrl,
                                            isPublished = t.isPublished,
                                            orderIndex = idx
                                        )
                                    }
                                    viewModel.updateLessonsOrdering(entities)
                                }
                            }) {
                                Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Move Up")
                            }

                            IconButton(onClick = {
                                val list = allTopics.toMutableList()
                                val index = list.indexOfFirst { it.id == topic.id }
                                if (index != -1 && index < list.size - 1) {
                                    val temp = list[index]
                                    list[index] = list[index + 1]
                                    list[index + 1] = temp
                                    // Save ordering in database
                                    val entities = list.mapIndexed { idx, t ->
                                        LessonEntity(
                                            id = t.id,
                                            sectionId = t.section.name,
                                            name = t.name,
                                            nameAr = t.name,
                                            categoryName = t.categoryName,
                                            overviewEn = t.overviewEn,
                                            overviewAr = t.overviewAr,
                                            toolsEnLines = t.toolsEn.joinToString("\n"),
                                            toolsArLines = t.toolsAr.joinToString("\n"),
                                            prepEnLines = t.prepEn.joinToString("\n"),
                                            prepArLines = t.prepAr.joinToString("\n"),
                                            stepsEnLines = t.stepsEn.joinToString("\n"),
                                            stepsArLines = t.stepsAr.joinToString("\n"),
                                            videoUrl = t.videoUrl,
                                            pdfUrl = t.pdfUrl,
                                            isPublished = t.isPublished,
                                            orderIndex = idx
                                        )
                                    }
                                    viewModel.updateLessonsOrdering(entities)
                                }
                            }) {
                                Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Move Down")
                            }

                            // Publish / Unpublish Toggle button
                            IconButton(onClick = {
                                val entity = LessonEntity(
                                    id = topic.id,
                                    sectionId = topic.section.name,
                                    name = topic.name,
                                    nameAr = topic.name,
                                    categoryName = topic.categoryName,
                                    overviewEn = topic.overviewEn,
                                    overviewAr = topic.overviewAr,
                                    toolsEnLines = topic.toolsEn.joinToString("\n"),
                                    toolsArLines = topic.toolsAr.joinToString("\n"),
                                    prepEnLines = topic.prepEn.joinToString("\n"),
                                    prepArLines = topic.prepAr.joinToString("\n"),
                                    stepsEnLines = topic.stepsEn.joinToString("\n"),
                                    stepsArLines = topic.stepsAr.joinToString("\n"),
                                    videoUrl = topic.videoUrl,
                                    pdfUrl = topic.pdfUrl,
                                    isPublished = !topic.isPublished,
                                    orderIndex = topic.orderIndex
                                )
                                viewModel.editLesson(entity) {}
                            }) {
                                Icon(
                                    imageVector = if (topic.isPublished) Icons.Default.CheckCircle else Icons.Default.Lock,
                                    contentDescription = "Publish toggle",
                                    tint = if (topic.isPublished) Color(0xFF0D9488) else Color.Gray
                                )
                            }

                            IconButton(onClick = {
                                editingLessonEntity = LessonEntity(
                                    id = topic.id,
                                    sectionId = topic.section.name,
                                    name = topic.name,
                                    nameAr = topic.name,
                                    categoryName = topic.categoryName,
                                    overviewEn = topic.overviewEn,
                                    overviewAr = topic.overviewAr,
                                    toolsEnLines = topic.toolsEn.joinToString("\n"),
                                    toolsArLines = topic.toolsAr.joinToString("\n"),
                                    prepEnLines = topic.prepEn.joinToString("\n"),
                                    prepArLines = topic.prepAr.joinToString("\n"),
                                    stepsEnLines = topic.stepsEn.joinToString("\n"),
                                    stepsArLines = topic.stepsAr.joinToString("\n"),
                                    videoUrl = topic.videoUrl,
                                    pdfUrl = topic.pdfUrl,
                                    isPublished = topic.isPublished,
                                    orderIndex = topic.orderIndex,
                                    clinicalNotes = topic.clinicalNotes,
                                    externalLinks = topic.externalLinks,
                                    imagesUrl = topic.imagesUrl
                                )
                                activeSectionIdForNewLesson = topic.section.name
                                showLessonDialog = true
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = "Edit Lesson Content")
                            }

                            IconButton(onClick = { viewModel.deleteLesson(topic.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showLessonDialog) {
        LessonEditDialog(
            viewModel = viewModel,
            lesson = editingLessonEntity,
            defaultSectionId = activeSectionIdForNewLesson,
            onDismiss = {
                showLessonDialog = false
                editingLessonEntity = null
            }
        )
    }
}

// ==================== VISUAL LESSON CMS EDITOR DIALOG ====================
@Composable
fun LessonEditDialog(
    viewModel: TrainerViewModel,
    lesson: LessonEntity?, // null if creating a new one
    defaultSectionId: String,
    onDismiss: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var name by remember { mutableStateOf(lesson?.name ?: "") }
    var categoryName by remember { mutableStateOf(lesson?.categoryName ?: "") }
    var overviewEn by remember { mutableStateOf(lesson?.overviewEn ?: "") }
    var overviewAr by remember { mutableStateOf(lesson?.overviewAr ?: "") }
    var videoUrl by remember { mutableStateOf(lesson?.videoUrl ?: "") }
    var pdfUrl by remember { mutableStateOf(lesson?.pdfUrl ?: "") }
    var clinicalNotes by remember { mutableStateOf(lesson?.clinicalNotes ?: "") }
    var externalLinks by remember { mutableStateOf(lesson?.externalLinks ?: "") }
    var imagesUrl by remember { mutableStateOf(lesson?.imagesUrl ?: "") }

    // Checkbox items represented as newline-separated text inputs for ease of CMS management of lists
    var toolsEnLines by remember { mutableStateOf(lesson?.toolsEnLines ?: "") }
    var toolsArLines by remember { mutableStateOf(lesson?.toolsArLines ?: "") }
    var prepEnLines by remember { mutableStateOf(lesson?.prepEnLines ?: "") }
    var prepArLines by remember { mutableStateOf(lesson?.prepArLines ?: "") }
    var stepsEnLines by remember { mutableStateOf(lesson?.stepsEnLines ?: "") }
    var stepsArLines by remember { mutableStateOf(lesson?.stepsArLines ?: "") }

    // Quizzes inside editor state
    var lessonQuizzes by remember { mutableStateOf<List<QuizQuestionEntity>>(emptyList()) }
    var showAddQuizField by remember { mutableStateOf(false) }

    // Add Quiz Fields
    var qEn by remember { mutableStateOf("") }
    var qAr by remember { mutableStateOf("") }
    var o1En by remember { mutableStateOf("") }
    var o1Ar by remember { mutableStateOf("") }
    var o2En by remember { mutableStateOf("") }
    var o2Ar by remember { mutableStateOf("") }
    var o3En by remember { mutableStateOf("") }
    var o3Ar by remember { mutableStateOf("") }
    var o4En by remember { mutableStateOf("") }
    var o4Ar by remember { mutableStateOf("") }
    var correctIdx by remember { mutableStateOf(0) }

    // Load existing quizzes if editing
    LaunchedEffect(lesson?.id) {
        if (lesson != null) {
            lessonQuizzes = viewModel.repository.getQuizzesForLessonSync(lesson.id)
        }
    }

    androidx.compose.ui.window.Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.95f)
                .padding(8.dp),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (lesson == null) "Create Educational Lesson" else "Visual Lesson CMS Editor",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                // Scrollable Content
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Title and Category
                    item {
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text("Lesson Title") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = categoryName,
                            onValueChange = { categoryName = it },
                            label = { Text("Category / Specialization Class (e.g. Endodontics)") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                    }

                    // Overviews
                    item {
                        OutlinedTextField(
                            value = overviewEn,
                            onValueChange = { overviewEn = it },
                            label = { Text("Lesson Description / Overview (English)") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 4
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = overviewAr,
                            onValueChange = { overviewAr = it },
                            label = { Text("الملخص التوضيحي للدرس (Arabic Overview)") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 4
                        )
                    }

                    // Media Content Upload / Mocks
                    item {
                        Text("Content Materials & Uploads", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
                    }

                    item {
                        OutlinedTextField(
                            value = imagesUrl ?: "",
                            onValueChange = { imagesUrl = it },
                            label = { Text("Image Upload Path or URL (comma/newline list)") },
                            placeholder = { Text("https://image-link.png") },
                            modifier = Modifier.fillMaxWidth(),
                            trailingIcon = {
                                IconButton(onClick = {
                                    imagesUrl = "https://images.unsplash.com/photo-1629909613654-28e377c37b09?w=500"
                                    Toast.makeText(context, "Simulated photo upload success!", Toast.LENGTH_SHORT).show()
                                }) {
                                    Icon(Icons.Default.Add, contentDescription = "Simulate File Upload")
                                }
                            }
                        )
                        Text("💡 Click the + icon to simulate image selection/upload.", fontSize = 10.sp, color = Color.Gray, modifier = Modifier.padding(start = 4.dp, top = 2.dp))
                    }

                    item {
                        OutlinedTextField(
                            value = videoUrl ?: "",
                            onValueChange = { videoUrl = it },
                            label = { Text("Video Lecture Stream URL") },
                            placeholder = { Text("https://example.com/lecture.mp4") },
                            modifier = Modifier.fillMaxWidth(),
                            trailingIcon = {
                                IconButton(onClick = {
                                    videoUrl = "https://www.w3schools.com/html/mov_bbb.mp4"
                                    Toast.makeText(context, "Simulated video attachment applied!", Toast.LENGTH_SHORT).show()
                                }) {
                                    Icon(Icons.Default.Add, contentDescription = "Simulate Video Upload")
                                }
                            }
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = pdfUrl ?: "",
                            onValueChange = { pdfUrl = it },
                            label = { Text("Reference PDF Manual URL") },
                            placeholder = { Text("https://example.com/guide.pdf") },
                            modifier = Modifier.fillMaxWidth(),
                            trailingIcon = {
                                IconButton(onClick = {
                                    pdfUrl = "https://www.w3.org/WAI/ER/tests/xhtml/testfiles/resources/pdf/dummy.pdf"
                                    Toast.makeText(context, "Simulated PDF attachment applied!", Toast.LENGTH_SHORT).show()
                                }) {
                                    Icon(Icons.Default.Add, contentDescription = "Simulate PDF Upload")
                                }
                            }
                        )
                    }

                    // Clinical Notes & Expert References
                    item {
                        OutlinedTextField(
                            value = clinicalNotes ?: "",
                            onValueChange = { clinicalNotes = it },
                            label = { Text("Interactive Clinical Notes / Expert Advice") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 4
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = externalLinks ?: "",
                            onValueChange = { externalLinks = it },
                            label = { Text("External References & Links (comma/newline list)") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 1,
                            maxLines = 3
                        )
                    }

                    // Rich Text Checklists Builders
                    item {
                        Text("Dynamic Checklists (One item per line)", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
                    }

                    item {
                        OutlinedTextField(
                            value = toolsEnLines,
                            onValueChange = { toolsEnLines = it },
                            label = { Text("Tools & Materials (English)") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 4
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = toolsArLines,
                            onValueChange = { toolsArLines = it },
                            label = { Text("الأدوات والمواد السريرية المطلوبة (Arabic Tools)") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 4
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = prepEnLines,
                            onValueChange = { prepEnLines = it },
                            label = { Text("Assistant Preparation Steps (English)") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 4
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = prepArLines,
                            onValueChange = { prepArLines = it },
                            label = { Text("خطوات تحضير المساعد السريري (Arabic Prep)") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 4
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = stepsEnLines,
                            onValueChange = { stepsEnLines = it },
                            label = { Text("Procedure Steps (English)") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 4
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = stepsArLines,
                            onValueChange = { stepsArLines = it },
                            label = { Text("خطوات إجراء العملية السريرية للتربيب (Arabic Steps)") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 4
                        )
                    }

                    // Quiz Section
                    item {
                        Text("Interactive Quiz Questions (${lessonQuizzes.size})", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
                    }

                    items(lessonQuizzes) { quiz ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(quiz.questionEn, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                    Text("Correct Choice: Option index ${quiz.correctOptionIndex + 1}", fontSize = 11.sp, color = Color.Gray)
                                }
                                IconButton(onClick = {
                                    if (lesson != null) {
                                        viewModel.removeQuizFromLesson(lesson.id, quiz.id)
                                        lessonQuizzes = lessonQuizzes.filter { it.id != quiz.id }
                                    } else {
                                        lessonQuizzes = lessonQuizzes.filter { it.id != quiz.id }
                                    }
                                }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Delete quiz question", tint = Color.Red, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }

                    // Form to ADD Quiz Question
                    if (!showAddQuizField) {
                        item {
                            TextButton(onClick = { showAddQuizField = true }) {
                                Icon(Icons.Default.Add, contentDescription = "Add")
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Add Custom Quiz Question")
                            }
                        }
                    } else {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("New Quiz Question Form", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary, fontSize = 13.sp)
                                    
                                    OutlinedTextField(value = qEn, onValueChange = { qEn = it }, label = { Text("Question (English)") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = qAr, onValueChange = { qAr = it }, label = { Text("Question (Arabic)") }, modifier = Modifier.fillMaxWidth())
                                    
                                    OutlinedTextField(value = o1En, onValueChange = { o1En = it }, label = { Text("Option 1 (English)") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = o1Ar, onValueChange = { o1Ar = it }, label = { Text("الخيار الأول (Arabic Option 1)") }, modifier = Modifier.fillMaxWidth())

                                    OutlinedTextField(value = o2En, onValueChange = { o2En = it }, label = { Text("Option 2 (English)") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = o2Ar, onValueChange = { o2Ar = it }, label = { Text("الخيار الثاني (Arabic Option 2)") }, modifier = Modifier.fillMaxWidth())

                                    OutlinedTextField(value = o3En, onValueChange = { o3En = it }, label = { Text("Option 3 (English)") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = o3Ar, onValueChange = { o3Ar = it }, label = { Text("الخيار الثالث (Arabic Option 3)") }, modifier = Modifier.fillMaxWidth())

                                    OutlinedTextField(value = o4En, onValueChange = { o4En = it }, label = { Text("Option 4 (English)") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = o4Ar, onValueChange = { o4Ar = it }, label = { Text("الخيار الرابع (Arabic Option 4)") }, modifier = Modifier.fillMaxWidth())

                                    // Correct index dropdown/picker
                                    Column {
                                        Text("Correct Option Index:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            listOf("1", "2", "3", "4").forEachIndexed { idx, item ->
                                                val isSelected = correctIdx == idx
                                                Button(
                                                    onClick = { correctIdx = idx },
                                                    colors = ButtonDefaults.buttonColors(
                                                        containerColor = if (isSelected) MaterialTheme.colorScheme.tertiary else Color.LightGray
                                                    ),
                                                    contentPadding = PaddingValues(horizontal = 8.dp)
                                                ) {
                                                    Text(item)
                                                }
                                            }
                                        }
                                    }

                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                        TextButton(onClick = { showAddQuizField = false }) {
                                            Text("Cancel")
                                        }
                                        Button(
                                            onClick = {
                                                if (qEn.isNotBlank() && o1En.isNotBlank() && o2En.isNotBlank()) {
                                                    val question = QuizQuestionEntity(
                                                        id = java.util.UUID.randomUUID().toString(),
                                                        lessonId = lesson?.id ?: "temp_new_lesson_id",
                                                        questionEn = qEn,
                                                        questionAr = qAr.ifBlank { qEn },
                                                        option1En = o1En,
                                                        option1Ar = o1Ar.ifBlank { o1En },
                                                        option2En = o2En,
                                                        option2Ar = o2Ar.ifBlank { o2En },
                                                        option3En = o3En.ifBlank { "N/A" },
                                                        option3Ar = o3Ar.ifBlank { "N/A" },
                                                        option4En = o4En.ifBlank { "N/A" },
                                                        option4Ar = o4Ar.ifBlank { "N/A" },
                                                        correctOptionIndex = correctIdx
                                                    )
                                                    lessonQuizzes = lessonQuizzes + question
                                                    
                                                    // Clear fields
                                                    qEn = ""; qAr = ""
                                                    o1En = ""; o1Ar = ""
                                                    o2En = ""; o2Ar = ""
                                                    o3En = ""; o3Ar = ""
                                                    o4En = ""; o4Ar = ""
                                                    correctIdx = 0
                                                    showAddQuizField = false
                                                } else {
                                                    Toast.makeText(context, "Fill question, Option 1 & 2 at least.", Toast.LENGTH_SHORT).show()
                                                }
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                                        ) {
                                            Text("Save Option Question")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                // Bottom Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                        Text("Cancel")
                    }

                    Button(
                        onClick = {
                            if (name.isBlank() || overviewEn.isBlank()) {
                                Toast.makeText(context, "Please enter Lesson Title & Description", Toast.LENGTH_SHORT).show()
                                return@Button
                            }

                            if (lesson != null) {
                                // EDIT
                                val updatedLesson = lesson.copy(
                                    name = name,
                                    nameAr = name,
                                    categoryName = categoryName.ifBlank { null },
                                    overviewEn = overviewEn,
                                    overviewAr = overviewAr.ifBlank { overviewEn },
                                    toolsEnLines = toolsEnLines,
                                    toolsArLines = toolsArLines,
                                    prepEnLines = prepEnLines,
                                    prepArLines = prepArLines,
                                    stepsEnLines = stepsEnLines,
                                    stepsArLines = stepsArLines,
                                    videoUrl = videoUrl.ifBlank { null },
                                    pdfUrl = pdfUrl.ifBlank { null },
                                    clinicalNotes = clinicalNotes.ifBlank { null },
                                    externalLinks = externalLinks.ifBlank { null },
                                    imagesUrl = imagesUrl.ifBlank { null }
                                )
                                viewModel.editLesson(updatedLesson) {
                                    // Save any quizzes
                                    lessonQuizzes.forEach { q ->
                                        viewModel.addQuizToLesson(lesson.id, q.copy(lessonId = lesson.id)) {}
                                    }
                                    Toast.makeText(context, "Lesson updated successfully!", Toast.LENGTH_SHORT).show()
                                    onDismiss()
                                }
                            } else {
                                // CREATE
                                val generatedLessonId = java.util.UUID.randomUUID().toString()
                                viewModel.saveCustomTopic(
                                    name = name,
                                    sectionId = defaultSectionId,
                                    categoryName = categoryName.ifBlank { null },
                                    overviewEn = overviewEn,
                                    overviewAr = overviewAr.ifBlank { overviewEn },
                                    toolsEn = toolsEnLines.split("\n"),
                                    toolsAr = toolsArLines.split("\n"),
                                    prepEn = prepEnLines.split("\n"),
                                    prepAr = prepArLines.split("\n"),
                                    stepsEn = stepsEnLines.split("\n"),
                                    stepsAr = stepsArLines.split("\n"),
                                    videoUrl = videoUrl.ifBlank { null },
                                    pdfUrl = pdfUrl.ifBlank { null },
                                    clinicalNotes = clinicalNotes.ifBlank { null },
                                    externalLinks = externalLinks.ifBlank { null },
                                    imagesUrl = imagesUrl.ifBlank { null },
                                    id = generatedLessonId
                                ) {
                                    // Save all quizzes for this new lesson
                                    lessonQuizzes.forEach { q ->
                                        viewModel.addQuizToLesson(generatedLessonId, q.copy(lessonId = generatedLessonId)) {}
                                    }
                                    Toast.makeText(context, "New Lesson created successfully!", Toast.LENGTH_SHORT).show()
                                    onDismiss()
                                }
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (lesson == null) "Create Content" else "Save Changes")
                    }
                }
            }
        }
    }
}

// ==================== SCREEN 6: SETTINGS ====================
@Composable
fun SettingsScreen(
    viewModel: TrainerViewModel,
    strings: Map<String, String>,
    currentLang: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .testTag("settings_container"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = strings["settings"] ?: "Settings",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.primary
        )

        HorizontalDivider()

        Text(
            text = strings["language"] ?: "Language",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { viewModel.changeLanguage("en") },
                modifier = Modifier
                    .weight(1f)
                    .testTag("set_en_btn"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (currentLang == "en") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = if (currentLang == "en") MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            ) {
                Text(text = "English", fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = { viewModel.changeLanguage("ar") },
                modifier = Modifier
                    .weight(1f)
                    .testTag("set_ar_btn"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (currentLang == "ar") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = if (currentLang == "ar") MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            ) {
                Text(text = "العربية", fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings["clinical_term_notice"] ?: "Medical and dental terminology must always remain in English.",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    textAlign = TextAlign.Start
                )
                Text(
                    text = "Mira Dental Assistant Training app is prepared for complete dual bilingual support, ensuring state updates, dynamic search queries, and customized instructions load instantly.",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                )
            }
        }
    }
}

// ==================== DIALOG CODE: ADD TOPIC DIALOG ====================
@Composable
fun AddTopicDialog(
    strings: Map<String, String>,
    sectionId: String,
    categoryName: String?,
    onDismiss: () -> Unit,
    onSave: (
        name: String,
        overviewEn: String,
        overviewAr: String,
        toolsEn: List<String>,
        toolsAr: List<String>,
        prepEn: List<String>,
        prepAr: List<String>,
        stepsEn: List<String>,
        stepsAr: List<String>
    ) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var overviewEn by remember { mutableStateOf("") }
    var overviewAr by remember { mutableStateOf("") }
    var toolsEnText by remember { mutableStateOf("") }
    var toolsArText by remember { mutableStateOf("") }
    var prepEnText by remember { mutableStateOf("") }
    var prepArText by remember { mutableStateOf("") }
    var stepsEnText by remember { mutableStateOf("") }
    var stepsArText by remember { mutableStateOf("") }

    var validationError by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.92f)
                .testTag("add_topic_dialog"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings["add_topic"] ?: "Add Custom Topic",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        if (categoryName != null) {
                            Text(
                                text = "Category: $categoryName",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    IconButton(onClick = onDismiss, modifier = Modifier.testTag("dialog_close_btn")) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                if (validationError) {
                    Text(
                        text = strings["validation_fail"] ?: "Validation Failed. Provide at least Topic Name and Overview.",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text(strings["title"] ?: "Topic Name (English/Medical)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_topic_name"),
                            singleLine = true
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = overviewEn,
                            onValueChange = { overviewEn = it },
                            label = { Text(strings["overview_en"] ?: "Overview (English)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_overview_en"),
                            minLines = 2
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = overviewAr,
                            onValueChange = { overviewAr = it },
                            label = { Text(strings["overview_ar"] ?: "Overview (Arabic)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_overview_ar"),
                            minLines = 2
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = toolsEnText,
                            onValueChange = { toolsEnText = it },
                            label = { Text(strings["tools_en"] ?: "Tools & Materials (English, line by line)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_tools_en"),
                            minLines = 2
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = toolsArText,
                            onValueChange = { toolsArText = it },
                            label = { Text(strings["tools_ar"] ?: "Tools & Materials (Arabic, line by line)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_tools_ar"),
                            minLines = 2
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = prepEnText,
                            onValueChange = { prepEnText = it },
                            label = { Text(strings["prep_en"] ?: "Prep steps (English, line by line)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_prep_en"),
                            minLines = 2
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = prepArText,
                            onValueChange = { prepArText = it },
                            label = { Text(strings["prep_ar"] ?: "Prep steps (Arabic, line by line)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_prep_ar"),
                            minLines = 2
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = stepsEnText,
                            onValueChange = { stepsEnText = it },
                            label = { Text(strings["steps_en"] ?: "Workflow steps (English, line by line)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_steps_en"),
                            minLines = 2
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = stepsArText,
                            onValueChange = { stepsArText = it },
                            label = { Text(strings["steps_ar"] ?: "Workflow steps (Arabic, line by line)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_steps_ar"),
                            minLines = 2
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(strings["close"] ?: "Close")
                    }

                    Button(
                        onClick = {
                            if (name.isBlank() || overviewEn.isBlank()) {
                                validationError = true
                            } else {
                                val toolsE = toolsEnText.split("\n").filter { it.isNotBlank() }
                                val toolsA = toolsArText.split("\n").filter { it.isNotBlank() }
                                val prepE = prepEnText.split("\n").filter { it.isNotBlank() }
                                val prepA = prepArText.split("\n").filter { it.isNotBlank() }
                                val stepsE = stepsEnText.split("\n").filter { it.isNotBlank() }
                                val stepsA = stepsArText.split("\n").filter { it.isNotBlank() }

                                onSave(
                                    name,
                                    overviewEn,
                                    if (overviewAr.isBlank()) "" else overviewAr,
                                    toolsE,
                                    if (toolsA.isEmpty()) toolsE else toolsA,
                                    prepE,
                                    if (prepA.isEmpty()) prepE else prepA,
                                    stepsE,
                                    if (stepsA.isEmpty()) stepsE else stepsA
                                )
                            }
                        },
                        modifier = Modifier
                            .weight(1.5f)
                            .testTag("save_topic_btn")
                    ) {
                        Text(strings["save"] ?: "Save")
                    }
                }
            }
        }
    }
}
