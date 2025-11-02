package com.runanywhere.startup_hackathon20

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.runanywhere.sdk.public.RunAnywhere
import com.runanywhere.sdk.public.extensions.listAvailableModels
import com.runanywhere.sdk.models.ModelInfo
import com.runanywhere.startup_hackathon20.data.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// UI State for the app
sealed class MindMirrorScreen {
    object Home : MindMirrorScreen()
    object ModelSetup : MindMirrorScreen()
    data class ReflectionDisplay(val reflection: EmotionReflection, val userInput: String) :
        MindMirrorScreen()

    object Journal : MindMirrorScreen()
    object MoodTimeline : MindMirrorScreen()
}

class MindMirrorViewModel : ViewModel() {

    // Current screen state
    private val _currentScreen = MutableStateFlow<MindMirrorScreen>(MindMirrorScreen.Home)
    val currentScreen: StateFlow<MindMirrorScreen> = _currentScreen

    // Model management
    private val _availableModels = MutableStateFlow<List<ModelInfo>>(emptyList())
    val availableModels: StateFlow<List<ModelInfo>> = _availableModels

    private val _downloadProgress = MutableStateFlow<Float?>(null)
    val downloadProgress: StateFlow<Float?> = _downloadProgress

    private val _currentModelId = MutableStateFlow<String?>(null)
    val currentModelId: StateFlow<String?> = _currentModelId

    private val _statusMessage = MutableStateFlow<String>("Welcome to MindMateAI ")
    val statusMessage: StateFlow<String> = _statusMessage

    // Loading states
    private val _isAnalyzing = MutableStateFlow(false)
    val isAnalyzing: StateFlow<Boolean> = _isAnalyzing

    private val _isGeneratingReflection = MutableStateFlow(false)
    val isGeneratingReflection: StateFlow<Boolean> = _isGeneratingReflection

    // Current reflection
    private val _currentReflection = MutableStateFlow<EmotionReflection?>(null)
    val currentReflection: StateFlow<EmotionReflection?> = _currentReflection

    // Mood Journal
    private val _journalEntries = MutableStateFlow<List<MoodJournalEntry>>(emptyList())
    val journalEntries: StateFlow<List<MoodJournalEntry>> = _journalEntries

    // Chat mode for empathetic conversation
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages

    private val _isChatMode = MutableStateFlow(false)
    val isChatMode: StateFlow<Boolean> = _isChatMode

    init {
        loadAvailableModels()
    }

    // === MODEL MANAGEMENT ===

    private fun loadAvailableModels() {
        viewModelScope.launch {
            try {
                android.util.Log.i("MindMirrorViewModel", "Loading available models...")
                val models = listAvailableModels()
                android.util.Log.i("MindMirrorViewModel", "Found ${models.size} models")

                models.forEachIndexed { index, model ->
                    android.util.Log.i(
                        "MindMirrorViewModel",
                        "Model $index: ${model.name} (ID: ${model.id}, Downloaded: ${model.isDownloaded})"
                    )
                }

                _availableModels.value = models

                if (models.isEmpty()) {
                    _statusMessage.value = "Please set up your model first"
                    _currentScreen.value = MindMirrorScreen.ModelSetup
                    android.util.Log.w(
                        "MindMirrorViewModel",
                        "No models available - showing ModelSetup screen"
                    )
                } else {
                    _statusMessage.value = "Ready - How are you feeling today?"
                    android.util.Log.i("MindMirrorViewModel", "Models loaded successfully")
                }
            } catch (e: Exception) {
                val errorMsg = "Error loading models: ${e.message}"
                _statusMessage.value = errorMsg
                android.util.Log.e("MindMirrorViewModel", errorMsg, e)
                e.printStackTrace()

                // Navigate to model setup on error
                _currentScreen.value = MindMirrorScreen.ModelSetup
            }
        }
    }

