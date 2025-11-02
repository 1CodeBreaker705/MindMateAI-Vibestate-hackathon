package com.runanywhere.startup_hackathon20

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.runanywhere.startup_hackathon20.data.*
import com.runanywhere.startup_hackathon20.ui.theme.Startup_hackathon20Theme
import java.text.SimpleDateFormat
import java.util.*
import java.util.Calendar
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    private val viewModel: MindMirrorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Startup_hackathon20Theme {
                MindMateApp(viewModel)
            }
        }
    }
}

// Modern Navigation State
enum class NavDestination {
    HOME, JOURNAL, STATISTICS, SUPPORT, SETTINGS
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MindMateApp(viewModel: MindMirrorViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val statusMessage by viewModel.statusMessage.collectAsState()
    var selectedNav by remember { mutableStateOf(NavDestination.HOME) }

    // Handle navigation based on screen state
    LaunchedEffect(currentScreen) {
        selectedNav = when (currentScreen) {
            is MindMirrorScreen.Home -> NavDestination.HOME
            is MindMirrorScreen.Journal -> NavDestination.JOURNAL
            is MindMirrorScreen.MoodTimeline -> NavDestination.STATISTICS
            else -> selectedNav
        }
    }

    Scaffold(
        topBar = {
            ModernTopBar(
                currentScreen = currentScreen,
                onNavigateToSettings = { viewModel.navigateToModelSetup() }
            )
        },
        bottomBar = {
            if (currentScreen !is MindMirrorScreen.ModelSetup &&
                currentScreen !is MindMirrorScreen.ReflectionDisplay
            ) {
                ModernBottomNavBar(
                    selectedNav = selectedNav,
                    onNavSelected = { nav ->
                        selectedNav = nav
                        when (nav) {
                            NavDestination.HOME -> viewModel.navigateToHome()
                            NavDestination.JOURNAL -> viewModel.navigateToJournal()
                            NavDestination.STATISTICS -> viewModel.navigateToMoodTimeline()
                            NavDestination.SUPPORT -> { /* Handle support screen */
                            }

                            NavDestination.SETTINGS -> viewModel.navigateToModelSetup()
                        }
                    }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val screen = currentScreen) {
                is MindMirrorScreen.Home -> ModernHomeScreen(viewModel)
                is MindMirrorScreen.ModelSetup -> ModelSetupScreen(viewModel)
                is MindMirrorScreen.ReflectionDisplay ->
                    ModernReflectionScreen(viewModel, screen.reflection, screen.userInput)

                is MindMirrorScreen.Journal -> ModernJournalScreen(viewModel)
                is MindMirrorScreen.MoodTimeline ->
                    if (selectedNav == NavDestination.STATISTICS) {
                        ModernStatisticsScreen(viewModel)
                    } else {
                        MoodTimelineScreen(viewModel)
                    }
            }

            // Support Screen Overlay
            if (selectedNav == NavDestination.SUPPORT) {
                SafetyAndSupportScreen(onClose = { selectedNav = NavDestination.HOME })
            }

            // Modern Status Toast - Show for model/download/load, and "Saved"/"generated". Use timed/delayed toast for "generated" and journal entries.
            ModernStatusToastHandler(
                message = statusMessage,
                currentScreen = currentScreen
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ModernHomeScreen(viewModel: MindMirrorViewModel) {
    val isAnalyzing by viewModel.isAnalyzing.collectAsState()
    var userInput by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)
                    )
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(20.dp))
                // Modern Breathing Logo with User Logo
                ModernBreathingLogo(isAnimating = isAnalyzing)
            }

            item {
                Text(
                    text = "How are you feeling today?",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            item {
                Text(
                    text = "Your emotions matter. Share what's on your mind...",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }

            item {
                // Modern Input Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    OutlinedTextField(
                        value = userInput,
                        onValueChange = { userInput = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        placeholder = {
                            Text(
                                "I'm feeling...\n\nExample: \"I'm anxious about my presentation tomorrow\"",
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                            )
                        },
                        minLines = 4,
                        maxLines = 8,
                        enabled = !isAnalyzing,
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = MaterialTheme.colorScheme.primary
                        )
                    )
                }
            }

            item {
                // Modern Analyze Button
                Button(
                    onClick = {
                        if (userInput.isNotBlank()) {
                            viewModel.analyzeEmotion(userInput)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    enabled = !isAnalyzing && userInput.isNotBlank(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    if (isAnalyzing) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Analyzing...", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    } else {
                        Text(
                            "✨ Analyze My Emotion",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            item {
                // Quick emotion suggestions
                Text(
                    text = "Not sure what to write? Try:",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                // All emotion chips in a responsive FlowRow
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SuggestionChip(
                        onClick = { userInput = "I'm feeling really angry right now" },
                        label = {
                            Text(
                                "Angry 😡",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I feel sad and lonely" },
                        label = {
                            Text(
                                "Sad 😢",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I'm really happy today!" },
                        label = {
                            Text(
                                "Happy 😊",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I feel calm and peaceful" },
                        label = {
                            Text(
                                "Calm 😌",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I'm feeling anxious about everything" },
                        label = {
                            Text(
                                "Anxious 😰",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I'm feeling loved and grateful" },
                        label = {
                            Text(
                                "Love 🥰",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I'm scared and fearful" },
                        label = {
                            Text(
                                "Fear 😱",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I'm surprised by what happened" },
                        label = {
                            Text(
                                "Surprise 😮",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I feel guilty about what I did" },
                        label = {
                            Text(
                                "Guilty 😔",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I feel embarrassed and awkward" },
                        label = {
                            Text(
                                "Embarrassed 😬",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I feel disgusted by the situation" },
                        label = {
                            Text(
                                "Disgust 😒",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I'm feeling neutral, just okay" },
                        label = {
                            Text(
                                "Neutral 😐",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I'm confused and uncertain" },
                        label = {
                            Text(
                                "Confused 🤔",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                    SuggestionChip(
                        onClick = { userInput = "I feel determined and motivated" },
                        label = {
                            Text(
                                "Determined 😤",
                                fontSize = 11.sp,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ModernBreathingLogo(isAnimating: Boolean) {
    val infiniteTransition = rememberInfiniteTransition(label = "breathing")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    Box(
        modifier = Modifier.size(200.dp),
        contentAlignment = Alignment.Center
    ) {
        // Outer glow ring - always animate
        Box(
            modifier = Modifier
                .size(180.dp)
                .scale(scale)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                            Color.Transparent
                        )
                    ),
                    shape = CircleShape
                )
        )

        // Middle ring - always animate
        Box(
            modifier = Modifier
                .size(150.dp)
                .scale(scale)
                .border(
                    width = 2.dp,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                    shape = CircleShape
                )
        )

        // Logo container - always animate
        Card(
            modifier = Modifier
                .size(120.dp)
                .scale(scale),
            shape = CircleShape,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.user_logo),
                    contentDescription = "MindMateAI Logo",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}

@Composable
fun ModelSetupScreen(viewModel: MindMirrorViewModel) {
    val availableModels by viewModel.availableModels.collectAsState()
    val downloadProgress by viewModel.downloadProgress.collectAsState()
    val currentModelId by viewModel.currentModelId.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Model Setup",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Download and load an AI model to get started",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { viewModel.refreshModels() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Refresh, "Refresh")
            Spacer(modifier = Modifier.width(8.dp))
            Text("Refresh Models")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(availableModels) { model ->
                ModelCard(
                    model = model,
                    currentModelId = currentModelId,
                    downloadProgress = downloadProgress,
                    onDownload = { viewModel.downloadModel(model.id) },
                    onLoad = { viewModel.loadModel(model.id) }
                )
            }
        }
    }
}

@Composable
fun ModelCard(
    model: com.runanywhere.sdk.models.ModelInfo,
    currentModelId: String?,
    downloadProgress: Float?,
    onDownload: () -> Unit,
    onLoad: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = model.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "AI Model",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (currentModelId == model.id) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = "LOADED",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (model.isDownloaded) {
                    Button(
                        onClick = onLoad,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.PlayArrow, "Load", modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Load")
                    }
                } else {
                    Button(
                        onClick = onDownload,
                        modifier = Modifier.weight(1f),
                        enabled = downloadProgress == null
                    ) {
                        Icon(
                            Icons.Default.Add,
                            "Download",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Download")
                    }
                }
            }

            if (downloadProgress != null) {
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = downloadProgress,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = "${(downloadProgress * 100).toInt()}%",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}

@Composable
fun ModernReflectionScreen(
    viewModel: MindMirrorViewModel,
    reflection: EmotionReflection,
    userInput: String
) {
    val isChatMode by viewModel.isChatMode.collectAsState()
    val isGenerating by viewModel.isGeneratingReflection.collectAsState()

    if (isChatMode) {
        ChatModeScreen(viewModel, reflection.emotion)
    } else {
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                reflection.emotion.getBackgroundColor(),
                                MaterialTheme.colorScheme.surface
                            )
                        )
                    )
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    ModernEmotionHeaderCard(reflection)
                }

                item {
                    ModernQuoteCard(reflection)
                }

                item {
                    ModernAdviceCard(reflection)
                }

                item {
                    ModernActivitiesCard(reflection)
                }

                item {
                    ModernAffirmationCard(reflection)
                }

                reflection.transitionSuggestion?.let { transition ->
                    item {
                        ModernTransitionCard(transition)
                    }
                }

                item {
                    ModernActionButtonsCard(
                        viewModel = viewModel,
                        reflection = reflection,
                        userInput = userInput,
                        isGenerating = isGenerating
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            // Floating Home Button
            FloatingActionButton(
                onClick = { viewModel.navigateToHome() },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp),
                containerColor = Color.White,
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = 8.dp,
                    pressedElevation = 12.dp
                )
            ) {
                Icon(
                    Icons.Default.Home,
                    contentDescription = "Home",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Composable
fun EmotionHeaderCard(reflection: EmotionReflection) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = reflection.emotion.getPrimaryColor().copy(alpha = 0.2f)
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = reflection.emotion.getEmoji(),
                fontSize = 64.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = reflection.emotion.getDisplayName(),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = reflection.emotion.getDescription(),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "${(reflection.confidence * 100).toInt()}% confidence",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Black.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
fun QuoteCard(reflection: EmotionReflection) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "💭", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Inspirational Quote",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "\"${reflection.quote}\"",
                style = MaterialTheme.typography.bodyLarge,
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                color = Color.Black.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
fun AdviceCard(reflection: EmotionReflection) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "💡", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Practical Advice",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = reflection.advice,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
fun ActivitiesCard(reflection: EmotionReflection) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "🎨", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Try These Activities",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            reflection.activities.forEachIndexed { index, activity ->
                Row(
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    Text(
                        text = "${index + 1}. ",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = activity,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@Composable
fun AffirmationCard(reflection: EmotionReflection) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = reflection.emotion.getPrimaryColor().copy(alpha = 0.15f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "✨", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = reflection.affirmation,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                color = Color.Black
            )
        }
    }
}

@Composable
fun TransitionCard(transition: EmotionTransitionSuggestion) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = transition.targetEmotion.getPrimaryColor().copy(alpha = 0.2f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "🎯", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Emotion Shift Suggestion",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = transition.currentEmotion.getEmoji(),
                    fontSize = 32.sp
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = "→", fontSize = 24.sp, color = Color.Black)
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = transition.targetEmotion.getEmoji(),
                    fontSize = 32.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = transition.message,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = Color.Black.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Quick Actions:",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))

            transition.quickActions.forEachIndexed { index, action ->
                Row(modifier = Modifier.padding(vertical = 4.dp)) {
                    Text(
                        text = "${index + 1}. ",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = action,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@Composable
fun ActionButtonsCard(
    viewModel: MindMirrorViewModel,
    reflection: EmotionReflection,
    userInput: String,
    isGenerating: Boolean
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { viewModel.generateMoreReflections() },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isGenerating
            ) {
                if (isGenerating) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = Color.White
                    )
                } else {
                    Icon(Icons.Default.Refresh, null, modifier = Modifier.size(18.dp))
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text("See More Reflections")
            }

            Button(
                onClick = { viewModel.startChatMode(reflection.emotion) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Info, null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Chat with MindMateAI")
            }

            Button(
                onClick = { viewModel.saveToJournal(reflection, userInput) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Star, null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Save to Journal")
            }
        }
    }
}

@Composable
fun ChatModeScreen(viewModel: MindMirrorViewModel, emotion: EmotionType) {
    val chatMessages by viewModel.chatMessages.collectAsState()
    var messageInput by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    // Auto-scroll to bottom when new messages arrive
    LaunchedEffect(chatMessages.size) {
        if (chatMessages.isNotEmpty()) {
            listState.animateScrollToItem(chatMessages.size - 1)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            emotion.getBackgroundColor(),
                            MaterialTheme.colorScheme.surface
                        )
                    )
                )
        ) {
            // Header
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = emotion.getPrimaryColor().copy(alpha = 0.15f)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.user_logo),
                            contentDescription = "MindMateAI",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                        )
                        Column {
                            Text(
                                text = "Chat Mode",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                            Text(
                                text = "${emotion.getEmoji()} ${emotion.getDisplayName()}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Black.copy(alpha = 0.7f)
                            )
                        }
                    }
                    IconButton(onClick = { viewModel.exitChatMode() }) {
                        Icon(Icons.Default.Close, "Exit", tint = Color.Black)
                    }
                }
            }

            // Messages
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                state = listState
            ) {
                items(chatMessages) { message ->
                    ChatBubble(message)
                }
            }

            // Input
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = messageInput,
                        onValueChange = { messageInput = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Share more...") },
                        shape = RoundedCornerShape(24.dp),
                        maxLines = 4
                    )
                    FilledIconButton(
                        onClick = {
                            if (messageInput.isNotBlank()) {
                                viewModel.sendChatMessage(messageInput)
                                messageInput = ""
                            }
                        },
                        modifier = Modifier.size(56.dp)
                    ) {
                        Icon(Icons.Default.Send, "Send")
                    }
                }
            }
        }

        // Floating Home Button
        FloatingActionButton(
            onClick = { viewModel.navigateToHome() },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp),
            containerColor = Color.White,
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 8.dp,
                pressedElevation = 12.dp
            )
        ) {
            Icon(
                Icons.Default.Home,
                contentDescription = "Home",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = if (message.isUser)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text = message.text,
                modifier = Modifier.padding(12.dp),
                color = if (message.isUser) Color.White else Color.Black
            )
        }
    }
}

@Composable
fun ModernJournalScreen(viewModel: MindMirrorViewModel) {
    val journalEntries by viewModel.journalEntries.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)
                    )
                )
            )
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
                Column {
                    Text(
                        text = "📔 Mood Journal",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${journalEntries.size} ${if (journalEntries.size == 1) "entry" else "entries"}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (journalEntries.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.user_logo),
                            contentDescription = "Empty",
                            modifier = Modifier
                                .size(120.dp)
                                .alpha(0.5f)
                        )
                        Text(
                            text = "Your journal is empty",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Start analyzing your emotions\nto build your personal journal",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(journalEntries) { entry ->
                        ModernJournalEntryCard(entry, viewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun ModernJournalEntryCard(entry: MoodJournalEntry, viewModel: MindMirrorViewModel) {
    val dateFormat = remember { SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault()) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = entry.reflection.emotion.getBackgroundColor()
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = entry.reflection.emotion.getPrimaryColor().copy(alpha = 0.2f),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = entry.reflection.emotion.getEmoji(),
                                fontSize = 24.sp
                            )
                        }
                    }
                    Column {
                        Text(
                            text = entry.reflection.emotion.getDisplayName(),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            text = dateFormat.format(Date(entry.timestamp)),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Black.copy(alpha = 0.6f)
                        )
                    }
                }

                IconButton(
                    onClick = { viewModel.deleteJournalEntry(entry.id) }
                ) {
                    Icon(
                        Icons.Default.Delete,
                        "Delete",
                        tint = Color.Black.copy(alpha = 0.5f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.White.copy(alpha = 0.5f)
            ) {
                Text(
                    text = entry.userInput,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Black.copy(alpha = 0.8f),
                    modifier = Modifier.padding(12.dp),
                    maxLines = 3
                )
            }
        }
    }
}

@Composable
fun MoodTimelineScreen(viewModel: MindMirrorViewModel) {
    // Original timeline screen implementation
    ModernStatisticsScreen(viewModel)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModernTopBar(
    currentScreen: MindMirrorScreen,
    onNavigateToSettings: () -> Unit
) {
    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // User Logo
                Image(
                    painter = painterResource(id = R.drawable.user_logo),
                    contentDescription = "MindMateAI Logo",
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                )
                Column {
                    Text(
                        text = "MindMateAI",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    // Privacy badge
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFF4CAF50).copy(alpha = 0.2f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .background(Color(0xFF4CAF50), CircleShape)
                                )
                                Text(
                                    text = "100% Privacy",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF4CAF50),
                                    fontSize = 10.sp
                                )
                            }
                        }
                    }
                }
            }
        },
        actions = {
            if (currentScreen !is MindMirrorScreen.ModelSetup) {
                IconButton(onClick = onNavigateToSettings) {
                    Icon(Icons.Default.Settings, "Settings")
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    )
}

@Composable
fun ModernBottomNavBar(
    selectedNav: NavDestination,
    onNavSelected: (NavDestination) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = selectedNav == NavDestination.HOME,
            onClick = { onNavSelected(NavDestination.HOME) },
            icon = { Icon(Icons.Default.Home, "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = selectedNav == NavDestination.JOURNAL,
            onClick = { onNavSelected(NavDestination.JOURNAL) },
            icon = { Icon(Icons.Default.Edit, "Journal") },
            label = { Text("Journal") }
        )
        NavigationBarItem(
            selected = selectedNav == NavDestination.STATISTICS,
            onClick = { onNavSelected(NavDestination.STATISTICS) },
            icon = { Icon(Icons.Default.Info, "Stats") },
            label = { Text("Insights") }
        )
        NavigationBarItem(
            selected = selectedNav == NavDestination.SUPPORT,
            onClick = { onNavSelected(NavDestination.SUPPORT) },
            icon = { Icon(Icons.Default.FavoriteBorder, "Support") },
            label = { Text("Support") }
        )
    }
}

@Composable
fun ModernStatusToastHandler(
    message: String,
    currentScreen: MindMirrorScreen
) {
    var visible by remember { mutableStateOf(false) }
    var shownMessage by remember { mutableStateOf("") }
    val showDuration = if (
        message.contains("Saved", ignoreCase = true) ||
        message.contains("generated", ignoreCase = true)
    ) 2200L else 3400L

    // Show toast when needed
    LaunchedEffect(message) {
        if (message.isNotEmpty() &&
            (message.contains("model", ignoreCase = true)
                    || message.contains("download", ignoreCase = true)
                    || message.contains("load", ignoreCase = true)
                    || message.contains("Saved", ignoreCase = true)
                    || message.contains("generated", ignoreCase = true)
                    || currentScreen is MindMirrorScreen.ModelSetup)
        ) {
            shownMessage = message
            visible = true
            kotlinx.coroutines.delay(showDuration)
            visible = false
        } else {
            visible = false
        }
    }

    if (visible && shownMessage.isNotEmpty()) {
        ModernStatusToast(shownMessage)
    }
}

@Composable
fun ModernStatusToast(message: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Surface(
            modifier = Modifier.alpha(0.99f),
            color = Color.White,
            shape = RoundedCornerShape(18.dp),
            shadowElevation = 16.dp
        ) {
            Row(
                modifier = Modifier
                    .padding(horizontal = 28.dp, vertical = 16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    Icons.Default.Info,
                    contentDescription = "Status",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = if (message.contains("generated", ignoreCase = true))
                        "New reflection generated"
                    else message,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
fun ModernEmotionHeaderCard(reflection: EmotionReflection) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White,
                            reflection.emotion.getPrimaryColor().copy(alpha = 0.05f)
                        )
                    )
                )
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Emoji in circular background
            Surface(
                shape = CircleShape,
                color = reflection.emotion.getPrimaryColor().copy(alpha = 0.12f),
                modifier = Modifier.size(110.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Text(
                        text = reflection.emotion.getEmoji(),
                        fontSize = 52.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = reflection.emotion.getDisplayName(),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1A1A)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = reflection.emotion.getDescription(),
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFF4A4A4A),
                textAlign = TextAlign.Center,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Confidence meter
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = reflection.emotion.getPrimaryColor().copy(alpha = 0.08f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Confidence:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF6A6A6A),
                        fontWeight = FontWeight.Medium
                    )
                    LinearProgressIndicator(
                        progress = { reflection.confidence },
                        modifier = Modifier
                            .width(110.dp)
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = reflection.emotion.getPrimaryColor(),
                        trackColor = reflection.emotion.getPrimaryColor().copy(alpha = 0.15f)
                    )
                    Text(
                        text = "${(reflection.confidence * 100).toInt()}%",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = reflection.emotion.getPrimaryColor()
                    )
                }
            }
        }
    }
}

@Composable
fun ModernQuoteCard(reflection: EmotionReflection) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = reflection.emotion.getPrimaryColor().copy(alpha = 0.12f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = "💭", fontSize = 24.sp)
                    }
                }
                Text(
                    text = "Inspirational Quote",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1A1A)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = reflection.emotion.getPrimaryColor().copy(alpha = 0.06f)
            ) {
                Text(
                    text = "\"${reflection.quote}\"",
                    style = MaterialTheme.typography.bodyLarge,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                    color = Color(0xFF2A2A2A),
                    lineHeight = 28.sp,
                    modifier = Modifier.padding(20.dp),
                    fontSize = 17.sp
                )
            }
        }
    }
}

@Composable
fun ModernAdviceCard(reflection: EmotionReflection) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = reflection.emotion.getPrimaryColor().copy(alpha = 0.12f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = "💡", fontSize = 24.sp)
                    }
                }
                Text(
                    text = "Practical Advice",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1A1A)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = reflection.advice,
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFF2A2A2A),
                lineHeight = 26.sp,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
fun ModernActivitiesCard(reflection: EmotionReflection) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = reflection.emotion.getPrimaryColor().copy(alpha = 0.12f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = "🎨", fontSize = 24.sp)
                    }
                }
                Text(
                    text = "Try These Activities",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1A1A)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            reflection.activities.forEachIndexed { index, activity ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = reflection.emotion.getPrimaryColor().copy(alpha = 0.06f)
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = reflection.emotion.getPrimaryColor(),
                            modifier = Modifier.size(28.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${index + 1}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 15.sp
                                )
                            }
                        }
                        Text(
                            text = activity,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFF2A2A2A),
                            modifier = Modifier.weight(1f),
                            lineHeight = 24.sp,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ModernAffirmationCard(reflection: EmotionReflection) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            reflection.emotion.getPrimaryColor().copy(alpha = 0.08f),
                            Color.White
                        )
                    )
                )
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "✨", fontSize = 40.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = reflection.affirmation,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Color(0xFF1A1A1A),
                lineHeight = 32.sp
            )
        }
    }
}

