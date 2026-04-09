# 📁 FILE LOCATIONS & PATHS REFERENCE

## 🎯 PROJECT LOCATION
```
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\
```

---

## 📦 APK FILES (READY TO INSTALL)

### Full Version APK
```
Path: app_pojavlauncher\build\outputs\apk\fullDebug\
File: app_pojavlauncher-full-debug.apk
Size: 70.47 MB
Type: Debug Build
Includes: Complete JRE + LWJGL3
Status: ✅ READY
```

**Direct Path:**
```
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\
app_pojavlauncher\build\outputs\apk\fullDebug\app_pojavlauncher-full-debug.apk
```

### Lightweight APK
```
Path: app_pojavlauncher\build\outputs\apk\noruntimeDebug\
File: app_pojavlauncher-noruntime-debug.apk
Size: 43.26 MB
Type: Debug Build
Includes: Core app only
Status: ✅ READY
```

**Direct Path:**
```
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\
app_pojavlauncher\build\outputs\apk\noruntimeDebug\app_pojavlauncher-noruntime-debug.apk
```

---

## 📝 SOURCE CODE FILES (MODIFIED)

### Main Layout File
```
Location: app_pojavlauncher\src\main\res\layout-land\
File: activity_pojav_launcher.xml
Status: ✅ REDESIGNED (Complete new blue theme)
Size: 517 lines
```

**Direct Path:**
```
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\
app_pojavlauncher\src\main\res\layout-land\activity_pojav_launcher.xml
```

### Manifest File
```
Location: app_pojavlauncher\src\main\
File: AndroidManifest.xml
Status: ✅ UPDATED (Added landscape orientation lock)
Change: Added android:screenOrientation="sensorLandscape"
```

**Direct Path:**
```
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\
app_pojavlauncher\src\main\AndroidManifest.xml
```

---

## 🎨 NEW DRAWABLE FILES (CREATED)

### Location
```
app_pojavlauncher\src\main\res\drawable\
```

### Background & Styling
```
1. zalith_background.xml
   Purpose: Main gradient background
   Color: Dark #0A0A0A to #0F1419

2. glass_card_bg.xml
   Purpose: Standard card styling
   Border: 1dp #00C6FF
   Radius: 16dp

3. glass_card_bg_active.xml
   Purpose: Active card (MODRiTHN)
   Border: 2dp #00FF9C
   Radius: 16dp
```

### Button & Selector Styles
```
4. blue_gradient_button.xml
   Purpose: LAUNCH button gradient
   Colors: #00C6FF → #009DFF
   Radius: 20dp

5. spinner_bg.xml
   Purpose: Version selector background
   Border: 1dp #00C6FF
   Radius: 8dp

6. gradient_news_bg.xml
   Purpose: News section background
   Gradient: #00C6FF with transparency
```

### Icon Files
```
7. ic_player_avatar.xml - User profile avatar icon
8. ic_download.xml - Download button icon
9. ic_extension.xml - Mods/Extensions icon
10. ic_bug.xml - Crash logs icon
11. ic_app_icon.xml - App icon fallback
```

**Direct Path for all drawable files:**
```
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\
app_pojavlauncher\src\main\res\drawable\[filename].xml
```

---

## 📚 DOCUMENTATION FILES (CREATED)

### Project Root Location
```
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\
```

### Documentation Files

**1. DESIGN_ZALITH_BLUE.md**
```
File: DESIGN_ZALITH_BLUE.md
Size: 257 lines / 6.6 KB
Contents: Complete design specifications
Includes: Color palette, layout structure, effects, checklist
Location: Project root
```

**2. DEPLOYMENT_SUMMARY.md**
```
File: DEPLOYMENT_SUMMARY.md
Size: ~450 lines
Contents: Complete project summary
Includes: Implementation details, technical specs, metrics
Location: Project root
```

**3. VISUAL_LAYOUT_GUIDE.md**
```
File: VISUAL_LAYOUT_GUIDE.md
Size: ~400 lines
Contents: Visual references and layout diagrams
Includes: ASCII layouts, dimensions, spacing system
Location: Project root
```