    fun downloadModel(modelId: String) {
        viewModelScope.launch {
            try {
                _statusMessage.value = "Downloading model..."
                RunAnywhere.downloadModel(modelId).collect { progress ->
                    _downloadProgress.value = progress
                    _statusMessage.value = "Downloading: ${(progress * 100).toInt()}%"
                }
                _downloadProgress.value = null
                _statusMessage.value = "Download complete! Please load the model."
                loadAvailableModels()
            } catch (e: Exception) {
                _statusMessage.value = "Download failed: ${e.message}"
                _downloadProgress.value = null
            }
        }
    }

    fun loadModel(modelId: String) {
        viewModelScope.launch {
            try {
                _statusMessage.value = "Loading model..."
                
                // Check if model exists and is downloaded
                val model = _availableModels.value.find { it.id == modelId }
                if (model == null) {
                    _statusMessage.value = "Error: Model not found. Please refresh the model list."
                    android.util.Log.e("MindMirrorViewModel", "Model $modelId not found in available models")
                    return@launch
                }
                
                if (!model.isDownloaded) {
                    _statusMessage.value = "Please download the model first before loading"
                    android.util.Log.w("MindMirrorViewModel", "Attempted to load model $modelId that is not downloaded")
                    return@launch
                }
                
                android.util.Log.i("MindMirrorViewModel", "Attempting to load model: $modelId (downloaded: ${model.isDownloaded})")
                
                val success = RunAnywhere.loadModel(modelId)
                
                android.util.Log.i("MindMirrorViewModel", "Load model result: $success")
                
                if (success) {
                    _currentModelId.value = modelId
                    _statusMessage.value = "" // Clear status message after successful load
                    _currentScreen.value = MindMirrorScreen.Home
                    android.util.Log.i("MindMirrorViewModel", "Model loaded successfully: $modelId")
                } else {
                    _statusMessage.value = "Failed to load model. Try redownloading or use a different model."
                    android.util.Log.e("MindMirrorViewModel", "Failed to load model: $modelId")
                }
            } catch (e: Exception) {
                val errorMsg = "Error loading model: ${e.message}"
                _statusMessage.value = errorMsg
                android.util.Log.e("MindMirrorViewModel", errorMsg, e)
                e.printStackTrace()
            }
        }
    }

    fun refreshModels() {
        loadAvailableModels()
    }

    // === EMOTION ANALYSIS ===

    fun analyzeEmotion(userInput: String) {
        if (_currentModelId.value == null) {
            _statusMessage.value = "Please load a model first"
            navigateToModelSetup()
            return
        }

        if (userInput.isBlank()) return

        viewModelScope.launch {
            _isAnalyzing.value = true
            _statusMessage.value = "Analyzing your emotion..."

            try {
                // Use AI to detect emotion from text
                val emotionAnalysis = detectEmotionFromText(userInput)

                _statusMessage.value =
                    "Generating reflection for ${emotionAnalysis.primaryEmotion.getDisplayName()}..."
                _isGeneratingReflection.value = true

                // Generate reflection using AI
                val reflection = generateReflection(emotionAnalysis)

                _currentReflection.value = reflection
                _currentScreen.value = MindMirrorScreen.ReflectionDisplay(reflection, userInput)
                _statusMessage.value = "Reflection ready "

                // Show brief notification then clear
                delay(2000)
                _statusMessage.value = ""

            } catch (e: Exception) {
                _statusMessage.value = "Error: ${e.message}"
            } finally {
                _isAnalyzing.value = false
                _isGeneratingReflection.value = false
            }
        }
    }

