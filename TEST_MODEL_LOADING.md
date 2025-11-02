# Testing Guide: Model Loading Fix

## Overview

This guide will help you test that the "Failed to load model" issue is resolved.

## Prerequisites

- ✅ Code changes compiled successfully (BUILD SUCCESSFUL)
- Device/emulator with at least 4GB RAM
- At least 2GB free storage
- USB Debugging enabled (for Logcat monitoring)
- Android Studio installed

---

## Testing Steps

### Step 1: Setup Logcat Monitoring

1. **Open Android Studio**
2. **Connect your device** or start emulator
3. **Open Logcat** (View → Tool Windows → Logcat)
4. **Filter logs** by entering in search box:
   ```
   tag:MyApp | tag:MindMirrorViewModel
   ```
5. **Keep Logcat visible** while testing

---

### Step 2: Install and Launch App

1. **Install APK:**
   ```powershell
   cd E:\MindMirrorAI
   .\gradlew.bat installDebug
   ```

2. **Launch the app** on your device

3. **Wait 15 seconds** for SDK initialization

4. **Check Logcat** - You should see:
   ```
   MyApp: Application onCreate() started
   MyApp: Starting SDK initialization...
   MyApp: Initializing RunAnywhere SDK...
   MyApp: RunAnywhere SDK initialized
   MyApp: Registering LlamaCpp service provider...
   MyApp: LlamaCpp service provider registered
   MyApp: Registering models...
   MyApp: Adding Llama 3.2 3B model...
   MyApp: Llama 3.2 3B model added
   MyApp: Adding Llama 3.2 1B model...
   MyApp: Llama 3.2 1B model added
   MyApp: Models registered
   MyApp: Scanning for downloaded models...
   MyApp: Scan complete
   MyApp: ✅ SDK initialized successfully - Ready to use!
   ```

   ✅ **Expected Result:** See "✅ SDK initialized successfully" in logs

---

### Step 3: Test Model Download

1. **Tap Settings icon** (top-right) to go to Model Setup

2. **Check Logcat** - You should see:
   ```
   MindMirrorViewModel: Loading available models...
   MindMirrorViewModel: Found 2 models
   MindMirrorViewModel: Model 0: Llama 3.2 3B (Emotion Expert) (ID: xxx, Downloaded: false)
   MindMirrorViewModel: Model 1: Llama 3.2 1B (Fast) (ID: yyy, Downloaded: false)
   MindMirrorViewModel: Models loaded successfully
   ```

3. **Tap "Download"** on "Llama 3.2 1B (Fast)" model
    - This is the smaller model (~800MB)
    - Faster to test with

4. **Watch download progress:**
    - Progress bar should appear
    - Percentage should increase: 0% → 100%
    - May take 2-10 minutes depending on internet speed

5. **Check Logcat during download** - You should see:
   ```
   MindMirrorViewModel: Downloading model...
   MindMirrorViewModel: Downloading: 1%
   MindMirrorViewModel: Downloading: 2%
   ...
   MindMirrorViewModel: Downloading: 100%
   MindMirrorViewModel: Download complete! Please load the model.
   ```

   ✅ **Expected Result:** Download reaches 100% successfully

---

### Step 4: Test Model Loading (Success Case)

1. **After download completes**, tap "Load" button

2. **Check Logcat** - You should see:
   ```
   MindMirrorViewModel: Attempting to load model: [model-id] (downloaded: true)
   MindMirrorViewModel: Load model result: true
   MindMirrorViewModel: Model loaded successfully: [model-id]
   ```

3. **Check app UI:**
    - Should return to home screen automatically
    - Status message should clear (no error shown)
    - "LOADED" badge should appear on the model card

   ✅ **Expected Result:** Model loads successfully without "Failed to load model" error

---

### Step 5: Test Error Case - Load Without Download

1. **Clear app data** to reset:
   ```
   Settings → Apps → MindMateAI → Storage → Clear Data
   ```

2. **Restart app and wait 15 seconds**

3. **Go to Model Setup**

4. **Tap "Load"** WITHOUT downloading first

5. **Check error message in app:**
    - Should show: "Please download the model first before loading"

6. **Check Logcat:**
   ```
   MindMirrorViewModel: Attempted to load model [model-id] that is not downloaded
   ```

   ✅ **Expected Result:** Clear, helpful error message (not generic "Failed to load model")

---

### Step 6: Test Using the Model

1. **After successful load**, go to home screen

2. **Type a message:**
   ```
   I'm feeling really anxious about my exam tomorrow
   ```

3. **Tap "✨ Analyze My Emotion"**

4. **Wait for analysis** (may take 10-30 seconds)

5. **Check results:**
    - Should detect "Anxiety" emotion
    - Should show reflection screen with advice, quotes, activities

   ✅ **Expected Result:** Emotion analysis works correctly

