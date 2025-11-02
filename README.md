# 🧠 MindMateAI - Your Personal Emotion Companion

<div align="center">

![MindMateAI Logo](app/src/main/res/drawable/user_logo.png)

**AI-Powered Emotional Wellness & Mental Health Support**

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Privacy](https://img.shields.io/badge/Privacy-100%25%20Local-brightgreen.svg)](https://github.com)

*Your emotions matter. We help you understand them.*

[Features](#features) • [Screenshots](#screenshots) • [Installation](#installation) • [Tech Stack](#tech-stack) • [Privacy](#privacy)

</div>

---

## 🌟 Overview

MindMateAI is a revolutionary mental wellness app that uses **on-device AI** to help you understand
and manage your emotions. Unlike cloud-based solutions, all processing happens locally on your
device, ensuring **100% privacy** - your emotional data never leaves your phone.

### Why MindMateAI?

- 🔒 **Complete Privacy** - All AI processing happens on your device
- 🧠 **Intelligent Analysis** - Powered by Llama 3.2 AI models
- 💬 **Empathetic Chat** - Talk to an AI that understands your feelings
- 📊 **Mood Tracking** - Visualize your emotional patterns over time
- 📝 **Personal Journal** - Keep track of your emotional journey
- 🎯 **Actionable Insights** - Get practical advice and activities
- 🎨 **Beautiful UI** - Modern Material Design 3 interface
- ⚡ **Fast & Offline** - Works without internet after initial setup

---

## ✨ Features

### 🎭 Emotion Detection & Analysis

- **14 Emotion Types**: Anger, Sadness, Happiness, Anxiety, Fear, Love, Surprise, Guilt,
  Embarrassment, Disgust, Confusion, Determination, Calm, Neutral
- **Smart Detection**: AI-powered + keyword-based fallback for accuracy
- **Confidence Scoring**: Know how confident the AI is in its analysis
- **Real-time Processing**: Get instant emotional insights

### 💭 Personalized Reflections

- **Inspirational Quotes**: Curated for each emotion
- **Practical Advice**: Evidence-based coping strategies
- **Activity Suggestions**: 3 tailored activities per emotion
- **Affirmations**: Positive reinforcement for emotional wellness
- **Emotion Transitions**: Guidance on shifting to healthier emotions

### 💬 Empathetic Chat Mode

- **Context-Aware**: AI understands your current emotional state
- **Supportive Responses**: Empathetic, brief, and helpful
- **Streaming Responses**: See AI responses in real-time
- **Private Conversations**: All processing happens on-device

### 📊 Mood Analytics & Insights

- **Emotion Distribution**: Visual breakdown of your emotions
- **7-Day Mood Trend**: Pie charts showing daily emotional patterns
- **Statistics Dashboard**: Total entries, most felt emotions, insights
- **Timeline View**: See your emotional journey over time

### 📔 Personal Journal

- **Auto-Save**: Save any reflection to your personal journal
- **Rich Cards**: Beautiful emotion-coded journal entries
- **Search & Filter**: Find past entries easily
- **Privacy First**: All data stored locally on your device

### 🆘 Safety & Support

- **Crisis Resources**: Quick access to mental health hotlines
- **Professional Recommendations**: Guidance on when to seek help
- **Disclaimer**: Clear communication about app limitations

---

## 📱 Screenshots

<div align="center">

| Home Screen                   | Emotion Analysis                      | Mood Insights                         | Journal                             |
|-------------------------------|---------------------------------------|---------------------------------------|-------------------------------------|
| ![Home](screenshots/home.png) | ![Analysis](screenshots/analysis.png) | ![Insights](screenshots/insights.png) | ![Journal](screenshots/journal.png) |

</div>

---

## 🚀 Installation

### Prerequisites

- Android device with **Android 7.0 (API 24) or higher**
- **4GB+ RAM** for optimal performance
- **2-3GB free storage** for AI models
- Android Studio (for development)

### Quick Start

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/MindMirrorAI.git
   cd MindMirrorAI
   ```

2. **Open in Android Studio**
    - Open Android Studio
    - Select "Open an Existing Project"
    - Navigate to the cloned directory
    - Wait for Gradle sync to complete

3. **Build and Run**
   ```bash
   # Using Gradle
   ./gradlew assembleDebug
   ./gradlew installDebug
   
   # Or simply click "Run" in Android Studio
   ```

4. **First Launch Setup**
    - Open the app
    - Go to Settings (gear icon)
    - Download a model:
        - **Llama 3.2 1B (Fast)** - 800MB, good for most devices
        - **Llama 3.2 3B (Emotion Expert)** - 2GB, better accuracy
    - Wait for download to complete
    - Click "Load" to activate the model
    - Start using the app!

---

## 🛠️ Tech Stack

### Core Technologies

- **Kotlin** - Modern Android development
- **Jetpack Compose** - Declarative UI framework
- **Material Design 3** - Beautiful, modern UI components
- **Coroutines & Flow** - Asynchronous programming

### AI & Machine Learning

- **Llama 3.2** - Meta's state-of-the-art language model
- **llama.cpp** - Efficient C++ inference engine
- **GGUF Format** - Quantized models for mobile devices
- **RunAnywhere SDK** - On-device AI processing

### Architecture

- **MVVM Pattern** - Clean separation of concerns
- **StateFlow** - Reactive state management
- **ViewModel** - Lifecycle-aware data handling
- **Compose Navigation** - Modern navigation

### Data & Storage

- **In-Memory Storage** - Fast, private data handling
- **Local Processing** - No cloud dependency
- **Encrypted Storage** - Secure data at rest (future)

---

## 🏗️ Project Structure

```
MindMirrorAI/
├── app/
│   ├── src/main/
│   │   ├── java/.../
│   │   │   ├── MainActivity.kt          # Main UI components
│   │   │   ├── MindMirrorViewModel.kt   # Business logic
│   │   │   ├── ChatViewModel.kt         # Chat functionality
│   │   │   ├── MyApplication.kt         # SDK initialization
│   │   │   └── data/
│   │   │       ├── EmotionTypes.kt      # Emotion definitions
│   │   │       ├── EmotionData.kt       # Data models
│   │   │       └── EmotionContentLibrary.kt  # Content database
│   │   ├── res/
│   │   │   ├── drawable/                # App icons & images
│   │   │   └── values/                  # Themes & strings
│   │   └── AndroidManifest.xml
│   ├── libs/                            # RunAnywhere SDK AARs
│   └── build.gradle.kts                 # App dependencies
├── gradle/                              # Gradle wrapper
├── docs/                                # Documentation
│   ├── TROUBLESHOOTING_LLAMA_MODEL.md
│   ├── TEST_MODEL_LOADING.md
│   └── MODEL_LOADING_FIX_SUMMARY.md
└── README.md
```

---

## 🔒 Privacy & Security

### Our Privacy Commitment

**MindMateAI is designed with privacy as the foundation:**

✅ **100% On-Device Processing** - All AI runs locally on your phone  
✅ **No Cloud Uploads** - Your emotions never leave your device  
✅ **No Account Required** - No registration, no email, no tracking  
✅ **No Analytics** - We don't collect usage data  
✅ **No Ads** - Your privacy is not for sale  
✅ **Open Source** - Transparent code you can verify  
✅ **Local Storage** - All data stored only on your device

### What We DON'T Do

❌ We don't send your emotional data to servers  
❌ We don't train models on your personal information  
❌ We don't share data with third parties  
❌ We don't track your usage patterns  
❌ We don't require internet after model download

### Security Features

- 🔐 All processing happens in app sandbox
- 🔐 Models downloaded over HTTPS
- 🔐 No network calls during emotion analysis
- 🔐 Data stored in private app directory

---

## 📋 System Requirements

### Minimum Requirements

- **OS**: Android 7.0 (API 24) or higher
- **RAM**: 4GB
- **Storage**: 2GB free space
- **Processor**: 64-bit ARM processor

### Recommended

- **OS**: Android 11 or higher
- **RAM**: 6GB or more
- **Storage**: 4GB free space
- **Processor**: ARM64 with NEON support

---

## 🤝 Contributing

We welcome contributions! Whether it's bug fixes, new features, or documentation improvements.

### How to Contribute

1. **Fork the repository**
2. **Create a feature branch**
   ```bash
   git checkout -b feature/amazing-feature
   ```
3. **Make your changes**
4. **Commit with clear messages**
   ```bash
   git commit -m "Add: Amazing new feature"
   ```
5. **Push to your fork**
   ```bash
   git push origin feature/amazing-feature
   ```
6. **Open a Pull Request**

### Development Guidelines

- Follow Kotlin coding conventions
- Use meaningful variable and function names
- Add comments for complex logic
- Test on multiple devices
- Update documentation

---

## 🐛 Troubleshooting

### Common Issues

**"Failed to load model"**

- Ensure model is fully downloaded (100%)
- Check you have enough free storage
- Try redownloading the model
- See [TROUBLESHOOTING_LLAMA_MODEL.md](TROUBLESHOOTING_LLAMA_MODEL.md)

**App crashes when analyzing**

- Close other apps to free RAM
- Try the smaller 1B model
- Restart your device

**Slow emotion analysis**

- Use the 1B model instead of 3B
- Close background apps
- Ensure your device meets minimum requirements

For detailed troubleshooting, see our [troubleshooting guide](TROUBLESHOOTING_LLAMA_MODEL.md).

---

## 📖 Documentation

- 📘 [Troubleshooting Guide](TROUBLESHOOTING_LLAMA_MODEL.md)
- 📗 [Testing Guide](TEST_MODEL_LOADING.md)
- 📙 [Model Loading Fix Summary](MODEL_LOADING_FIX_SUMMARY.md)
- 📕 [RunAnywhere SDK Guide](RUNANYWHERE_SDK_COMPLETE_GUIDE.md)

---

## ⚠️ Important Disclaimer

**MindMateAI is a wellness tool for emotional reflection and self-awareness.**

- ❗ This app is NOT a replacement for professional mental health care
- ❗ NOT a substitute for therapy or medical advice
- ❗ NOT designed to diagnose mental health conditions
- ❗ If you're in crisis, please contact emergency services or a crisis hotline

### When to Seek Professional Help

Please contact a mental health professional if you experience:

- Persistent feelings of sadness or hopelessness
- Thoughts of self-harm
- Difficulty functioning in daily life
- Substance abuse issues
- Severe anxiety or panic attacks

**Crisis Resources:**

- 🆘 National Suicide Prevention Lifeline: **988** or 1-800-273-8255
- 📱 Crisis Text Line: Text **HOME** to **741741**
- 🏥 SAMHSA Helpline: **1-800-662-4357**

---

## 🎯 Roadmap

### Coming Soon

- [ ] End-to-end encryption for journal entries
- [ ] Export journal to PDF
- [ ] Custom emotion tags
- [ ] Mood prediction and trends
- [ ] Widget support
- [ ] Dark/Light theme customization
- [ ] Multiple language support
- [ ] Accessibility improvements
- [ ] Wear OS companion app

### Future Considerations

- [ ] Integration with health apps
- [ ] Guided meditation audio
- [ ] Breathing exercises
- [ ] Sleep tracking correlation
- [ ] Therapist sharing (opt-in, encrypted)

---

## 📜 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

```
MIT License

Copyright (c) 2025 MindMateAI

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
```

---

## 🙏 Acknowledgments

- **Meta AI** - For the amazing Llama 3.2 models
- **llama.cpp** - For the efficient inference engine
- **RunAnywhere** - For the on-device AI SDK
- **Material Design** - For the beautiful design system
- **Android Community** - For continuous support and inspiration

---

## 🎉 Try It Now!

1. Clone this repository
2. Open in Android Studio
3. Run on your device
4. Download the model
5. Start reflecting on your emotions!

**Remember:** MindMateAI is a tool for self-reflection and emotional awareness. It's not a
replacement for professional mental health care. If you're struggling, please reach out to a
qualified therapist or counselor.

---

*Made with ❤️ for emotional wellness and privacy*