**4. QUICK_START.md**
```
File: QUICK_START.md
Size: ~300 lines
Contents: Installation and usage guide
Includes: Quick actions, troubleshooting, FAQ
Location: Project root
```

**5. FILE_LOCATIONS.md (This file)**
```
File: FILE_LOCATIONS.md
Size: Current file
Contents: All paths and file references
Location: Project root
```

---

## 📖 DIRECTORY STRUCTURE

```
CryonixLauncher/
├── 📱 APK Files
│   ├── app_pojavlauncher/build/outputs/apk/
│   │   ├── fullDebug/
│   │   │   └── app_pojavlauncher-full-debug.apk (70.47 MB) ✅
│   │   └── noruntimeDebug/
│   │       └── app_pojavlauncher-noruntime-debug.apk (43.26 MB) ✅
│   │
├── 📝 Source Code
│   ├── app_pojavlauncher/src/main/
│   │   ├── res/
│   │   │   ├── layout-land/
│   │   │   │   └── activity_pojav_launcher.xml ✅ REDESIGNED
│   │   │   └── drawable/
│   │   │       ├── zalith_background.xml ✅ NEW
│   │   │       ├── glass_card_bg.xml ✅ NEW
│   │   │       ├── glass_card_bg_active.xml ✅ NEW
│   │   │       ├── blue_gradient_button.xml ✅ NEW
│   │   │       ├── spinner_bg.xml ✅ NEW
│   │   │       ├── gradient_news_bg.xml ✅ NEW
│   │   │       ├── ic_player_avatar.xml ✅ NEW
│   │   │       ├── ic_download.xml ✅ NEW
│   │   │       ├── ic_extension.xml ✅ NEW
│   │   │       ├── ic_bug.xml ✅ NEW
│   │   │       └── ic_app_icon.xml ✅ NEW
│   │   └── AndroidManifest.xml ✅ UPDATED
│   │
├── 📚 Documentation
│   ├── DESIGN_ZALITH_BLUE.md ✅
│   ├── DEPLOYMENT_SUMMARY.md ✅
│   ├── VISUAL_LAYOUT_GUIDE.md ✅
│   ├── QUICK_START.md ✅
│   └── FILE_LOCATIONS.md ✅
│
└── 🔧 Build Files
    └── gradle/
        └── ... (build configuration)
```

---

## 🔗 QUICK COPY-PASTE PATHS

### APK Files
```powershell
# Full Version
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\app_pojavlauncher\build\outputs\apk\fullDebug\app_pojavlauncher-full-debug.apk

# Lightweight Version
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\app_pojavlauncher\build\outputs\apk\noruntimeDebug\app_pojavlauncher-noruntime-debug.apk
```

### Layout File
```powershell
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\app_pojavlauncher\src\main\res\layout-land\activity_pojav_launcher.xml
```

### Manifest File
```powershell
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\app_pojavlauncher\src\main\AndroidManifest.xml
```

### Drawable Folder
```powershell
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\app_pojavlauncher\src\main\res\drawable\
```

### Documentation Folder
```powershell
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\
```

---

## 📊 FILE SUMMARY

### Files Modified
| File | Status | Location |
|------|--------|----------|
| activity_pojav_launcher.xml | ✅ Redesigned | layout-land/ |
| AndroidManifest.xml | ✅ Updated | src/main/ |

### Files Created - Drawables (11)
| File | Type | Status |
|------|------|--------|
| zalith_background.xml | Background | ✅ New |
| glass_card_bg.xml | Card Style | ✅ New |
| glass_card_bg_active.xml | Card Style | ✅ New |
| blue_gradient_button.xml | Button | ✅ New |
| spinner_bg.xml | Selector | ✅ New |
| gradient_news_bg.xml | Background | ✅ New |
| ic_player_avatar.xml | Icon | ✅ New |
| ic_download.xml | Icon | ✅ New |
| ic_extension.xml | Icon | ✅ New |
| ic_bug.xml | Icon | ✅ New |
| ic_app_icon.xml | Icon | ✅ New |

