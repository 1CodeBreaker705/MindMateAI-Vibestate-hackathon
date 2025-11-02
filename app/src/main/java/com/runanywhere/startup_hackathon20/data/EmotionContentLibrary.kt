package com.runanywhere.startup_hackathon20.data

object EmotionContentLibrary {

    data class EmotionContent(
        val quotes: List<String>,
        val advices: List<String>,
        val activities: List<String>,
        val affirmations: List<String>,
        val transitionTarget: EmotionType? = null, // Suggested emotion to transition to
        val transitionMessage: String? = null
    )

    private val angerContent = EmotionContent(
        quotes = listOf(
            "Anger is one letter short of danger.",
            "For every minute you are angry, you lose sixty seconds of happiness. - Ralph Waldo Emerson",
            "The best fighter is never angry. - Lao Tzu",
            "When angry, count to ten before you speak. If very angry, count to one hundred. - Thomas Jefferson",
            "Anger doesn't solve anything. It builds nothing, but it can destroy everything."
        ),
        advices = listOf(
            "Try journaling what caused the anger today. Writing helps process emotions.",
            "Take 10 deep breaths. Breathe in for 4 counts, hold for 4, exhale for 6.",
            "Step away from the situation if possible. Give yourself space to cool down.",
            "Channel your energy into something physical - exercise can help release tension.",
            "Ask yourself: Will this matter in 5 years? Gain perspective on the situation."
        ),
        activities = listOf(
            "Paint something messy or take a quick walk to release energy.",
            "Try a high-intensity workout or run to channel the emotion physically.",
            "Write an angry letter (but don't send it) to express your feelings.",
            "Punch a pillow or squeeze a stress ball to release physical tension.",
            "Listen to loud music or scream into a pillow in a safe space.",
            "Do a puzzle or play a game to distract yourself.",
            "Call a friend and talk it out - sometimes sharing helps."
        ),
        affirmations = listOf(
            "I am in control of my reactions. I choose peace over anger.",
            "I acknowledge my anger and let it pass through me without harm.",
            "I am calm and centered. I respond, not react.",
            "This feeling is temporary. I am stronger than my anger.",
            "I release this anger and make space for peace and clarity."
        ),
        transitionTarget = EmotionType.CALM,
        transitionMessage = "Let's shift from anger to calmness. You are in control."
    )

    private val sadContent = EmotionContent(
        quotes = listOf(
            "Tears are words the heart can't express.",
            "The word 'happy' would lose its meaning if it were not balanced by sadness. - Carl Jung",
            "Sadness flies away on the wings of time. - Jean de La Fontaine",
            "Even the darkest night will end and the sun will rise. - Victor Hugo",
            "It's okay to not be okay. Your feelings are valid."
        ),
        advices = listOf(
            "Allow yourself to feel sad. Suppressing emotions makes them stronger.",
            "Reach out to a trusted friend or family member. Connection heals.",
            "Practice self-compassion. Treat yourself as you would a dear friend.",
            "Create a comfort corner with soft blankets, tea, and calming music.",
            "Remember: This too shall pass. Sadness is temporary, not permanent."
        ),
        activities = listOf(
            "Watch a comforting movie or read an uplifting book.",
            "Take a warm bath with calming scents like lavender or chamomile.",
            "Listen to sad music first, then gradually shift to uplifting songs.",
            "Cuddle a pet or soft blanket. Physical comfort helps emotional comfort.",
            "Write in your journal about what you're grateful for, even small things.",
            "Take a relaxing walk or do some gentle stretches.",
            "Practice progressive muscle relaxation to release tension."
        ),
        affirmations = listOf(
            "I honor my sadness and know it will pass with time.",
            "I am allowed to feel sad. My feelings matter and are valid.",
            "I am healing, even when I don't feel it. Growth takes time.",
            "I give myself permission to rest and recover emotionally.",
            "Joy will return. This sadness is not forever."
        ),
        transitionTarget = EmotionType.NEUTRAL,
        transitionMessage = "Let's move from sadness toward a more neutral state. You are strong."
    )