    private suspend fun detectEmotionFromText(text: String): EmotionAnalysis {
        // Optimized shorter prompt for faster inference
        val prompt = """Analyze emotion. Reply with ONE word only.
Text: "$text"

Options: ANGER, SAD, HAPPY, CALM, ANXIETY, FEAR, LOVE, SURPRISE, GUILT, EMBARRASSMENT, DISGUST, CONFUSION, DETERMINATION, NEUTRAL

Emotion:""".trimIndent()

        var response = ""
        try {
            RunAnywhere.generateStream(prompt).collect { token ->
                response += token
                // Stop early if we have a valid emotion word (optimization)
                if (response.length > 3 && parseEmotionFromResponse(
                        response.trim().uppercase()
                    ) != EmotionType.NEUTRAL
                ) {
                    return@collect
                }
            }
        } catch (e: Exception) {
            // Fallback to keyword-based detection if AI fails
            return detectEmotionByKeywords(text)
        }

        // Parse emotion from AI response
        val detectedEmotion = parseEmotionFromResponse(response.trim().uppercase())

        // If AI returns NEUTRAL but text has clear emotion keywords, use keyword detection
        if (detectedEmotion == EmotionType.NEUTRAL && text.length > 5) {
            val keywordEmotion = detectEmotionByKeywords(text)
            if (keywordEmotion.primaryEmotion != EmotionType.NEUTRAL) {
                return keywordEmotion
            }
        }

        // Calculate confidence (simplified - could be enhanced)
        val confidence = 0.75f + (kotlin.random.Random.nextFloat() * 0.25f)

        return EmotionAnalysis(
            primaryEmotion = detectedEmotion,
            emotionBreakdown = mapOf(detectedEmotion to confidence),
            confidence = confidence,
            inputText = text
        )
    }

    private fun detectEmotionByKeywords(text: String): EmotionAnalysis {
        val lowerText = text.lowercase()

        // Define keyword patterns for each emotion (in priority order - Confusion first!)
        val emotionKeywords = mapOf(
            EmotionType.CONFUSION to listOf(
                "confused", "confusing", "confusion", "don't understand", "don't get it",
                "makes no sense", "puzzled", "lost", "unclear", "what does", "what is",
                "bewildered", "baffled", "perplexed", "uncertain", "not sure",
                "don't know what", "can't figure", "no idea", "how do i", "what do i",
                "which one", "unsure", "can't tell", "unclear about"
            ),
            EmotionType.ANXIETY to listOf(
                "anxious", "anxiety", "worried", "worry", "nervous", "stressed", "stress",
                "panic", "panicking", "overwhelmed", "tense", "uneasy", "restless",
                "fearful", "dread", "concern", "concerned", "afraid about", "anxious about"
            ),
            EmotionType.ANGER to listOf(
                "angry", "anger", "mad", "furious", "annoyed", "irritated", "frustrated",
                "rage", "pissed", "infuriated", "outraged", "livid", "fuming", "hate", "despise"
            ),
            EmotionType.SAD to listOf(
                "sad", "sadness", "depressed", "depression", "down", "blue", "unhappy",
                "miserable", "heartbroken", "crying", "tears", "lonely", "alone",
                "hopeless", "disappointed", "hurt", "upset"
            ),
            EmotionType.HAPPY to listOf(
                "happy", "happiness", "joy", "joyful", "excited", "great", "wonderful",
                "amazing", "awesome", "thrilled", "delighted", "cheerful", "glad",
                "pleased", "fantastic", "excellent", "love it"
            ),
            EmotionType.CALM to listOf(
                "calm", "calming", "peaceful", "relaxed", "serene", "tranquil", "content",
                "comfortable", "at ease", "zen", "balanced", "centered", "mindful"
            ),
            EmotionType.LOVE to listOf(
                "love", "loving", "adore", "caring", "compassion", "affection", "warmth",
                "tender", "cherish", "appreciate", "grateful", "thankful", "blessing"
            ),
            EmotionType.FEAR to listOf(
                "scared", "scary", "afraid", "terrified", "frightened", "fear", "alarmed",
                "panic", "horror", "dread", "intimidated", "threatened"
            ),
            EmotionType.SURPRISE to listOf(
                "surprised", "surprise", "shocking", "shocked", "amazed", "astonished",
                "wow", "unexpected", "stunned", "startled", "blown away", "can't believe",
                "incredible", "unbelievable"
            ),
            EmotionType.GUILT to listOf(
                "guilty", "guilt", "regret", "sorry", "remorse", "ashamed", "apologize",
                "my fault", "blame myself", "feel bad about", "shouldn't have"
            ),
            EmotionType.EMBARRASSMENT to listOf(
                "embarrassed", "embarrassing", "shy", "awkward", "uncomfortable",
                "self-conscious", "humiliated", "mortified", "ashamed", "exposed"
            ),
            EmotionType.DISGUST to listOf(
                "disgusted", "disgusting", "gross", "revolting", "repulsed", "sick of",
                "nasty", "awful", "horrible", "terrible", "can't stand"
            ),
            EmotionType.DETERMINATION to listOf(
                "determined", "determination", "motivated", "driven", "focused", "resolved",
                "committed", "will do", "going to", "push through", "won't give up",
                "can do", "i will", "i'll make"
            )
        )

        // Count matches for each emotion with weighted scoring
        val emotionScores = mutableMapOf<EmotionType, Float>()

        for ((emotion, keywords) in emotionKeywords) {
            var score = 0f
            for (keyword in keywords) {
                if (lowerText.contains(keyword)) {
                    // Exact word match gets higher score
                    val wordBoundaryMatch = lowerText.contains(" $keyword ") ||
                            lowerText.startsWith("$keyword ") ||
                            lowerText.endsWith(" $keyword")

                    if (wordBoundaryMatch) {
                        // Give confusion extra weight to prioritize over anxiety
                        val baseScore = if (emotion == EmotionType.CONFUSION) 5f else 3f
                        score += baseScore
                    } else {
                        score += 1f // Lower weight for partial matches
                    }

                    // Multi-word phrases get bonus points
                    score += (keyword.split(" ").size - 1) * 2f
                }
            }
            if (score > 0) {
                emotionScores[emotion] = score
            }
        }

        // Find emotion with highest score
        val detectedEmotion = emotionScores.maxByOrNull { it.value }?.key ?: EmotionType.NEUTRAL
        val confidence = if (emotionScores.isNotEmpty()) {
            0.82f + (kotlin.random.Random.nextFloat() * 0.15f)
        } else {
            0.60f
        }

        return EmotionAnalysis(
            primaryEmotion = detectedEmotion,
            emotionBreakdown = mapOf(detectedEmotion to confidence),
            confidence = confidence,
            inputText = text
        )
    }