---

## Common Issues & Solutions

### Issue 1: "Model not found" Error

**Logs show:**

```
MindMirrorViewModel: Model [model-id] not found in available models
```

**Solution:**

- Tap "Refresh Models" button
- Wait 5 seconds
- Try loading again

---

### Issue 2: SDK Not Initializing

**Logs show:**

```
MyApp: ❌ SDK initialization failed: [error]
```

**Solutions:**

1. Check internet connection (needed for first-time setup)
2. Restart app
3. Clear app data and reinstall
4. Check if device has sufficient storage

---

### Issue 3: Download Fails

**Symptoms:**

- Progress stops before 100%
- Error message appears

**Solutions:**

1. Check internet connection (use Wi-Fi, not mobile data)
2. Ensure sufficient storage (need 2GB+ free)
3. Clear app data and retry
4. Try smaller model first (1B instead of 3B)

---

### Issue 4: App Crashes When Loading

**Symptoms:**

- App closes immediately when tapping "Load"
- OutOfMemoryError in Logcat

**Solutions:**

1. Close other apps to free RAM
2. Restart device
3. Use smaller 1B model instead of 3B
4. Check device RAM (need 4GB+ minimum)

---

## Success Checklist

Mark each item as you complete it:

- [ ] App installs successfully
- [ ] SDK initializes (see ✅ in Logcat)
- [ ] Model Setup shows 2 models
- [ ] Download button works
- [ ] Download completes to 100%
- [ ] Load button appears after download
- [ ] Model loads successfully
- [ ] No "Failed to load model" error
- [ ] "LOADED" badge appears
- [ ] Emotion analysis works
- [ ] App doesn't crash

---

## Performance Benchmarks

Expected timings on mid-range device:

| Operation | Time |
|-----------|------|
| SDK Initialization | 5-15 seconds |
| Model Download (1B) | 2-10 minutes (depends on internet) |
| Model Download (3B) | 5-20 minutes (depends on internet) |
| Model Loading | 3-10 seconds |
| Emotion Analysis | 5-15 seconds |
| Generate Reflection | 2-5 seconds |

---

## Logcat Filters Reference

### All relevant logs:

```
tag:MyApp | tag:MindMirrorViewModel | tag:ChatViewModel | tag:RunAnywhere
```

### SDK initialization only:

```
tag:MyApp
```

### Model operations only:

```
tag:MindMirrorViewModel
```

### Errors only:

```
tag:MyApp level:ERROR | tag:MindMirrorViewModel level:ERROR
```

---

## Next Steps After Testing

### If Everything Works ✅

1. Test with the larger 3B model
2. Test emotion analysis with different inputs
3. Test chat mode functionality
4. Test journal saving

### If Issues Found ❌

1. Copy Logcat logs (entire session)
2. Note exact steps to reproduce
3. Check device specs (RAM, storage, Android version)
4. Refer to TROUBLESHOOTING_LLAMA_MODEL.md
5. Report issue with logs and details

---

## Additional Test Cases

### Test Case: Multiple Models

1. Download both models
2. Load first model
3. Load second model (should unload first)
4. Verify second model is now loaded

### Test Case: App Restart

1. Load a model successfully
2. Close app completely
3. Reopen app
4. Check if model is still loaded (might need reload)

### Test Case: Background Download

1. Start download
2. Press home button (app goes to background)
3. Wait for download to complete
4. Return to app
5. Verify download completed

---

## Debugging Tips

1. **Save logs after each test:**
    - Right-click in Logcat → "Save to File"
    - Name it: `test_[test-name]_[timestamp].log`

2. **Clear logs between tests:**
    - Click 🗑️ icon in Logcat toolbar
    - Easier to see new logs

3. **Watch for specific patterns:**
    - `✅` = Success
    - `❌` = Failure
    - `⚠️` = Warning

4. **Monitor memory:**
    - Android Studio → Profiler → Memory
    - Should stay under 2GB for 1B model
    - Should stay under 3GB for 3B model

---

## Report Template

If you find issues, use this template:

```
**Issue:** [Brief description]

**Steps to Reproduce:**
1. [Step 1]
2. [Step 2]
3. [Step 3]

**Expected Result:**
[What should happen]

**Actual Result:**
[What actually happened]

**Device Info:**
- Model: [e.g., Samsung Galaxy S21]
- Android Version: [e.g., Android 13]
- RAM: [e.g., 8GB]
- Storage Available: [e.g., 15GB]

**Logcat Logs:**
[Paste relevant logs here]

**Screenshots:**
[If applicable]
```

---

**Created:** 2025-01-02
**Last Updated:** 2025-01-02
**Status:** Ready for testing