    private val happyContent = EmotionContent(
        quotes = listOf(
            "Joy is the simplest form of gratitude. - Karl Barth",
            "Find joy in the ordinary. - Max Lucado",
            "The most wasted of days is one without laughter. - E.E. Cummings",
            "Joy does not simply happen to us. We have to choose joy. - Henri Nouwen",
            "Happiness is not by chance, but by choice. - Jim Rohn"
        ),
        advices = listOf(
            "Capture this moment! Write down what made you feel joyful today.",
            "Share your joy with others. Happiness multiplies when shared.",
            "Take a mental snapshot of this feeling to recall during tough times.",
            "Express gratitude for the sources of your joy. Appreciation deepens happiness.",
            "Do something creative to celebrate this positive energy."
        ),
        activities = listOf(
            "Dance to your favorite upbeat music and celebrate this feeling!",
            "Call a friend and share your good news or happy moment.",
            "Create something - draw, write, or craft while riding this positive wave.",
            "Go outside and enjoy nature. Let the sunshine amplify your joy.",
            "Take photos or make a video capturing this happy moment.",
            "Plan a fun outing or surprise someone with a small gift.",
            "Write a gratitude journal entry about today's joys."
        ),
        affirmations = listOf(
            "I deserve this joy. I am worthy of happiness and good things.",
            "I embrace this happiness and let it fill every part of me.",
            "Joy is my natural state. I welcome more of it into my life.",
            "I am grateful for this moment of pure happiness.",
            "My joy is contagious and brightens the world around me."
        ),
        transitionTarget = null, // Happiness is a positive state, no need to transition
        transitionMessage = "Enjoy this happiness and let it spread to others!"
    )

    private val anxietyContent = EmotionContent(
        quotes = listOf(
            "Anxiety does not empty tomorrow of its sorrows, but only empties today of its strength. - Charles Spurgeon",
            "You are not your anxiety. You are the one who experiences it.",
            "Calm mind brings inner strength and self-confidence. - Dalai Lama",
            "Worry often gives a small thing a big shadow. - Swedish Proverb",
            "Nothing can bring you peace but yourself. - Ralph Waldo Emerson"
        ),
        advices = listOf(
            "Practice the 5-4-3-2-1 grounding technique: Name 5 things you see, 4 you can touch, 3 you hear, 2 you smell, 1 you taste.",
            "Try box breathing: Breathe in for 4, hold for 4, out for 4, hold for 4. Repeat.",
            "Write down your worries. Seeing them on paper makes them less overwhelming.",
            "Challenge anxious thoughts: Are they facts or fears? What's the evidence?",
            "Focus on what you can control right now. Let go of what you cannot."
        ),
        activities = listOf(
            "Try progressive muscle relaxation: Tense and release each muscle group.",
            "Go for a gentle walk in nature. Movement calms the nervous system.",
            "Practice a guided meditation or calming yoga sequence.",
            "Organize a small space or do a simple task to regain sense of control.",
            "Listen to binaural beats or calming nature sounds.",
            "Write in a journal to process your thoughts and feelings.",
            "Do some light stretching to release physical tension."
        ),
        affirmations = listOf(
            "I am safe in this moment. I am breathing. I am okay.",
            "I release the need to control everything. I trust the process.",
            "This anxious feeling will pass. I have survived 100% of my worst days.",
            "I am stronger than my anxiety. I choose calm over worry.",
            "I am grounded, centered, and at peace with myself."
        ),
        transitionTarget = EmotionType.CALM,
        transitionMessage = "Let's calm this anxiety and find peace. You are safe."
    )

