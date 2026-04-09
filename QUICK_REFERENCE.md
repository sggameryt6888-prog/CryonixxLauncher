# Cryonix Launcher - Quick Reference

## 📋 NEW UI STRUCTURE

### Portrait Mode (Phone)
```
Activity: activity_pojav_launcher.xml

Root Container: ConstraintLayout
  ├─ Quick Actions Bar (ID: quick_actions_bar)
  │  ├─ btn_wiki
  │  ├─ btn_versions
  │  ├─ btn_discord
  │  └─ btn_files
  ├─ separator_1 (thin cyan line)
  ├─ Version Selector Section (ID: version_selector_section)
  │  ├─ account_spinner
  │  └─ edit_version_button
  ├─ separator_2 (thin cyan line)
  ├─ Info Section (ID: info_section)
  │  ├─ ram_usage_text
  │  └─ status_text
  ├─ Fragment Container (ID: container_fragment)
  ├─ Play Button (ID: bottom_play_button)
  └─ Progress Layout (ID: progress_layout, hidden by default)
```

### Landscape Mode (Tablet)
```
Activity: activity_pojav_launcher.xml (layout-land)

Root Container: ConstraintLayout
  ├─ Left Sidebar (ID: left_sidebar)
  │  ├─ btn_home
  │  ├─ btn_versions_land
  │  ├─ btn_settings_land
  │  └─ btn_files_land
  ├─ Main Content Area (ID: main_content)
  │  ├─ Version Selector (ID: version_selector_land)
  │  │  ├─ account_spinner
  │  │  └─ edit_version_button
  │  ├─ separator_land_1 (thin cyan line)
  │  └─ Fragment Container (ID: container_fragment)
  ├─ Right Panel (ID: right_panel)
  │  ├─ Play Button (ID: bottom_play_button)
  │  └─ Info Section (ID: info_section_land)
  │     ├─ ram_usage_text
  │     └─ status_text
  └─ Progress Layout (ID: progress_layout, hidden by default)
```

---

## 🎨 COLORS (Hardcoded in XML)

| Element | Color | Opacity | Usage |
|---------|-------|---------|-------|
| Background | #0B0F14 | 100% | Main background |
| Panels | #000000 | 50% | Left/Right sidebars |
| Separators | #00E5FF | 30% | Dividing lines |
| Icons | #00E5FF | 100% | Navigation items |
| Logo | #00FF9C | 100% | Launcher logo |
| Labels | #E0E0E0 | 100% | Button text |
| Description | #B0B0B0 | 100% | Secondary text |
| Status (Idle) | #00E5FF | 100% | Idle state |
| Status (Active) | #00FF9C | 100% | Active state |
| Play Button | #00FF9C | 100% | Play button bg |
| Play Button Text | #0B0F14 | 100% | Dark text on button |

---

## 📐 DIMENSIONS (All Hardcoded as @dimen refs)

Standard spacing values:
- **padding_small**: 4dp
- **padding_medium**: 8dp
- **padding_large**: 16dp
- **padding_extra_large**: 24dp

Icon sizes:
- Quick action icons: 24dp
- Sidebar icons: 28dp
- Logo icon: 20dp
- Button icons: 36-40dp

Heights:
- Quick action items: wrap_content
- Play button: 56dp (portrait), 48dp (landscape)
- Version dropdown: 48dp (portrait), 42dp (landscape)
- Sidebars: match_parent
- Separators: 1dp

Widths:
- Left sidebar: 80dp
- Right panel: 120dp
- Full width elements: 0dp (with constraints)

---

## 🔗 KEY VIEW IDs

### Shared Across Both Layouts:
- `container_fragment` - Main content area
- `account_spinner` - Version selector
- `edit_version_button` - Edit button
- `bottom_play_button` - Play button
- `ram_usage_text` - RAM text
- `status_text` - Status text
- `progress_layout` - Progress indicator

### Portrait Only:
- `quick_actions_bar` - Top button bar
- `btn_wiki` - Wiki button
- `btn_versions` - Versions button
- `btn_discord` - Discord button
- `btn_files` - Files button
- `version_selector_section` - Version area
- `info_section` - Info display
- `separator_1`, `separator_2` - Lines

### Landscape Only:
- `left_sidebar` - Left navigation
- `main_content` - Center content area
- `right_panel` - Right info panel
- `btn_home` - Home button
- `btn_versions_land` - Versions button
- `btn_settings_land` - Settings button
- `btn_files_land` - Files button
- `version_selector_land` - Version area
- `info_section_land` - Info display
- `separator_land_1` - Divider line

---

## 📱 DRAWABLE ASSETS

