package com.runanywhere.startup_hackathon20.data

import androidx.compose.ui.graphics.Color
import com.runanywhere.startup_hackathon20.ui.theme.*

// Emotion Types - Comprehensive set covering primary and secondary emotions
enum class EmotionType {
    // Primary Emotions (Core Six)
    ANGER, SAD, HAPPY, CALM, ANXIETY, LOVE,

    // Secondary Emotions (Extended Set)
    FEAR, SURPRISE, GUILT, EMBARRASSMENT, DISGUST, NEUTRAL, CONFUSION, DETERMINATION;

    fun getDisplayName(): String = when (this) {
        // Primary
        ANGER -> "Anger"
        SAD -> "Sadness"
        HAPPY -> "Happiness"
        CALM -> "Calm"
        ANXIETY -> "Anxiety"
        LOVE -> "Love/Compassion"

        // Secondary
        FEAR -> "Fear"
        SURPRISE -> "Surprise"
        GUILT -> "Guilt"
        EMBARRASSMENT -> "Embarrassment"
        DISGUST -> "Disgust"
        NEUTRAL -> "Neutral"
        CONFUSION -> "Confusion"
        DETERMINATION -> "Determination"
    }

    fun getPrimaryColor(): Color = when (this) {
        // Primary Emotions
        ANGER -> Color(0xFFFF6B6B)           // Red
        SAD -> Color(0xFF4A90E2)             // Blue
        HAPPY -> Color(0xFFFFB000)           // Darker yellow for better readability
        CALM -> Color(0xFF4CAF50)            // Darker green for better visibility
        ANXIETY -> Color(0xFF2196F3)         // Darker blue for better visibility
        LOVE -> Color(0xFFF7B2BD)            // Pink

        // Secondary Emotions
        FEAR -> Color(0xFFA98BE8)            // Purple
        SURPRISE -> Color(0xFFFFA726)        // Darker orange for better visibility
        GUILT -> Color(0xFFC49E85)           // Brown
        EMBARRASSMENT -> Color(0xFFF8B26A)   // Orange
        DISGUST -> Color(0xFF66BB6A)         // Darker green for better visibility
        NEUTRAL -> Color(0xFF757575)         // Darker gray for better visibility
        CONFUSION -> Color(0xFF9E9E9E)       // Darker gray for better visibility
        DETERMINATION -> Color(0xFFE14E3A)   // Red-orange
    }

    fun getBackgroundColor(): Color = when (this) {
        // Primary Emotions (Lighter backgrounds)
        ANGER -> Color(0xFFFFD2C2)           // Light red
        SAD -> Color(0xFFC9E4FF)             // Light blue
        HAPPY -> Color(0xFFFFF7C0)           // Light yellow
        CALM -> Color(0xFFDFF2E1)            // Light green
        ANXIETY -> Color(0xFFCFFFE5)         // Light blue
        LOVE -> Color(0xFFFDE8EC)            // Light pink

        // Secondary Emotions
        FEAR -> Color(0xFFE8DEFF)            // Light purple
        SURPRISE -> Color(0xFFFFF2CC)        // Light yellow-orange
        GUILT -> Color(0xFFE8DDD5)           // Light brown
        EMBARRASSMENT -> Color(0xFFFFE5CC)   // Light orange
        DISGUST -> Color(0xFFE8F8E8)         // Light green
        NEUTRAL -> Color(0xFFF5F5F5)         // Very light gray
        CONFUSION -> Color(0xFFE8E8E8)       // Light gray
        DETERMINATION -> Color(0xFFFFCCC7)   // Light red
    }

    fun getEmoji(): String = when (this) {
        // Primary Emotions
        ANGER -> "😡"
        SAD -> "😢"
        HAPPY -> "😊"
        CALM -> "😌"
        ANXIETY -> "😰"
        LOVE -> "🥰"

        // Secondary Emotions
        FEAR -> "😱"
        SURPRISE -> "😮"
        GUILT -> "😔"
        EMBARRASSMENT -> "😬"
        DISGUST -> "😒"
        NEUTRAL -> "😐"
        CONFUSION -> "🤔"
        DETERMINATION -> "😤"
    }

    fun getToneIcon(): String = when (this) {
        // Primary Emotions
        ANGER -> "🔥"
        SAD -> "🌧️"
        HAPPY -> "🌞"
        CALM -> "🍃"
        ANXIETY -> "🌫️"
        LOVE -> "💖"

        // Secondary Emotions
        FEAR -> "👁️"
        SURPRISE -> "⚡"
        GUILT -> "🪞"
        EMBARRASSMENT -> "🙈"
        DISGUST -> "🧪"
        NEUTRAL -> "🫧"
        CONFUSION -> "❓"
        DETERMINATION -> "💪"
    }

    fun getDescription(): String = when (this) {
        // Primary
        ANGER -> "Irritation, frustration, rage"
        SAD -> "Loneliness, loss, disappointment"
        HAPPY -> "Joy, excitement, gratitude"
        CALM -> "Peace, relaxation, mindfulness"
        ANXIETY -> "Nervousness, worry, unease"
        LOVE -> "Affection, empathy, warmth"

        // Secondary
        FEAR -> "Alarm, panic, insecurity"
        SURPRISE -> "Shock, curiosity, awe"
        GUILT -> "Regret, remorse"
        EMBARRASSMENT -> "Shyness, awkwardness"
        DISGUST -> "Rejection, distaste"
        NEUTRAL -> "Balanced, indifferent"
        CONFUSION -> "Uncertainty, doubt"
        DETERMINATION -> "Motivation, resolve"
    }
}

// Emotion Analysis Result with multiple emotions
data class EmotionAnalysis(
    val primaryEmotion: EmotionType,
    val emotionBreakdown: Map<EmotionType, Float>, // Emotion -> Percentage (0.0 to 1.0)
    val confidence: Float, // 0.0 to 1.0
    val inputText: String
)

// Reflection Card containing AI-generated content
data class EmotionReflection(
    val emotion: EmotionType,
    val confidence: Float,
    val emotionBreakdown: Map<EmotionType, Float> = emptyMap(),
    val quote: String,
    val advice: String,
    val activities: List<String>, // Changed from single activity to multiple
    val affirmation: String,
    val transitionSuggestion: EmotionTransitionSuggestion? = null, // NEW: Emotion transition help
    val backgroundImage: String? = null, // Optional background theme
    val timestamp: Long = System.currentTimeMillis()
)

// NEW: Emotion Transition Suggestion
data class EmotionTransitionSuggestion(
    val currentEmotion: EmotionType,
    val targetEmotion: EmotionType,
    val message: String,
    val quickActions: List<String> // 3 small actionable steps
)

// Mood Journal Entry
data class MoodJournalEntry(
    val id: String = System.currentTimeMillis().toString(),
    val reflection: EmotionReflection,
    val userInput: String,
    val userNotes: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

// Chat Message for empathetic conversation
data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