    private val calmContent = EmotionContent(
        quotes = listOf(
            "Peace is the result of retraining your mind to process life as it is. - Wayne Dyer",
            "In the midst of movement and chaos, keep stillness inside of you. - Deepak Chopra",
            "Calmness is the cradle of power. - Josiah Gilbert Holland",
            "The more tranquil a person becomes, the greater is their success. - James Allen",
            "Peace comes from within. Do not seek it without. - Buddha"
        ),
        advices = listOf(
            "Savor this peaceful moment. Notice how calm feels in your body.",
            "Use this calm state to reflect or plan with a clear mind.",
            "Practice gratitude for this tranquility. Peaceful moments are gifts.",
            "Engage in activities that maintain this peaceful state.",
            "Remember this feeling - you can return to it when needed."
        ),
        activities = listOf(
            "Meditate or sit quietly, simply enjoying the present moment.",
            "Practice gentle yoga or stretching to honor this peaceful state.",
            "Read a book or listen to soft, instrumental music.",
            "Drink tea mindfully, focusing on each sip and sensation.",
            "Journal about your thoughts and feelings in this calm space.",
            "Take a few moments to simply breathe and focus on your heartbeat.",
            "Do some light drawing or coloring to express your calmness."
        ),
        affirmations = listOf(
            "I am at peace with myself and the world around me.",
            "Calmness is my superpower. I carry peace wherever I go.",
            "I am centered, balanced, and completely at ease.",
            "Inner peace is my natural state. I return to it easily.",
            "I am grateful for this moment of tranquility and stillness."
        ),
        transitionTarget = null, // Calmness is a positive state, no need to transition
        transitionMessage = "Enjoy this peace and let it guide you."
    )

    private val fearContent = EmotionContent(
        quotes = listOf(
            "Fear is temporary. Regret is forever.",
            "Courage is not the absence of fear, but triumph over it. - Nelson Mandela",
            "The only thing we have to fear is fear itself. - Franklin D. Roosevelt",
            "Fear is a reaction. Courage is a decision. - Winston Churchill",
            "Do one thing every day that scares you. - Eleanor Roosevelt"
        ),
        advices = listOf(
            "Name your fear. Identifying it specifically reduces its power.",
            "Ask: What's the worst that could happen? Then, what would I do?",
            "Break the fear into smaller, manageable parts.",
            "Remember times you've overcome fear before. You're stronger than you think.",
            "Reach out for support. You don't have to face fear alone."
        ),
        activities = listOf(
            "Write down your fear, then write down evidence against it.",
            "Practice facing a tiny version of your fear to build confidence.",
            "Do something that makes you feel strong and capable.",
            "Create a safety plan or comfort kit for anxious moments.",
            "Talk to someone you trust about what's scaring you.",
            "Take small steps toward your fear - gradual exposure helps.",
            "Visualize yourself successfully overcoming your fear."
        ),
        affirmations = listOf(
            "I am brave. I can face my fears one step at a time.",
            "Fear does not control me. I am in charge of my responses.",
            "I have survived every scary moment in my life so far.",
            "I am protected, guided, and supported even in uncertainty.",
            "Courage grows every time I face my fears, no matter how small."
        ),
        transitionTarget = EmotionType.CALM,
        transitionMessage = "Let's face this fear and find calmness. You are brave."
    )

    private val loveContent = EmotionContent(
        quotes = listOf(
            "Love is the bridge between you and everything. - Rumi",
            "Where there is love, there is life. - Mahatma Gandhi",
            "Love recognizes no barriers. - Maya Angelou",
            "The greatest thing you'll ever learn is just to love and be loved in return. - Eden Ahbez",
            "Love is composed of a single soul inhabiting two bodies. - Aristotle"
        ),
        advices = listOf(
            "Express your love to those who matter. A simple message can brighten someone's day.",
            "Practice self-love today. You deserve the same compassion you give others.",
            "Show appreciation through actions, not just words. Small gestures carry deep meaning.",
            "Be present with loved ones. Your attention is one of the greatest gifts.",
            "Remember that loving yourself first enables you to love others more fully."
        ),
        activities = listOf(
            "Write a heartfelt letter to someone you care about.",
            "Do something kind for yourself or others today.",
            "Create a gratitude list of people who have shown you love.",
            "Cook a meal for someone special or enjoy self-care rituals.",
            "Reach out to reconnect with someone you've been thinking about.",
            "Plan a surprise for a loved one to show your appreciation.",
            "Reflect on times when you felt deeply loved and cared for."
        ),
        affirmations = listOf(
            "I am worthy of love and I give love freely.",
            "Love flows through me and touches everyone I meet.",
            "I am surrounded by love and I am love itself.",
            "My heart is open to giving and receiving love.",
            "Love is my natural state, and I embrace it fully."
        ),
        transitionTarget = null, // Love is a positive state, no need to transition
        transitionMessage = "Spread love and kindness wherever you go!"
    )

