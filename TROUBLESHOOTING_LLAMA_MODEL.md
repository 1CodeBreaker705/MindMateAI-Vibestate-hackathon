# Troubleshooting: "Failed to Load Model" Error

## Overview

If you're seeing "Failed to load model" when trying to load a Llama model in MindMateAI, this guide
will help you diagnose and fix the issue.

## Common Causes & Solutions

### 1. Model Not Downloaded Yet ✅

**Symptom:** You see "Failed to load model" immediately when clicking "Load"

**Solution:**

1. Go to the Model Setup screen (Settings icon)
2. Click "Download" for the model you want to use
3. Wait for the download to complete (progress bar reaches 100%)
4. Then click "Load"

**Note:** Models are 800MB - 2GB in size, so download may take several minutes depending on your
internet speed.

---

### 2. SDK Still Initializing ⏳

**Symptom:** Error appears within first 5-10 seconds of opening the app

**Solution:**

- Wait 10-15 seconds after app starts before downloading/loading models
- The SDK initializes asynchronously in the background
- Check Logcat for: "✅ SDK initialized successfully - Ready to use!"

**To verify in Android Studio:**

1. Open Logcat (View → Tool Windows → Logcat)
2. Filter by tag: `MyApp`
3. Look for these messages:
   ```
   MyApp: Application onCreate() started
   MyApp: Starting SDK initialization...
   MyApp: RunAnywhere SDK initialized
   MyApp: LlamaCpp service provider registered
   MyApp: Models registered
   MyApp: Scan complete
   MyApp: ✅ SDK initialized successfully - Ready to use!
   ```

---

### 3. Corrupted or Incomplete Download 🔄

**Symptom:** Model shows as "Downloaded" but fails to load

**Solution:**

1. Go to Settings → Apps → MindMateAI → Storage
2. Clear Cache and Clear Data
3. Restart the app
4. Re-download the model from scratch
5. Try loading again

**Alternative:** Try the smaller model if the larger one fails

- "Llama 3.2 1B (Fast)" - 800MB
- "Llama 3.2 3B (Emotion Expert)" - 2GB

---

### 4. Insufficient Storage Space 💾

**Symptom:** Download completes but load fails, or download fails at high percentage

**Check Storage:**

- You need at least 3-4GB free space for the 2GB model
- You need at least 1.5-2GB free space for the 800MB model
- Go to Settings → Storage to check available space

**Solution:**

- Free up space on your device
- Try the smaller 1B model instead of the 3B model

---

### 5. Insufficient Memory (RAM) 🧠

**Symptom:** App crashes when loading model, or "Failed to load" error

**Device Requirements:**

- Minimum: 4GB RAM for 1B model
- Recommended: 6GB+ RAM for 3B model

**Solution:**

- Close other apps to free up RAM
- Restart your device
- Use the smaller 1B model on devices with limited RAM

---

### 6. Model Files Location Issue 📁

**Symptom:** Model downloaded but SDK can't find it

**Check Logcat for:**

```
MindMirrorViewModel: Model found but not in expected location
```

**Solution:**

1. Click "Refresh Models" button in Model Setup screen
2. Restart the app
3. If still failing, clear app data and re-download

---

## Debugging Steps

### Step 1: Check Logcat Logs

Open Android Studio Logcat and filter by these tags:

- `MyApp` - SDK initialization
- `MindMirrorViewModel` - Model loading
- `RunAnywhere` - SDK operations

### Step 2: Verify Model State

When you see the error, check Logcat for:

```
MindMirrorViewModel: Attempting to load model: [model-id] (downloaded: true/false)
MindMirrorViewModel: Load model result: false
MindMirrorViewModel: Failed to load model: [model-id]
```

### Step 3: Check Error Message

The improved error messages will tell you:

- "Model not found" → Click Refresh Models
- "Please download the model first" → Download before loading
- "Try redownloading" → Clear data and re-download

