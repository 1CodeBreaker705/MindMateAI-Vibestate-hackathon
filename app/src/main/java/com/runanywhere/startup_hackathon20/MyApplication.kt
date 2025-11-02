package com.runanywhere.startup_hackathon20

import android.app.Application
import android.util.Log
import com.runanywhere.sdk.public.RunAnywhere
import com.runanywhere.sdk.data.models.SDKEnvironment
import com.runanywhere.sdk.public.extensions.addModelFromURL
import com.runanywhere.sdk.llm.llamacpp.LlamaCppServiceProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        Log.i("MyApp", "Application onCreate() started")

        // Initialize SDK asynchronously
        GlobalScope.launch(Dispatchers.IO) {
            initializeSDK()
        }
    }

    private suspend fun initializeSDK() {
        try {
            Log.i("MyApp", "Starting SDK initialization...")

            // Step 1: Initialize SDK
            Log.i("MyApp", "Initializing RunAnywhere SDK...")
            RunAnywhere.initialize(
                context = this@MyApplication,
                apiKey = "dev",  // Any string works in dev mode
                environment = SDKEnvironment.DEVELOPMENT
            )
            Log.i("MyApp", "RunAnywhere SDK initialized")

            // Small delay to ensure SDK is fully ready
            delay(500)

            // Step 2: Register LLM Service Provider
            Log.i("MyApp", "Registering LlamaCpp service provider...")
            LlamaCppServiceProvider.register()
            Log.i("MyApp", "LlamaCpp service provider registered")

            // Step 3: Register Models
            Log.i("MyApp", "Registering models...")
            registerModels()
            Log.i("MyApp", "Models registered")

            // Step 4: Scan for previously downloaded models
            Log.i("MyApp", "Scanning for downloaded models...")
            RunAnywhere.scanForDownloadedModels()
            Log.i("MyApp", "Scan complete")

            Log.i("MyApp", "SDK initialized successfully")

        } catch (e: Exception) {
            Log.e("MyApp", "SDK initialization failed: ${e.message}", e)
            e.printStackTrace()

            // Try to recover with retry after delay
            delay(2000)
            Log.w("MyApp", "Attempting to retry SDK initialization...")
            try {
                initializeSDK()
            } catch (retryException: Exception) {
                Log.e("MyApp", "Retry failed: ${retryException.message}", retryException)
            }
        }
    }

    private suspend fun registerModels() {
        try {
            // Llama 3.2 3B Instruct - EXCELLENT for emotion recognition!
            // Q4_K_M quantization: ~2 GB - perfect balance for complex emotion detection
            // Optimized for mobile with great instruction following and reasoning
            // Fast enough for real-time emotion analysis (15-20 tokens/sec on mobile)
            Log.i("MyApp", "Adding Llama 3.2 3B model...")
            addModelFromURL(
                url = "https://huggingface.co/bartowski/Llama-3.2-3B-Instruct-GGUF/resolve/main/Llama-3.2-3B-Instruct-Q4_K_M.gguf",
                name = "Llama 3.2 3B (Emotion Expert)",
                type = "LLM"
            )
            Log.i("MyApp", "Llama 3.2 3B model added")

            // Keep the smaller model as backup for slower devices
            // Llama 3.2 1B Instruct - Fast and efficient
            // Q4_K_M quantization: ~800 MB - for devices with limited resources
            Log.i("MyApp", "Adding Llama 3.2 1B model...")
            addModelFromURL(
                url = "https://huggingface.co/bartowski/Llama-3.2-1B-Instruct-GGUF/resolve/main/Llama-3.2-1B-Instruct-Q4_K_M.gguf",
                name = "Llama 3.2 1B (Fast)",
                type = "LLM"
            )
            Log.i("MyApp", "Llama 3.2 1B model added")
        } catch (e: Exception) {
            Log.e("MyApp", "Error registering models: ${e.message}", e)
            throw e
        }
    }
}
