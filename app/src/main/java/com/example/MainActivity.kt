package com.example

import android.content.Context
import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.FirebaseRuntime
import com.example.data.HalloDeutschRepository
import com.example.data.HalloDeutschStore
import com.example.data.LocalHalloDeutschStore
import com.example.data.UiState
import com.example.data.UserProgress
import com.example.data.rememberGermanTts
import com.example.ui.auth.AuthScreen
import com.example.ui.auth.signOutWithCleanup
import com.example.ui.components.TopGamificationBar
import com.example.ui.screens.LearnPathScreen
import com.example.ui.screens.LessonExerciseScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.PronunciationGuideScreen
import com.example.ui.screens.VocabularyScreen
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.FeatherGreen
import com.example.ui.theme.HalloDeutschTheme
import com.example.ui.theme.extendedColors
import com.example.viewmodel.HalloDeutschViewModel
import com.google.firebase.auth.FirebaseAuth

private const val PREFS_NAME = "hallodeutsch_prefs"
private const val KEY_THEME_MODE = "theme_mode"
private const val KEY_OFFLINE_SESSION_ACTIVE = "offline_session_active"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val prefs = remember(context) {
                runCatching {
                    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                }.getOrNull()
            }
            var themeMode by remember {
                val saved = runCatching {
                    prefs?.getString(KEY_THEME_MODE, AppThemeMode.SYSTEM.name)
                }.getOrNull()
                mutableStateOf(
                    AppThemeMode.entries.firstOrNull { it.name == saved } ?: AppThemeMode.SYSTEM
                )
            }

            val darkTheme = when (themeMode) {
                AppThemeMode.SYSTEM -> isSystemInDarkTheme()
                AppThemeMode.LIGHT -> false
                AppThemeMode.DARK -> true
            }

            DisposableEffect(darkTheme) {
                enableEdgeToEdge(
                    statusBarStyle = if (darkTheme) {
                        SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
                    },
                    navigationBarStyle = if (darkTheme) {
                        SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
                    }
                )
                onDispose {}
            }

            HalloDeutschTheme(darkTheme = darkTheme) {
                AppContent(
                    themeMode = themeMode,
                    onChangeThemeMode = { nextMode ->
                        themeMode = nextMode
                        runCatching {
                            prefs?.edit()?.putString(KEY_THEME_MODE, nextMode.name)?.apply()
                        }
                    }
                )
            }
        }
    }
}

private enum class AppTab(
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
) {
    LEARN(R.string.nav_learn, Icons.Rounded.Home, Icons.Outlined.Home, "nav_tab_learn"),
    VOCAB(R.string.nav_vocab, Icons.Rounded.AutoStories, Icons.Outlined.AutoStories, "nav_tab_vocab"),
    PRONUNCIATION(R.string.nav_pronunciation, Icons.Rounded.RecordVoiceOver, Icons.Outlined.RecordVoiceOver, "nav_tab_pronunciation"),
    PROFILE(R.string.nav_profile, Icons.Rounded.Person, Icons.Outlined.Person, "nav_tab_profile")
}