    private val neutralContent = EmotionContent(
        quotes = listOf(
            "Sometimes the most productive thing you can do is relax. - Mark Black",
            "Peace is not absence of conflict, it is the ability to handle conflict by peaceful means. - Ronald Reagan",
            "Balance is not something you find, it's something you create.",
            "In the middle of difficulty lies opportunity. - Albert Einstein",
            "Contentment is natural wealth. - Socrates"
        ),
        advices = listOf(
            "Use this neutral space to check in with yourself. How are you really feeling?",
            "Set small intentions for the day. What do you want to cultivate?",
            "This is a good time for planning or organizing your thoughts.",
            "Practice mindfulness. Be present in this moment without judgment.",
            "Explore your emotions deeper. What's beneath the surface?"
        ),
        activities = listOf(
            "Try a new activity or hobby to spark some positive emotion.",
            "Go for a walk and observe your surroundings mindfully.",
            "Listen to different types of music and notice what resonates.",
            "Do a brain dump: write everything on your mind without filtering.",
            "Explore art or creativity without expectations or pressure.",
            "Practice deep breathing exercises to calm your mind.",
            "Take a moment to stretch or move your body gently."
        ),
        affirmations = listOf(
            "I am okay exactly as I am in this moment.",
            "I allow myself to simply be, without forcing any feeling.",
            "Neutral is valid. I don't always need to feel strong emotions.",
            "I am open to whatever emotions arise naturally.",
            "I trust my emotional journey and honor where I am today."
        ),
        transitionTarget = null, // Neutral is a balanced state, no need to transition
        transitionMessage = "Stay present and mindful in this moment."
    )

    private val surpriseContent = EmotionContent(
        quotes = listOf(
            "Life is full of surprises, but never when you need one. - Bill Watterson",
            "The only sure thing about luck is that it will change. - Bret Harte",
            "Expect the unexpected, and whenever possible, be the unexpected.",
            "Surprises are foolish things. The pleasure is not enhanced, and the inconvenience is often considerable. - Jane Austen",
            "Life's full of surprises, and mostly they're good. - R.A. Salvatore"
        ),
        advices = listOf(
            "Take a moment to process what just happened. Surprise needs time to settle.",
            "Share your surprise with someone! Reactions are more fun when shared.",
            "Document this moment - write it down or take a photo to remember.",
            "Allow yourself to fully feel the surprise before analyzing it.",
            "Consider what this unexpected event might teach you or open up for you."
        ),
        activities = listOf(
            "Tell someone about what surprised you - share the excitement!",
            "Journal about the surprise and your immediate reaction to it.",
            "If it's positive, celebrate! Do something spontaneous yourself.",
            "Create a 'Surprise Jar' - write down good surprises to revisit later.",
            "Take 5 deep breaths to process the unexpected news calmly.",
            "Dance or move your body to release the surprise energy.",
            "Call a friend and share the exciting news with enthusiasm!"
        ),
        affirmations = listOf(
            "I embrace the unexpected with an open heart and mind.",
            "Surprises add excitement and joy to my life.",
            "I am flexible and adapt well to the unexpected.",
            "I welcome new experiences and the element of surprise.",
            "Life's surprises make my journey unique and memorable."
        ),
        transitionTarget = EmotionType.HAPPY,
        transitionMessage = "Channel this surprise energy into joy and excitement!"
    )