@Composable
fun ModernTransitionCard(transition: EmotionTransitionSuggestion) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = transition.targetEmotion.getPrimaryColor().copy(alpha = 0.12f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = "🎯", fontSize = 24.sp)
                    }
                }
                Text(
                    text = "Emotion Shift Guide",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1A1A)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Transition visual
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = transition.targetEmotion.getPrimaryColor().copy(alpha = 0.06f)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            shape = CircleShape,
                            color = transition.currentEmotion.getPrimaryColor().copy(alpha = 0.15f),
                            modifier = Modifier.size(68.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = transition.currentEmotion.getEmoji(), fontSize = 36.sp)
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = transition.currentEmotion.getDisplayName(),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF6A6A6A),
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Icon(
                        Icons.Default.ArrowForward,
                        contentDescription = "to",
                        modifier = Modifier.size(32.dp),
                        tint = transition.targetEmotion.getPrimaryColor()
                    )

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            shape = CircleShape,
                            color = transition.targetEmotion.getPrimaryColor().copy(alpha = 0.15f),
                            modifier = Modifier.size(68.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = transition.targetEmotion.getEmoji(), fontSize = 36.sp)
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = transition.targetEmotion.getDisplayName(),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = transition.targetEmotion.getPrimaryColor()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = transition.message,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = Color(0xFF2A2A2A),
                lineHeight = 26.sp,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Quick Actions:",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1A1A)
            )

            Spacer(modifier = Modifier.height(12.dp))

            transition.quickActions.forEachIndexed { index, action ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = transition.targetEmotion.getPrimaryColor().copy(alpha = 0.06f)
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = transition.targetEmotion.getPrimaryColor(),
                            modifier = Modifier.size(28.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${index + 1}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 15.sp
                                )
                            }
                        }
                        Text(
                            text = action,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFF2A2A2A),
                            modifier = Modifier.weight(1f),
                            lineHeight = 24.sp,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ModernActionButtonsCard(
    viewModel: MindMirrorViewModel,
    reflection: EmotionReflection,
    userInput: String,
    isGenerating: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { viewModel.generateMoreReflections() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = !isGenerating,
                shape = RoundedCornerShape(12.dp)
            ) {
                if (isGenerating) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Generating...")
                } else {
                    Icon(Icons.Default.Refresh, null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("See More Reflections", fontWeight = FontWeight.Medium)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { viewModel.startChatMode(reflection.emotion) },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.Black
                    )
                ) {
                    Icon(
                        Icons.Default.Info,
                        null,
                        modifier = Modifier.size(18.dp),
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Chat", fontWeight = FontWeight.Medium, color = Color.Black)
                }

                Button(
                    onClick = { viewModel.saveToJournal(reflection, userInput) },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Star, null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save", fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun ModernStatisticsScreen(viewModel: MindMirrorViewModel) {
    val journalEntries by viewModel.journalEntries.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)
                    )
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column {
                        Text(
                            text = "📊 Emotional Insights",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Your mood analytics",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (journalEntries.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(40.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text(text = "📈", fontSize = 64.sp)
                            Text(
                                text = "No data yet",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Start tracking your emotions\nto see insights here",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                // Summary Stats
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatsCard(
                            title = "Total",
                            value = "${journalEntries.size}",
                            subtitle = "entries",
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f)
                        )

                        val mostCommon = journalEntries
                            .groupBy { it.reflection.emotion }
                            .maxByOrNull { it.value.size }

                        StatsCard(
                            title = "Most Felt",
                            value = mostCommon?.key?.getEmoji() ?: "—",
                            subtitle = mostCommon?.key?.getDisplayName() ?: "None",
                            color = mostCommon?.key?.getPrimaryColor() ?: Color.Gray,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Emotion Distribution
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(
                                text = "Emotion Distribution",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            val emotionCounts = journalEntries
                                .groupBy { it.reflection.emotion }
                                .mapValues { it.value.size }
                                .toList()
                                .sortedByDescending { it.second }

                            val total = journalEntries.size.toFloat()

                            emotionCounts.forEach { (emotion, count) ->
                                EmotionStatBar(
                                    emotion = emotion,
                                    count = count,
                                    percentage = (count / total * 100).roundToInt()
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                            }
                        }
                    }
                }

                // Mood Trend (Last 7 days)
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(
                                text = "Recent Mood Trend",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Last 7 days",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            val sevenDaysAgo =
                                System.currentTimeMillis() - (7 * 24 * 60 * 60 * 1000)
                            val recentEntries =
                                journalEntries.filter { it.timestamp >= sevenDaysAgo }

                            if (recentEntries.isEmpty()) {
                                Text(
                                    text = "No entries in the last 7 days",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            } else {
                                SimpleMoodChart(entries = recentEntries.reversed())
                            }
                        }
                    }
                }

                // Insights
                item {
                    InsightsCard(journalEntries)
                }
            }
        }
    }
}