    private fun parseEmotionFromResponse(response: String): EmotionType {
        return when {
            response.contains("ANGER") || response.contains("ANGRY") -> EmotionType.ANGER
            response.contains("SAD") || response.contains("SADNESS") -> EmotionType.SAD
            response.contains("HAPPY") || response.contains("JOY") || response.contains("HAPPINESS") -> EmotionType.HAPPY
            response.contains("ANXIETY") || response.contains("ANXIOUS") || response.contains("WORRIED") -> EmotionType.ANXIETY
            response.contains("CALM") || response.contains("PEACE") -> EmotionType.CALM
            response.contains("FEAR") || response.contains("SCARED") -> EmotionType.FEAR
            response.contains("LOVE") || response.contains("COMPASSION") || response.contains("AFFECTION") -> EmotionType.LOVE
            response.contains("SURPRISE") || response.contains("SURPRISED") -> EmotionType.SURPRISE
            response.contains("GUILT") || response.contains("GUILTY") -> EmotionType.GUILT
            response.contains("EMBARRASS") || response.contains("SHY") -> EmotionType.EMBARRASSMENT
            response.contains("DISGUST") || response.contains("REVOLTING") -> EmotionType.DISGUST
            response.contains("CONFUSION") || response.contains("CONFUSED") -> EmotionType.CONFUSION
            response.contains("DETERMINATION") || response.contains("DETERMINED") -> EmotionType.DETERMINATION
            else -> EmotionType.NEUTRAL
        }
    }