### Files Created - Documentation (5)
| File | Lines | Size | Status |
|------|-------|------|--------|
| DESIGN_ZALITH_BLUE.md | 257 | 6.6 KB | ✅ New |
| DEPLOYMENT_SUMMARY.md | ~450 | ~12 KB | ✅ New |
| VISUAL_LAYOUT_GUIDE.md | ~400 | ~11 KB | ✅ New |
| QUICK_START.md | ~300 | ~8 KB | ✅ New |
| FILE_LOCATIONS.md | This file | ~5 KB | ✅ New |

---

## 🎯 WHERE TO FIND EVERYTHING

### I Want to...

**...Install the APK**
→ Get file from: `app_pojavlauncher\build\outputs\apk\fullDebug\`

**...View the UI Design Code**
→ Open file: `layout-land\activity_pojav_launcher.xml`

**...Understand the Design**
→ Read file: `DESIGN_ZALITH_BLUE.md` (in project root)

**...Get Quick Instructions**
→ Read file: `QUICK_START.md` (in project root)

**...See Visual Layout**
→ Read file: `VISUAL_LAYOUT_GUIDE.md` (in project root)

**...Get Full Project Summary**
→ Read file: `DEPLOYMENT_SUMMARY.md` (in project root)

**...Edit the Drawables**
→ Go to folder: `src/main/res/drawable/`

**...Change Colors**
→ Edit any drawable file: `drawable/*.xml`

**...Update Manifest**
→ Edit file: `src/main/AndroidManifest.xml`

**...Rebuild the App**
→ Run command: `./gradlew assembleDebug`

---

## ✅ VERIFICATION CHECKLIST

Use this to verify all files are in place:

- [ ] APK exists: `fullDebug/app_pojavlauncher-full-debug.apk` (70.47 MB)
- [ ] APK exists: `noruntimeDebug/app_pojavlauncher-noruntime-debug.apk` (43.26 MB)
- [ ] Layout: `layout-land/activity_pojav_launcher.xml` (517 lines)
- [ ] Manifest: `src/main/AndroidManifest.xml` (updated)
- [ ] Drawable: `drawable/zalith_background.xml`
- [ ] Drawable: `drawable/glass_card_bg.xml`
- [ ] Drawable: `drawable/glass_card_bg_active.xml`
- [ ] Drawable: `drawable/blue_gradient_button.xml`
- [ ] Drawable: `drawable/spinner_bg.xml`
- [ ] Drawable: `drawable/gradient_news_bg.xml`
- [ ] Drawable: `drawable/ic_player_avatar.xml`
- [ ] Drawable: `drawable/ic_download.xml`
- [ ] Drawable: `drawable/ic_extension.xml`
- [ ] Drawable: `drawable/ic_bug.xml`
- [ ] Drawable: `drawable/ic_app_icon.xml`
- [ ] Doc: `DESIGN_ZALITH_BLUE.md` (project root)
- [ ] Doc: `DEPLOYMENT_SUMMARY.md` (project root)
- [ ] Doc: `VISUAL_LAYOUT_GUIDE.md` (project root)
- [ ] Doc: `QUICK_START.md` (project root)
- [ ] Doc: `FILE_LOCATIONS.md` (project root)

---

## 🚀 NEXT ACTION

### To Install and Test
```powershell
# Copy the APK path
C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\
  app_pojavlauncher\build\outputs\apk\fullDebug\app_pojavlauncher-full-debug.apk

# Or use ADB
adb install -r "C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\app_pojavlauncher\build\outputs\apk\fullDebug\app_pojavlauncher-full-debug.apk"
```

### To View Documentation
```powershell
# All docs are in project root
cd "C:\Users\Gopal Sharma\Downloads\MojoLauncher-3_openjdk\CryonixLauncher\"

# Open in text editor or IDE
DESIGN_ZALITH_BLUE.md
DEPLOYMENT_SUMMARY.md
VISUAL_LAYOUT_GUIDE.md
QUICK_START.md
FILE_LOCATIONS.md
```

---

**All files ready and documented!** ✅

**Project Status**: Complete & Ready for Deployment 🚀