    private val guiltContent = EmotionContent(
        quotes = listOf(
            "Guilt is anger directed at ourselves. - Peter McWilliams",
            "We all make mistakes, have struggles, and even regret things. But you are not your mistakes. - Steve Maraboli",
            "Guilt is not a response to anger; it is a response to one's own actions or lack of action. - Audre Lorde",
            "Let go of guilt, shame, and regret. You did your best with what you knew at the time.",
            "Forgive yourself for not knowing what you didn't know before you learned it."
        ),
        advices = listOf(
            "Acknowledge what you feel guilty about specifically. Name it clearly.",
            "Ask yourself: Can I make amends? If yes, take action. If no, practice self-forgiveness.",
            "Learn from the situation. What would you do differently now?",
            "Practice self-compassion. Would you be this harsh to a friend?",
            "Remember: Guilt means you have a conscience. Use it to grow, not to punish yourself."
        ),
        activities = listOf(
            "Write an apology letter (even if you don't send it) to release feelings.",
            "If possible, make amends genuinely with the person affected.",
            "Journal about what you learned and how you'll grow from this.",
            "Practice a self-forgiveness meditation or ritual.",
            "Do something kind for yourself or others to create positive action.",
            "Write down 3 things you've done well recently to balance perspective.",
            "Talk to a trusted friend or therapist about your feelings."
        ),
        affirmations = listOf(
            "I acknowledge my mistake and choose to learn and grow from it.",
            "I am human, and making mistakes is part of being human.",
            "I forgive myself and release this guilt. I am doing my best.",
            "I use this experience to become a better version of myself.",
            "I deserve compassion, forgiveness, and a fresh start."
        ),
        transitionTarget = EmotionType.CALM,
        transitionMessage = "Let's shift from guilt toward self-compassion and peace. You deserve forgiveness."
    )

    private val embarrassmentContent = EmotionContent(
        quotes = listOf(
            "We're all just walking each other home. - Ram Dass",
            "Never be ashamed of a scar. It simply means you were stronger than whatever tried to hurt you.",
            "Everyone makes mistakes. That's why they put erasers on pencils.",
            "The only real mistake is the one from which we learn nothing. - Henry Ford",
            "Courage is being scared to death but saddling up anyway. - John Wayne"
        ),
        advices = listOf(
            "Remember: This moment feels huge now, but it will pass and fade.",
            "Everyone has embarrassing moments. You're not alone in this feeling.",
            "If you can, laugh at yourself. Humor diffuses embarrassment's power.",
            "Most people are too focused on themselves to remember your embarrassing moment.",
            "Be kind to yourself. You'd comfort a friend feeling this way."
        ),
        activities = listOf(
            "Share your embarrassing moment with a trusted friend - they'll probably share theirs!",
            "Write the story down from a humorous perspective. Humor heals.",
            "List 3 times others were embarrassed - you probably barely remember them!",
            "Do something that makes you feel confident to rebuild your self-esteem.",
            "Practice self-compassion: Write yourself a kind, understanding note.",
            "Watch funny videos or a comedy show to shift your mood.",
            "Remember: In a month, this will be a funny story you tell!"
        ),
        affirmations = listOf(
            "This feeling is temporary. I am more than this one moment.",
            "I am human and humans have awkward moments. It's okay.",
            "I forgive myself for being imperfect. I am learning and growing.",
            "My worth is not defined by one embarrassing moment.",
            "I choose to laugh at myself and move forward with grace."
        ),
        transitionTarget = EmotionType.CALM,
        transitionMessage = "Let's ease the embarrassment and return to your natural confidence."
    )