@Composable
fun StatsCard(
    title: String,
    value: String,
    subtitle: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = color.copy(alpha = 0.1f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = color
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = color.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
fun EmotionStatBar(emotion: EmotionType, count: Int, percentage: Int) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = emotion.getEmoji(), fontSize = 20.sp)
                Text(
                    text = emotion.getDisplayName(),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
            }
            Text(
                text = "$count ($percentage%)",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = emotion.getPrimaryColor()
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { percentage / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = emotion.getPrimaryColor(),
        )
    }
}

@Composable
fun SimpleMoodChart(entries: List<MoodJournalEntry>) {
    val calendar = Calendar.getInstance()
    val today = calendar.get(Calendar.DAY_OF_WEEK)

    // Create a map of day of week to entries
    val entriesByDay = entries.groupBy { entry ->
        val cal = Calendar.getInstance()
        cal.timeInMillis = entry.timestamp
        cal.get(Calendar.DAY_OF_WEEK)
    }

    // Get all emotion counts for the period
    val allEmotionCounts = entries
        .groupBy { it.reflection.emotion }
        .mapValues { it.value.size }

    // Show Sunday-Friday in one row, Saturday in a new row
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom
    ) {
        for (dayOfWeek in Calendar.SUNDAY..Calendar.FRIDAY) {
            val dayEntries = entriesByDay[dayOfWeek] ?: emptyList()
            val dayName = SimpleDateFormat("EEEE", Locale.getDefault()).apply {
                calendar.set(Calendar.DAY_OF_WEEK, dayOfWeek)
            }.format(calendar.time)

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                DayPieChart(
                    entries = dayEntries,
                    isToday = dayOfWeek == today,
                    allEmotionCounts = allEmotionCounts
                )

                Text(
                    text = dayName.take(3),
                    style = MaterialTheme.typography.labelSmall,
                    color = if (dayOfWeek == today)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = if (dayOfWeek == today) FontWeight.Bold else FontWeight.Normal,
                    fontSize = 11.sp
                )
            }
        }
    }
    Spacer(modifier = Modifier.height(10.dp))
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.Bottom
    ) {
        val saturday = Calendar.SATURDAY
        val dayEntries = entriesByDay[saturday] ?: emptyList()
        val dayName = SimpleDateFormat("EEEE", Locale.getDefault()).apply {
            calendar.set(Calendar.DAY_OF_WEEK, saturday)
        }.format(calendar.time)

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            DayPieChart(
                entries = dayEntries,
                isToday = saturday == today,
                allEmotionCounts = allEmotionCounts
            )

            Text(
                text = dayName.take(3),
                style = MaterialTheme.typography.labelSmall,
                color = if (saturday == today)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = if (saturday == today) FontWeight.Bold else FontWeight.Normal,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun DayPieChart(
    entries: List<MoodJournalEntry>,
    isToday: Boolean,
    allEmotionCounts: Map<EmotionType, Int>
) {
    Box(
        modifier = Modifier.size(44.dp),
        contentAlignment = Alignment.Center
    ) {
        if (entries.isEmpty()) {
            // Empty state - gray circle
            Surface(
                shape = CircleShape,
                color = Color(0xFFE0E0E0),
                modifier = Modifier.size(40.dp)
            ) {}
            if (isToday) {
                // Today indicator ring
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                )
            }
        } else {
            // Group entries by emotion for this day
            val emotionCounts = entries
                .groupBy { it.reflection.emotion }
                .mapValues { it.value.size }

            val total = entries.size.toFloat()

            // Draw pie chart using Canvas
            androidx.compose.foundation.Canvas(
                modifier = Modifier.size(40.dp)
            ) {
                var startAngle = -90f // Start from top

                emotionCounts.forEach { (emotion, count) ->
                    val sweepAngle = (count / total) * 360f
                    drawArc(
                        color = emotion.getPrimaryColor(),
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = true
                    )
                    startAngle += sweepAngle
                }
            }

            if (isToday) {
                // Today indicator ring
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                )
            }
        }
    }
}