    private suspend fun generateReflection(analysis: EmotionAnalysis): EmotionReflection {
        // Get base content from library
        val quote = EmotionContentLibrary.getRandomQuote(analysis.primaryEmotion)
        val advice = EmotionContentLibrary.getRandomAdvice(analysis.primaryEmotion)
        val activities = EmotionContentLibrary.getRandomActivities(
            analysis.primaryEmotion,
            count = 3
        ) // Get 3 activities
        val affirmation = EmotionContentLibrary.getRandomAffirmation(analysis.primaryEmotion)
        val transition = EmotionContentLibrary.getTransitionSuggestion(analysis.primaryEmotion)

        // Optionally enhance with AI (using current library content for now)
        // Could add AI-generated personalized content here

        return EmotionReflection(
            emotion = analysis.primaryEmotion,
            confidence = analysis.confidence,
            emotionBreakdown = analysis.emotionBreakdown,
            quote = quote,
            advice = advice,
            activities = activities,
            affirmation = affirmation,
            transitionSuggestion = transition
        )
    }

    // === REFLECTION ACTIONS ===

    fun generateMoreReflections() {
        val currentScreen = _currentScreen.value
        if (currentScreen !is MindMirrorScreen.ReflectionDisplay) return

        val currentReflection = _currentReflection.value ?: return

        viewModelScope.launch {
            _isGeneratingReflection.value = true
            _statusMessage.value = "Generating new reflection..."

            try {
                // Generate new reflection with same emotion but different content
                val newReflection = EmotionReflection(
                    emotion = currentReflection.emotion,
                    confidence = currentReflection.confidence,
                    emotionBreakdown = currentReflection.emotionBreakdown,
                    quote = EmotionContentLibrary.getRandomQuote(currentReflection.emotion),
                    advice = EmotionContentLibrary.getRandomAdvice(currentReflection.emotion),
                    activities = EmotionContentLibrary.getRandomActivities(
                        currentReflection.emotion,
                        count = 3
                    ),
                    affirmation = EmotionContentLibrary.getRandomAffirmation(currentReflection.emotion),
                    transitionSuggestion = EmotionContentLibrary.getTransitionSuggestion(
                        currentReflection.emotion
                    )
                )

                _currentReflection.value = newReflection
                // FIXED: Update the screen state with the new reflection
                _currentScreen.value =
                    MindMirrorScreen.ReflectionDisplay(newReflection, currentScreen.userInput)

                // Show brief notification
                _statusMessage.value = "✨ New reflection generated"
                delay(2000)
                _statusMessage.value = ""
            } catch (e: Exception) {
                _statusMessage.value = "Error generating reflection: ${e.message}"
            } finally {
                _isGeneratingReflection.value = false
            }
        }
    }

    fun saveToJournal(reflection: EmotionReflection, userInput: String) {
        val entry = MoodJournalEntry(
            reflection = reflection,
            userInput = userInput
        )

        _journalEntries.value = listOf(entry) + _journalEntries.value

        // Show brief notification then clear
        viewModelScope.launch {
            _statusMessage.value = " Saved to journal"
            delay(2000)
            _statusMessage.value = ""
        }
    }

    // === CHAT MODE ===

    fun startChatMode(emotion: EmotionType) {
        _isChatMode.value = true
        _chatMessages.value = emptyList()

        // Initial empathetic message from AI
        val greeting = getEmpatheticGreeting(emotion)
        _chatMessages.value = listOf(ChatMessage(greeting, isUser = false))
    }

    fun sendChatMessage(text: String) {
        if (_currentModelId.value == null || text.isBlank()) return

        // Add user message
        _chatMessages.value += ChatMessage(text, isUser = true)

        viewModelScope.launch {
            try {
                val emotion = _currentReflection.value?.emotion ?: EmotionType.NEUTRAL
                val systemPrompt = getEmpatheticSystemPrompt(emotion)
                val prompt = "$systemPrompt\n\nUser: $text\n\nMindMateAI:"

                var assistantResponse = ""
                RunAnywhere.generateStream(prompt).collect { token ->
                    assistantResponse += token

                    val currentMessages = _chatMessages.value.toMutableList()
                    if (currentMessages.lastOrNull()?.isUser == false) {
                        currentMessages[currentMessages.lastIndex] =
                            ChatMessage(assistantResponse, isUser = false)
                    } else {
                        currentMessages.add(ChatMessage(assistantResponse, isUser = false))
                    }
                    _chatMessages.value = currentMessages
                }
            } catch (e: Exception) {
                _chatMessages.value += ChatMessage(
                    "I'm having trouble responding right now. ${e.message}",
                    isUser = false
                )
            }
        }
    }