    private val disgustContent = EmotionContent(
        quotes = listOf(
            "Sometimes our light goes out but is blown into flame by another human being. - Albert Schweitzer",
            "What we resist persists. - Carl Jung",
            "Acceptance doesn't mean resignation; it means understanding that something is what it is.",
            "You cannot control what you're exposed to, but you can control your response."
        ),
        advices = listOf(
            "Acknowledge your feeling of disgust without judgment. It's valid.",
            "Remove yourself from the source if possible. Create distance.",
            "Cleanse your senses - take a shower, smell something pleasant, change environment.",
            "Reflect: Is this disgust protecting you from something harmful?",
            "Channel this strong reaction into setting healthy boundaries."
        ),
        activities = listOf(
            "Take a refreshing shower or wash your hands mindfully.",
            "Light a candle or use essential oils you love (lavender, peppermint).",
            "Step outside for fresh air and change your environment.",
            "Clean or organize a small space to regain sense of control.",
            "Drink cold water or tea to cleanse your palate and reset.",
            "Do some physical movement to shake off the feeling.",
            "Practice deep breathing with visualization of cleansing light."
        ),
        affirmations = listOf(
            "I protect myself by honoring my feelings and setting boundaries.",
            "I have the right to remove myself from situations that don't serve me.",
            "I trust my instincts and reactions. They guide me to safety.",
            "I cleanse my mind and body of negative experiences.",
            "I choose to focus on what uplifts and nourishes me."
        ),
        transitionTarget = EmotionType.CALM,
        transitionMessage = "Let's cleanse this feeling and return to your center."
    )

    private val confusionContent = EmotionContent(
        quotes = listOf(
            "Confusion is a word we have invented for an order not yet understood. - Henry Miller",
            "The beginning of knowledge is the discovery of something we do not understand. - Frank Herbert",
            "In the beginner's mind there are many possibilities. - Shunryu Suzuki",
            "Not all those who wander are lost. - J.R.R. Tolkien",
            "Clarity comes from action, not thought. - Marie Forleo"
        ),
        advices = listOf(
            "Break down what you're confused about into smaller, specific questions.",
            "Write out what you know vs. what you don't know. Seeing it helps.",
            "Ask for help or clarification. Confusion often clears through conversation.",
            "Take a break and return with fresh eyes. Sometimes distance brings clarity.",
            "Accept that confusion is a natural part of learning and growth."
        ),
        activities = listOf(
            "Mind map the situation - draw it out visually to see connections.",
            "Talk through your confusion with someone who will listen without judgment.",
            "Research or learn more about what's confusing you.",
            "Take a short walk to clear your head before revisiting the issue.",
            "Write down all your questions, then tackle them one at a time.",
            "Sleep on it - sometimes answers come after rest.",
            "Break the complex into simple: What's ONE thing you can understand?"
        ),
        affirmations = listOf(
            "Confusion is temporary. Clarity is on its way to me.",
            "I am capable of figuring this out, one step at a time.",
            "It's okay not to have all the answers right now.",
            "I trust that understanding will come when I need it.",
            "I embrace the learning process, including moments of confusion."
        ),
        transitionTarget = EmotionType.CALM,
        transitionMessage = "Let's move from confusion to clarity, one step at a time."
    )

    private val determinationContent = EmotionContent(
        quotes = listOf(
            "Success is not final, failure is not fatal: It is the courage to continue that counts. - Winston Churchill",
            "The only way to achieve the impossible is to believe it is possible. - Charles Kingsleigh",
            "I am not a product of my circumstances. I am a product of my decisions. - Stephen Covey",
            "It always seems impossible until it's done. - Nelson Mandela",
            "Your limitation—it's only your imagination."
        ),
        advices = listOf(
            "Channel this determination into clear, actionable goals. Write them down.",
            "Break your big goal into small, manageable steps. Progress builds momentum.",
            "Celebrate small wins along the way. Determination needs fuel.",
            "Stay flexible. Determination is about the goal, not the rigid path.",
            "Remember your 'why' - the deeper reason behind your determination."
        ),
        activities = listOf(
            "Create an action plan: What's your goal and what are the steps?",
            "Write down your 'why' - the reason you're so determined about this.",
            "Set one small achievable goal for today and accomplish it.",
            "Create a vision board or write your goal somewhere visible.",
            "Tell someone about your goal to create accountability.",
            "Do a power pose or listen to motivational music to boost energy.",
            "List past successes to remind yourself you can do hard things.",
            "Exercise or move your body to channel determination into action."
        ),
        affirmations = listOf(
            "I am capable, strong, and unstoppable when I commit to my goals.",
            "I have the determination and resilience to achieve what I desire.",
            "Every small step forward is progress. I am moving toward my goal.",
            "I trust in my ability to overcome obstacles and challenges.",
            "My determination is powerful. I will succeed because I won't quit."
        ),
        transitionTarget = null, // Determination is positive - no need to transition
        transitionMessage = "Harness this powerful determination! You've got this!"
    )