@Composable
fun AppContent(
    themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    onChangeThemeMode: (AppThemeMode) -> Unit = {}
) {
    val context = LocalContext.current
    val prefs = remember(context) {
        runCatching { context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE) }.getOrNull()
    }
    val firebaseAuth = remember(context) { FirebaseRuntime.authOrNull(context) }
    var currentUser by remember(firebaseAuth) { mutableStateOf(firebaseAuth?.currentUser) }
    var offlineSessionActive by remember(firebaseAuth) {
        mutableStateOf(
            firebaseAuth == null &&
                runCatching { prefs?.getBoolean(KEY_OFFLINE_SESSION_ACTIVE, false) ?: false }
                    .getOrDefault(false)
        )
    }

    DisposableEffect(firebaseAuth) {
        if (firebaseAuth == null) {
            onDispose {}
        } else {
            val listener = FirebaseAuth.AuthStateListener { auth ->
                currentUser = auth.currentUser
            }
            firebaseAuth.addAuthStateListener(listener)
            onDispose { firebaseAuth.removeAuthStateListener(listener) }
        }
    }

    if (firebaseAuth == null) {
        if (!offlineSessionActive) {
            AuthScreen(
                firebaseConfigured = false,
                onAuthSuccess = {},
                onContinueOffline = {
                    offlineSessionActive = true
                    runCatching {
                        prefs?.edit()?.putBoolean(KEY_OFFLINE_SESSION_ACTIVE, true)?.apply()
                    }
                }
            )
        } else {
            val localStore = remember(context) { LocalHalloDeutschStore(context) }
            val offlineSubtitle = stringResource(R.string.profile_offline_subtitle)
            key(LocalHalloDeutschStore.LOCAL_USER_ID) {
                HalloDeutschAppSession(
                    store = localStore,
                    currentUserId = LocalHalloDeutschStore.LOCAL_USER_ID,
                    initialDisplayName = "Öğrenci",
                    userEmail = offlineSubtitle,
                    themeMode = themeMode,
                    onChangeThemeMode = onChangeThemeMode,
                    onSignOutAction = {
                        offlineSessionActive = false
                        runCatching {
                            prefs?.edit()?.putBoolean(KEY_OFFLINE_SESSION_ACTIVE, false)?.apply()
                        }
                    }
                )
            }
        }
        return
    }

    val user = currentUser
    if (user == null) {
        AuthScreen(
            firebaseConfigured = true,
            onAuthSuccess = { currentUser = FirebaseRuntime.authOrNull(context)?.currentUser }
        )
    } else {
        val uid = user.uid
        val displayName = user.displayName ?: user.email?.substringBefore("@") ?: "Öğrenci"
        val databaseId = remember(context) {
            runCatching { context.getString(R.string.firestore_database_id) }.getOrDefault("")
        }
        val firestore = remember(context, databaseId) {
            if (databaseId.isBlank()) null else FirebaseRuntime.firestoreOrNull(context, databaseId)
        }
        if (firestore == null) {
            val ext = MaterialTheme.extendedColors
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Bağlantı Hatası",
                        style = MaterialTheme.typography.headlineSmall,
                        color = ext.crimsonText
                    )
                    Text(
                        text = stringResource(R.string.auth_firebase_not_configured),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            return
        }

        val scope = rememberCoroutineScope()
        val credentialManager = remember(context) {
            runCatching { CredentialManager.create(context) }.getOrNull()
        }
        val cloudStore = remember(firestore, firebaseAuth) {
            HalloDeutschRepository(firestore, firebaseAuth)
        }
        key(uid) {
            HalloDeutschAppSession(
                store = cloudStore,
                currentUserId = uid,
                initialDisplayName = displayName,
                userEmail = user.email,
                themeMode = themeMode,
                onChangeThemeMode = onChangeThemeMode,
                onSignOutAction = {
                    signOutWithCleanup(
                        context = context,
                        credentialManager = credentialManager,
                        scope = scope
                    )
                }
            )
        }
    }
}