---

## How to View Logs (Android Studio)

1. Connect your device via USB with USB Debugging enabled
2. Open Android Studio
3. Click "Logcat" tab at bottom
4. Select your device and app (com.runanywhere.startup_hackathon20)
5. Filter logs:
    - Type in search box: `tag:MyApp OR tag:MindMirrorViewModel`
6. Look for ERROR (red) and WARN (orange) messages

---

## Testing Checklist

Use this checklist to verify everything is working:

- [ ] App starts without crashes
- [ ] See "✅ SDK initialized successfully" in Logcat within 10 seconds
- [ ] Model Setup screen shows 2 models
- [ ] Click "Download" for Llama 3.2 1B model
- [ ] Download progress shows 0% → 100%
- [ ] After download, model shows "Downloaded" badge or has "Load" button
- [ ] Click "Load" button
- [ ] See "Loading model..." message
- [ ] Model loads successfully (returns to home screen or shows "Model loaded!")
- [ ] No "Failed to load model" error

---

## Improved Features (After This Fix)

✅ **Better Error Messages:**

- Now tells you exactly what's wrong
- Suggests specific solutions

✅ **Detailed Logging:**

- Every step is logged for debugging
- Easy to see where the problem occurs

✅ **Validation Checks:**

- Verifies model exists before loading
- Checks if model is downloaded
- Validates SDK state

✅ **Auto-Recovery:**

- SDK initialization retries on failure
- Better error handling throughout

---

## Still Having Issues?

If none of the above solutions work, please:

1. **Copy your Logcat logs:**
    - Filter by: `tag:MyApp OR tag:MindMirrorViewModel OR tag:RunAnywhere`
    - Select all log text (Ctrl+A)
    - Copy (Ctrl+C)

2. **Note your device details:**
    - Device model
    - Android version
    - Available storage
    - Available RAM

3. **Describe what happened:**
    - When did the error occur?
    - Which model were you trying to load?
    - Did download complete successfully?
    - Did you see any other error messages?

4. **Check for these specific errors in logs:**
    - `OutOfMemoryError` → Need more RAM
    - `IOException` → Storage/permission issue
    - `FileNotFoundException` → Model file missing
    - `SecurityException` → Permission issue

---

## Quick Reference: Model Requirements

| Model | Size | RAM Needed | Storage Needed | Speed |
|-------|------|------------|----------------|-------|
| Llama 3.2 1B (Fast) | 800MB | 4GB+ | 2GB free | Fast ⚡ |
| Llama 3.2 3B (Emotion Expert) | 2GB | 6GB+ | 4GB free | Best 🎯 |

**Recommendation:**

- Start with 1B model to test if everything works
- Upgrade to 3B model if you have sufficient resources and want better quality

---

## Prevention Tips

- **Always wait for SDK initialization** (10-15 seconds after app start)
- **Ensure stable internet** during download
- **Don't force close app** during download
- **Keep sufficient free space** (2x model size recommended)
- **Close other apps** before loading model
- **Use Wi-Fi for downloads** (not mobile data due to size)

---

## Success Indicators

You'll know everything is working when you see:

1. **In Logcat:**
   ```
   MyApp: ✅ SDK initialized successfully - Ready to use!
   MindMirrorViewModel: Models loaded successfully
   MindMirrorViewModel: Model loaded successfully: [model-id]
   ```

2. **In App:**
    - Model Setup shows your models
    - "LOADED" badge appears on model card
    - Home screen shows "Ready - How are you feeling today?"
    - You can type and analyze emotions

---

## Additional Resources

- RunAnywhere SDK Documentation: Check RUNANYWHERE_SDK_COMPLETE_GUIDE.md
- App Setup: Check README.md
- Quick Start: Check QUICK_START.md

---

**Last Updated:** 2025-01-02
**App Version:** 1.0
**SDK Version:** 0.1.3-alpha