New drawables created:
| File | Purpose | Size | Color |
|------|---------|------|-------|
| `cryonix_play_button_bg.xml` | Play button background | N/A | #00FF9C |
| `ic_home.xml` | Home icon | 24dp | White (tinted) |
| `ic_info.xml` | Wiki info icon | 24dp | White (tinted) |
| `ic_px_discord.xml` | Discord icon | 24dp | White (tinted) |
| `ic_px_layers.xml` | Versions icon | 24dp | White (tinted) |
| `ic_folder.xml` | Files icon | 24dp | White (tinted) |

Existing drawables used:
- `cryonix_launcher_logo` - Logo (tinted green)
- `ic_px_sliders` - Settings icon (already existed)

---

## ⚙️ LAYOUT PROPERTIES

### Portrait (activity_pojav_launcher.xml)
- Root: ConstraintLayout, match_parent × match_parent
- Background: #0B0F14
- Margins: mostly large (16dp)
- Orientation: Vertical (via ConstraintLayout constraints)

### Landscape (activity_pojav_launcher.xml in layout-land/)
- Root: ConstraintLayout, match_parent × match_parent
- Background: #0B0F14
- Margins: mostly large (16dp)
- Orientation: Horizontal (via ConstraintLayout constraints)
- Panel heights: match_parent (full screen)
- Panel widths: fixed (80dp, flex, 120dp)

---

## 🎯 INTERACTION POINTS

All interactive elements and their expected handlers:

### Buttons (Portrait):
```kotlin
btn_wiki.setOnClickListener { /* Open wiki */ }
btn_versions.setOnClickListener { /* Show versions */ }
btn_discord.setOnClickListener { /* Open Discord */ }
btn_files.setOnClickListener { /* Open file manager */ }
edit_version_button.setOnClickListener { /* Edit version */ }
bottom_play_button.setOnClickListener { /* Launch game */ }
account_spinner.setOnItemSelectedListener { /* Change account */ }
```

### Buttons (Landscape):
```kotlin
btn_home.setOnClickListener { /* Go home */ }
btn_versions_land.setOnClickListener { /* Show versions */ }
btn_settings_land.setOnClickListener { /* Open settings */ }
btn_files_land.setOnClickListener { /* Open file manager */ }
edit_version_button.setOnClickListener { /* Edit version */ }
bottom_play_button.setOnClickListener { /* Launch game */ }
account_spinner.setOnItemSelectedListener { /* Change account */ }
```

### Dynamic Updates:
```kotlin
// RAM Usage (both layouts)
val ramText = findViewById<TextView>(R.id.ram_usage_text)
ramText.text = "$mbUsed MB"

// Status (both layouts)
val statusText = findViewById<TextView>(R.id.status_text)
statusText.text = "Idle"  // or "Launching", "Running", etc.
statusText.setTextColor(Color.parseColor("#00E5FF"))  // or #00FF9C
```

---

## 📋 TESTING CHECKLIST

- [ ] Portrait layout displays correctly on phones
- [ ] Landscape layout displays correctly on tablets/landscape mode
- [ ] All icons render with correct colors
- [ ] All text is readable with proper contrast
- [ ] Play button is prominent and easily tappable
- [ ] Fragment loads in container
- [ ] Dynamic text updates work (RAM, status)
- [ ] Navigation buttons are responsive
- [ ] No layout overlapping or clipping
- [ ] Separators are visible but subtle
- [ ] Margins and padding are consistent

---

## 🔄 FILE LOCATIONS

```
app_pojavlauncher/
  src/main/
    res/
      layout/
        activity_pojav_launcher.xml        ← PORTRAIT (UPDATED)
      layout-land/
        activity_pojav_launcher.xml        ← LANDSCAPE (UPDATED)
      drawable/
        cryonix_play_button_bg.xml         ← NEW
        ic_home.xml                        ← NEW
        ic_info.xml                        ← NEW
        ic_px_discord.xml                  ← NEW
        ic_px_layers.xml                   ← NEW
        ic_folder.xml                      ← NEW
        ic_px_sliders.xml                  ← (already exists)
        cryonix_launcher_logo              ← (already exists)
```

---

## 🚀 BUILD & RUN

1. Open project in Android Studio
2. Sync Gradle (should have no new dependencies)
3. Build APK
4. Test on devices/emulators in both orientations
5. Verify all colors match the neon theme
6. Check responsiveness on different screen sizes

---

## 💡 KEY DIFFERENCES FROM PREVIOUS DESIGN

| Aspect | Before | After |
|--------|--------|-------|
| Card design | Heavy cards with shadows | Clean rows with no boxes |
| Background | Complex drawable | Simple solid #0B0F14 |
| Icons | Some missing labels | Icons + labels everywhere |
| Separators | Thick glowing lines | Thin transparent lines |
| Navigation | Hidden in menus | Always visible |
| Layout | Bulky, nested containers | Flat, simple constraints |
| Color usage | Multiple colors everywhere | Strategic neon accents |
| Professional feel | Somewhat childish | Clean and modern |

---

**All changes are complete and ready to test! 🎉**