@Composable
private fun HalloDeutschAppSession(
    store: HalloDeutschStore,
    currentUserId: String,
    initialDisplayName: String,
    userEmail: String?,
    themeMode: AppThemeMode,
    onChangeThemeMode: (AppThemeMode) -> Unit,
    onSignOutAction: () -> Unit
) {
    val viewModel: HalloDeutschViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                HalloDeutschViewModel(
                    repository = store,
                    currentUserId = currentUserId,
                    initialDisplayName = initialDisplayName
                )
            }
        }
    )

    val tts = rememberGermanTts()

    val progressState by viewModel.userProgressState.collectAsStateWithLifecycle()
    val customWordsState by viewModel.customWordsState.collectAsStateWithLifecycle()
    val lessonSession by viewModel.lessonSession.collectAsStateWithLifecycle()
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    var currentTab by rememberSaveable { mutableStateOf(AppTab.LEARN) }

    LaunchedEffect(statusMessage) {
        val msg = statusMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    // Full-screen interactive Duolingo lesson takes over cleanly when active
    val activeSession = lessonSession
    if (activeSession != null) {
        LessonExerciseScreen(
            session = activeSession,
            tts = tts,
            onSubmitAnswer = { ok, label, pron, tip ->
                viewModel.submitAnswer(ok, label, pron, tip)
            },
            onAdvance = { viewModel.advanceLesson() },
            onRefillHearts = { viewModel.refillHearts() },
            onExit = { viewModel.exitLesson() }
        )
        return
    }

    // Return to Learn tab when pressing back on secondary tabs
    BackHandler(enabled = currentTab != AppTab.LEARN) {
        currentTab = AppTab.LEARN
    }

    val progress = when (val state = progressState) {
        is UiState.Success -> state.data
        else -> UserProgress(
            id = currentUserId,
            userId = currentUserId,
            displayName = initialDisplayName
        )
    }
    val customWords = (customWordsState as? UiState.Success)?.data ?: emptyList()
    val ext = MaterialTheme.extendedColors

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopGamificationBar(
                    streakDays = progress.streakDays,
                    totalXp = progress.totalXp,
                    hearts = progress.hearts,
                    onHeartsClick = {
                        if (progress.hearts < 5L) {
                            viewModel.refillHearts()
                        }
                    },
                    modifier = Modifier.statusBarsPadding()
                )
            },
            bottomBar = {
                if (!useNavRail) {
                    Column {
                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.outline,
                            thickness = 1.dp
                        )
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 0.dp
                        ) {
                            AppTab.entries.forEach { tab ->
                                val selected = currentTab == tab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { currentTab = tab },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = stringResource(tab.labelRes)
                                        )
                                    },
                                    label = { Text(stringResource(tab.labelRes)) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = ext.emeraldText,
                                        selectedTextColor = ext.emeraldText,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        indicatorColor = ext.emeraldContainer
                                    ),
                                    modifier = Modifier.testTag(tab.tag)
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        AppTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.labelRes)
                                    )
                                },
                                label = { Text(stringResource(tab.labelRes)) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = ext.emeraldText,
                                    selectedTextColor = ext.emeraldText,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    indicatorColor = ext.emeraldContainer
                                ),
                                modifier = Modifier.testTag(tab.tag)
                            )
                        }
                    }
                    VerticalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (val state = progressState) {
                        is UiState.Loading -> {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(color = FeatherGreen)
                            }
                        }

                        is UiState.Error -> {
                            Column(
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "Bağlantı Hatası",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = ext.crimsonText
                                )
                                Text(
                                    text = state.message,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        is UiState.Success -> {
                            when (currentTab) {
                                AppTab.LEARN -> LearnPathScreen(
                                    progress = state.data,
                                    tts = tts,
                                    onStartLesson = { lesson -> viewModel.startLesson(lesson) }
                                )

                                AppTab.VOCAB -> VocabularyScreen(
                                    progress = state.data,
                                    customWords = customWords,
                                    tts = tts,
                                    onToggleFavorite = { wordId -> viewModel.toggleFavoriteWord(wordId) },
                                    onAddCustomWord = { german, article, turkish, pron, example, unit, onDone ->
                                        viewModel.addCustomWord(german, article, turkish, pron, example, unit, onDone)
                                    },
                                    onToggleCustomMastered = { wordId, mastered ->
                                        viewModel.toggleCustomWordMastered(wordId, mastered)
                                    },
                                    onDeleteCustomWord = { wordId -> viewModel.deleteCustomWord(wordId) }
                                )

                                AppTab.PRONUNCIATION -> PronunciationGuideScreen(tts = tts)

                                AppTab.PROFILE -> ProfileScreen(
                                    progress = state.data,
                                    userEmail = userEmail,
                                    customWordCount = customWords.size,
                                    themeMode = themeMode,
                                    onChangeThemeMode = onChangeThemeMode,
                                    onUpdateSettings = { name, goal ->
                                        viewModel.updateProfileSettings(name, goal)
                                    },
                                    onRefillHearts = { viewModel.refillHearts() },
                                    onSignOut = onSignOutAction
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