@Composable
fun InsightsCard(entries: List<MoodJournalEntry>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
        )
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = "💡", fontSize = 24.sp)
                Text(
                    text = "Insights",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            val mostCommon = entries
                .groupBy { it.reflection.emotion }
                .maxByOrNull { it.value.size }

            mostCommon?.let { (emotion, emotionEntries) ->
                Text(
                    text = "• You've felt ${
                        emotion.getDisplayName().lowercase()
                    } ${emotionEntries.size} times",
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            val recentEntry = entries.firstOrNull()
            recentEntry?.let {
                Text(
                    text = "• Last checked in: ${
                        SimpleDateFormat(
                            "MMM dd",
                            Locale.getDefault()
                        ).format(Date(it.timestamp))
                    }",
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Text(
                text = "• Keep tracking your emotions to discover more patterns",
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 22.sp
            )
        }
    }
}

@Composable
fun SafetyAndSupportScreen(onClose: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f))
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .align(Alignment.Center),
            shape = RoundedCornerShape(24.dp)
        ) {
            LazyColumn(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.user_logo),
                                contentDescription = "Logo",
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                            )
                            Column {
                                Text(
                                    text = "Safety & Support",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "We're here for you",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        IconButton(onClick = onClose) {
                            Icon(Icons.Default.Close, "Close")
                        }
                    }
                }

                item {
                    HorizontalDivider()
                }

                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(text = "⚠️", fontSize = 24.sp)
                            Column {
                                Text(
                                    text = "Important Disclaimer",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "MindMateAI is a wellness tool for emotional reflection and self-awareness. It is NOT a replacement for professional mental health care, therapy, or medical advice.",
                                    style = MaterialTheme.typography.bodySmall,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "🆘 Crisis Resources",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    SupportResourceCard(
                        title = "National Suicide Prevention Lifeline",
                        contact = "988 or 1-800-273-8255",
                        description = "24/7 free and confidential support"
                    )
                }

                item {
                    SupportResourceCard(
                        title = "Crisis Text Line",
                        contact = "Text HOME to 741741",
                        description = "24/7 crisis support via text"
                    )
                }

                item {
                    SupportResourceCard(
                        title = "SAMHSA National Helpline",
                        contact = "1-800-662-4357",
                        description = "Treatment referral and information"
                    )
                }

                item {
                    Text(
                        text = "🌐 Online Resources",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("• MentalHealth.gov", style = MaterialTheme.typography.bodyMedium)
                        Text(
                            "• NAMI.org (National Alliance on Mental Illness)",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            "• TherapyRoute.com (Find a therapist)",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            "• Headspace.com (Meditation & mindfulness)",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(text = "💙", fontSize = 24.sp)
                            Column {
                                Text(
                                    text = "You're not alone",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "If you're experiencing a mental health crisis or having thoughts of self-harm, please reach out to a professional immediately. Your life matters.",
                                    style = MaterialTheme.typography.bodySmall,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }

                item {
                    Button(
                        onClick = onClose,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Close")
                    }
                }
            }
        }
    }
}

@Composable
fun SupportResourceCard(title: String, contact: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = contact,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun TimelineEntry(entry: MoodJournalEntry) {
    val dateFormat = remember { SimpleDateFormat("MMM dd, hh:mm a", Locale.getDefault()) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = CircleShape,
            color = entry.reflection.emotion.getPrimaryColor(),
            modifier = Modifier.size(12.dp)
        ) {}

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = "${entry.reflection.emotion.getEmoji()} ${entry.reflection.emotion.getDisplayName()}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = dateFormat.format(Date(entry.timestamp)),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