    private val contentMap = mapOf(
        EmotionType.ANGER to angerContent,
        EmotionType.SAD to sadContent,
        EmotionType.HAPPY to happyContent,
        EmotionType.ANXIETY to anxietyContent,
        EmotionType.CALM to calmContent,
        EmotionType.FEAR to fearContent,
        EmotionType.LOVE to loveContent,
        EmotionType.SURPRISE to surpriseContent,
        EmotionType.GUILT to guiltContent,
        EmotionType.EMBARRASSMENT to embarrassmentContent,
        EmotionType.DISGUST to disgustContent,
        EmotionType.CONFUSION to confusionContent,
        EmotionType.DETERMINATION to determinationContent,
        EmotionType.NEUTRAL to neutralContent
    )

    fun getRandomContent(emotion: EmotionType): EmotionContent {
        return contentMap[emotion] ?: neutralContent
    }

    fun getRandomQuote(emotion: EmotionType): String {
        return getRandomContent(emotion).quotes.random()
    }

    fun getRandomAdvice(emotion: EmotionType): String {
        return getRandomContent(emotion).advices.random()
    }

    fun getRandomActivities(emotion: EmotionType, count: Int = 3): List<String> {
        val activities = getRandomContent(emotion).activities
        return activities.shuffled().take(count.coerceAtMost(activities.size))
    }

    fun getRandomActivity(emotion: EmotionType): String {
        return getRandomContent(emotion).activities.random()
    }

    fun getRandomAffirmation(emotion: EmotionType): String {
        return getRandomContent(emotion).affirmations.random()
    }

    fun getTransitionSuggestion(emotion: EmotionType): EmotionTransitionSuggestion? {
        val content = getRandomContent(emotion)
        val target = content.transitionTarget ?: return null
        val message = content.transitionMessage ?: return null

        val quickActions = when (emotion) {
            EmotionType.ANGER -> listOf(
                "Take 3 deep breaths (4 seconds in, 6 seconds out)",
                "Step outside for fresh air or open a window",
                "Write down what's frustrating you in one sentence"
            )

            EmotionType.ANXIETY -> listOf(
                "Name 5 things you can see right now",
                "Place your hand on your heart and breathe slowly",
                "Do 10 jumping jacks to release nervous energy"
            )

            EmotionType.SAD -> listOf(
                "Listen to your favorite uplifting song",
                "Write down one thing you're grateful for today",
                "Text a friend who makes you smile"
            )

            EmotionType.FEAR -> listOf(
                "Ground yourself: Feel your feet on the floor",
                "Name your fear out loud to reduce its power",
                "Think of one time you overcame something scary"
            )

            EmotionType.GUILT -> listOf(
                "Write: 'I forgive myself for...' and complete it",
                "List 3 things you did well today",
                "Ask: 'What would I tell a friend in this situation?'"
            )

            EmotionType.EMBARRASSMENT -> listOf(
                "Remember: This will be funny in a month!",
                "Name 3 times someone else was embarrassed (you barely remember!)",
                "Do something that makes you feel confident right now"
            )

            EmotionType.DISGUST -> listOf(
                "Remove yourself from the situation if possible",
                "Smell something pleasant (coffee, essential oil, fresh air)",
                "Wash your hands mindfully with your favorite soap"
            )

            EmotionType.CONFUSION -> listOf(
                "Write down: What specifically confuses me?",
                "Break it into smaller questions you CAN answer",
                "Ask someone to explain it in simpler terms"
            )

            else -> listOf(
                "Take a few deep breaths",
                "Go for a short walk",
                "Drink a glass of water mindfully"
            )
        }

        return EmotionTransitionSuggestion(
            currentEmotion = emotion,
            targetEmotion = target,
            message = message,
            quickActions = quickActions
        )
    }
}

