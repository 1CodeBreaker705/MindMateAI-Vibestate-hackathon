# 🧠 Replace App Logo with Your Brain Image - Step by Step

## ⚠️ Important: The logo is NOT changed yet because you need to provide the PNG file!

The script I created (`save_user_logo.py`) is ready, but it needs YOUR brain logo image file to
work.

---

## 🚀 Method 1: Automatic (Recommended - 30 seconds)

### Step 1: Save Your Brain Logo

1. **Right-click on the brain logo image** you provided earlier in this chat
2. Save it as: `E:\MindMirrorAI\user_logo.png`
3. Make sure the filename is exactly `user_logo.png` (lowercase, no spaces)

### Step 2: Run the Script

```bash
cd E:\MindMirrorAI

# Install Pillow if needed
pip install Pillow

# Run the logo script (it will find user_logo.png automatically)
python save_user_logo.py
```

### Step 3: Rebuild

```bash
.\gradlew.bat clean
.\gradlew.bat installDebug
```

**Done!** Your brain logo will now appear everywhere in the app! ✅

---

## 🔧 Method 2: Manual (If script doesn't work)

### Step 1: Prepare Your Logo Sizes

Use an image editor (Photoshop, GIMP, or online tool like ResizeImage.net) to create these sizes
from your brain logo:

| Density | Size | Save As |
|---------|------|---------|
| mdpi | 48x48 px | `ic_launcher_mdpi.png` |
| hdpi | 72x72 px | `ic_launcher_hdpi.png` |
| xhdpi | 96x96 px | `ic_launcher_xhdpi.png` |
| xxhdpi | 144x144 px | `ic_launcher_xxhdpi.png` |
| xxxhdpi | 192x192 px | `ic_launcher_xxxhdpi.png` |

### Step 2: Delete Old Logo Files

Navigate to these folders and **DELETE** all `.webp` and `.xml` files:

- `E:\MindMirrorAI\app\src\main\res\mipmap-mdpi\`
- `E:\MindMirrorAI\app\src\main\res\mipmap-hdpi\`
- `E:\MindMirrorAI\app\src\main\res\mipmap-xhdpi\`
- `E:\MindMirrorAI\app\src\main\res\mipmap-xxhdpi\`
- `E:\MindMirrorAI\app\src\main\res\mipmap-xxxhdpi\`

Also delete:

- `E:\MindMirrorAI\app\src\main\res\drawable\logo_mindmateai.xml`
- `E:\MindMirrorAI\app\src\main\res\drawable\ic_launcher_foreground.xml`

### Step 3: Add Your Logo Files

Copy your resized brain logos to:

**For launcher icons:**

- `ic_launcher_mdpi.png` → `app\src\main\res\mipmap-mdpi\ic_launcher.png`
- `ic_launcher_hdpi.png` → `app\src\main\res\mipmap-hdpi\ic_launcher.png`
- `ic_launcher_xhdpi.png` → `app\src\main\res\mipmap-xhdpi\ic_launcher.png`
- `ic_launcher_xxhdpi.png` → `app\src\main\res\mipmap-xxhdpi\ic_launcher.png`
- `ic_launcher_xxxhdpi.png` → `app\src\main\res\mipmap-xxxhdpi\ic_launcher.png`

**Copy the same files for round variants:**

- Copy each `ic_launcher.png` and rename to `ic_launcher_round.png` in the same folder

**For in-app logo:**

- Save a 96x96 version as: `app\src\main\res\drawable\logo_mindmateai.png`

### Step 4: Rebuild

```bash
cd E:\MindMirrorAI
.\gradlew.bat clean
.\gradlew.bat installDebug
```

---

## 🎯 Quick Command Line Method (Windows)

If you have your brain logo saved as `user_logo.png` in the project root, you can also use
PowerShell:

```powershell
# This converts user_logo.png to all required sizes
# (Requires Python + Pillow)
python save_user_logo.py

# Then rebuild
.\gradlew.bat clean
.\gradlew.bat installDebug
```

---

## ✅ How to Verify It Worked

After rebuilding and installing:

1. **Check home screen** - The app icon should show your brain logo
2. **Check app drawer** - Same brain logo should appear
3. **Open the app** - Look at the top-left corner, your brain logo should be there
4. **Check home screen in app** - The breathing circle should show your logo

If you see your brain logo in all these places, it worked! 🎉

---

## 🆘 Troubleshooting

### "python: command not found"

- Python is not installed or not in PATH
- Try: Install Python from python.org
- Or use Manual Method 2 above

### "Cannot find user_logo.png"

- Make sure you saved the brain image as `user_logo.png`
- Make sure it's in `E:\MindMirrorAI\` (project root)
- Check the filename is exact (lowercase, no spaces)

### Logo still not changing

1. Delete all files in `mipmap-*` folders
2. Delete `app\build` folder
3. Run: `.\gradlew.bat clean`
4. Re-run the logo script
5. Run: `.\gradlew.bat installDebug`
6. Uninstall app from device and reinstall

### Logo looks blurry

- Make sure you're using high-quality PNG source
- The script uses LANCZOS resampling for best quality
- Original image should be at least 512x512 px

---

## 📝 Summary

**The logo won't change until you:**

1. Save your brain logo image as `user_logo.png` in `E:\MindMirrorAI\`
2. Run `python save_user_logo.py`
3. Rebuild with `.\gradlew.bat clean installDebug`

**Your beautiful brain neural network logo will then appear everywhere in the app!** 🧠✨

---

## 💡 Pro Tip

If you want to test if the script works before building:

```bash
python save_user_logo.py
```

You should see:

```
📱 Processing your custom logo...
   Original size: 1200x1200  (or whatever your image size is)
   ✓ Created mdpi (48x48)
   ✓ Created hdpi (72x72)
   ✓ Created xhdpi (96x96)
   ✓ Created xxhdpi (144x144)
   ✓ Created xxxhdpi (192x192)

✅ Logo integration complete!
```

If you see this, the script worked! Just rebuild the app.