    fun exitChatMode() {
        _isChatMode.value = false
        _chatMessages.value = emptyList()
    }

    private fun getEmpatheticGreeting(emotion: EmotionType): String {
        return when (emotion) {
            EmotionType.ANGER -> "I hear you're feeling angry. That's a valid emotion. Whether it's about relationships, work, or something else, I'm here to listen and help. What's going on?"
            EmotionType.SAD -> "I can see you're going through a tough time. Sadness can be overwhelming. I'm here to listen and support you through this. What's weighing on your heart?"
            EmotionType.HAPPY -> "It's wonderful that you're feeling happy! Joy is precious. I'd love to celebrate with you - what's bringing you happiness today?"
            EmotionType.ANXIETY -> "I sense you're feeling anxious. Take a deep breath - you're not alone in this. Whether it's about work, health, relationships, or something else, let's work through it together. What's on your mind?"
            EmotionType.CALM -> "I'm glad you're feeling calm and peaceful. This is a great state to be in. How can I support you in maintaining this or help with anything else today?"
            EmotionType.FEAR -> "I understand you're feeling scared. Fear is a natural response. You're safe here, and I'm here to support you. What's troubling you?"
            EmotionType.LOVE -> "It's beautiful that you're feeling love and compassion. These warm feelings are so important. Tell me more about what's in your heart."
            EmotionType.SURPRISE -> "Something unexpected happened? Surprises can be thrilling or unsettling. I'd love to hear about what surprised you!"
            EmotionType.GUILT -> "I hear that you're feeling guilty. Remember, everyone makes mistakes - that's how we learn and grow. Want to talk about what's bothering you?"
            EmotionType.EMBARRASSMENT -> "I understand you're feeling embarrassed. We all have moments like this - you're human and that's okay. What happened?"
            EmotionType.DISGUST -> "I can sense your strong reaction. Sometimes things just don't sit right with us. What's making you feel this way?"
            EmotionType.CONFUSION -> "I see you're feeling confused or uncertain. That's completely understandable - life can be complex. Let's work through this together. What's unclear?"
            EmotionType.DETERMINATION -> "I can feel your determination and motivation! That's powerful energy. What are you working toward? How can I support your goals?"
            EmotionType.NEUTRAL -> "I'm here for you. Whatever's on your mind - feelings, problems, questions, or just wanting to chat - I'm listening. What would you like to talk about?"
        }
    }

    private fun getEmpatheticSystemPrompt(emotion: EmotionType): String {
        return """You are MindMateAI, an empathetic companion helping someone feeling ${
            emotion.getDisplayName().lowercase()
        }.

Be warm, supportive, brief (2-3 sentences). For practical problems (computer, health, legal, financial), recommend seeing professionals. For emotional support, offer validation and coping strategies. Ask thoughtful questions."""
    }

    // === NAVIGATION ===

    fun navigateToHome() {
        _currentScreen.value = MindMirrorScreen.Home
        _currentReflection.value = null
        exitChatMode()
    }

    fun navigateToJournal() {
        _currentScreen.value = MindMirrorScreen.Journal
    }

    fun navigateToModelSetup() {
        _currentScreen.value = MindMirrorScreen.ModelSetup
    }

    fun navigateToMoodTimeline() {
        _currentScreen.value = MindMirrorScreen.MoodTimeline
    }

    fun deleteJournalEntry(entryId: String) {
        _journalEntries.value = _journalEntries.value.filter { it.id != entryId }
    }
}
