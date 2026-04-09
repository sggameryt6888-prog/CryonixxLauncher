# CRYONIX LAUNCHER - VISUAL LAYOUT REFERENCE

## 🎨 LANDSCAPE VIEW (Actual Implementation)

```
┌─────────────────────────────────────────────────────────────────────────────────────────────┐
│  🔵 Cryonix Launcher                                          ⬇️ Download    ⚙️ Settings   │
├─────────────────────────────────────────────────────────────────────────────────────────────┤
│                                                                                             │
│  ╔═══════════════════════════╗  ╔═══════════════════════════════════════════════════════╗  │
│  ║ 📋 MENU CARDS             ║  ║  CENTER CONTENT AREA                                  ║  │
│  ║ ─────────────────────────  ║  ║                                                       ║  │
│  ║ 📋 About Launcher         ║  ║  Game Updates                                          ║  │
│  ║ 🎮 Manage Controls        ║  ║  Latest Minecraft News & Features                      ║  │
│  ║ 📁 Game Directory         ║  ║                                                       ║  │
│  ║ ⚙️  Execute .jar           ║  ║                                                       ║  │
│  ║ 🐛 Crash Logs             ║  ║                                                       ║  │
│  ║ 🎮 MODRiTHN (Active)     ║  ║                                                       ║  │
│  ║    ▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓       ║  ╚═══════════════════════════════════════════════════════╝  │
│  ╚═══════════════════════════╝                                                            │
│                                   ╔═══════════════════════════════════════════════════╗   │
│                                   ║ USER PROFILE                                      ║   │
│                                   ║ 🟦 Player                                          ║   │
│                                   ║    LittleSkin                                     ║   │
│                                   ╠═══════════════════════════════════════════════════╣   │
│                                   ║ MINECRAFT VERSION                              ✏️  ║   │
│                                   ║ [1.21.4 ▼]                                       ║   │
│                                   ╠═══════════════════════════════════════════════════╣   │
│                                   ║          🎮 LAUNCH GAME 🎮                       ║   │
│                                   ║  (Blue Gradient, 56dp height, Glow effect)      ║   │
│                                   ╠═══════════════════════════════════════════════════╣   │
│                                   ║ RAM Usage: 0 MB  │  Status: Ready                ║   │
│                                   ╚═══════════════════════════════════════════════════╝   │
│                                                                                             │
└─────────────────────────────────────────────────────────────────────────────────────────────┘
```

---

## 📐 PANEL DIMENSIONS

### Screen Layout
```
┌──────────┬─────────────────────────────┬──────────┐
│  LEFT    │      CENTER AREA            │  RIGHT   │
│  PANEL   │      (FLEX/OPTIONAL)        │  PANEL   │
│          │                             │          │
│ 240 dp   │        Remaining            │ 280 dp   │
└──────────┴─────────────────────────────┴──────────┘
```

### Aspect Ratio: 16:9 (Landscape)
- **Total Width**: 100% of screen
- **Left Panel**: 240dp (fixed)
- **Center**: Flexible/Remaining space
- **Right Panel**: 280dp (fixed)
- **Top Bar**: 56dp (full width)

---

## 🎨 COLOR SCHEME

### Primary Colors
```css
Background Dark:    #0A0A0A  ████████████████░
Background Gray:    #111111  █████████████████
Accent Blue:        #00C6FF  ████████████████████
Dark Blue:          #009DFF  ████████████████████
Highlight Green:    #00FF9C  ████████████████████
```

### Text Colors
```css
Primary Text:       #FFFFFF  ████████████████████ (White)
Secondary Text:     #A0A0A0  ████████████░░░░░░░░ (Light Gray)
Tertiary Text:      #B0B0B0  ████████████░░░░░░░░ (Medium Gray)
```

---

## 📱 TOP BAR LAYOUT

```
┌─────────────────────────────────────────────────────────────────┐
│  🔵 Icon  Cryonix Launcher          Download Icon   Settings    │
│  (28dp)   (White, Bold 16sp)        (40dp) (Blue)   (40dp Blue) │
└─────────────────────────────────────────────────────────────────┘
Height: 56dp
Background: #0A0A0A
Separator: #00C6FF @ 15% alpha (1dp line below)
```

---

## 📋 LEFT PANEL - MENU CARDS

```
┌────────────────────────────┐
│ Padding: 16dp all sides    │
│ Background: Transparent    │
│                            │
│ ┌──────────────────────┐   │
│ │ 📋 About Launcher   │   │ Height: 48dp
│ └──────────────────────┘   │ Margin: 8dp bottom
│                            │ Border: 1dp #00C6FF
│ ┌──────────────────────┐   │ Radius: 16dp
│ │ 🎮 Manage Controls  │   │ Icons: 24dp (Blue tint)
│ └──────────────────────┘   │ Text: White 13sp
│                            │
│ ┌──────────────────────┐   │
│ │ 📁 Game Directory   │   │
│ └──────────────────────┘   │
│                            │
│ ┌──────────────────────┐   │
│ │ ⚙️  Execute .jar      │   │
│ └──────────────────────┘   │
│                            │
│ ┌──────────────────────┐   │
│ │ 🐛 Crash Logs       │   │
│ └──────────────────────┘   │
│                            │
│ ┌──────────────────────┐   │
│ │ 🎮 MODRiTHN         │   │ Active: Green border
│ │   (Green highlight) │   │ #2dp #00FF9C
│ └──────────────────────┘   │ Green text: #00FF9C
│                            │
└────────────────────────────┘
Width: 240dp
Height: 100% (Full screen height - top bar)
```

---

## 👤 RIGHT PANEL - USER PROFILE

```
┌──────────────────────────────────┐
│ Padding: 16dp                    │
│                                  │
│ ╔════════════════════════════╗   │
│ ║ 🟦 Player              ║   │ Profile Card
│ ║    LittleSkin          ║   │ Height: Wrap
│ ║                        ║   │ Margin Bottom: 16dp
│ ║ (Avatar 48x48, Blue)   ║   │ Border: 1dp #00C6FF
│ ╚════════════════════════════╝   │ Radius: 16dp
│                                  │
│ ╔════════════════════════════╗   │
│ ║ Minecraft Version    [✏️]  ║   │ Version Card
│ ║ [1.21.4              ▼]   ║   │ Edit icon: 28dp
│ ║                        ║   │ Spinner: 40dp height
│ ║ (Border: 1dp #00C6FF) ║   │ Margin Bottom: 16dp
│ ╚════════════════════════════╝   │
│                                  │
│ ╔════════════════════════════╗   │
│ ║   🎮 LAUNCH GAME 🎮       ║   │ Main Button
│ ║                          ║   │ Height: 56dp
│ ║ (Blue Gradient Button)   ║   │ Margin Bottom: 16dp
│ ║ Text: Black Bold 16sp    ║   │ Gradient: #00C6FF→#009DFF
│ ║ Radius: 20dp, Glow       ║   │ Corner Radius: 20dp
│ ╚════════════════════════════╝   │
│                                  │
│ ╔════════════════════════════╗   │
│ ║ RAM Usage    │  Status    ║   │ Info Card
│ ║ 0 MB         │  Ready     ║   │ Margin Top: 16dp
│ ║                        ║   │ Border: 1dp #00C6FF
│ ║ (Blue values, monospace)║   │ Separator: 1dp #00C6FF
│ ╚════════════════════════════╝   │
│                                  │
└──────────────────────────────────┘
Width: 280dp
Height: 100% (Full screen height - top bar)
Margin End: 12dp
Margin Top: 12dp
Margin Bottom: 12dp
```

---

## 🎮 LAUNCH BUTTON DETAIL

```
╔════════════════════════════════════════╗
║                                        ║
║       🎮 LAUNCH GAME 🎮               ║
║                                        ║
║     (Tap to start the game)            ║
║                                        ║
╚════════════════════════════════════════╝

Width: Match Parent (280dp - 32dp padding = 248dp)
Height: 56dp
Background: Linear Gradient
  Start Color: #00C6FF (Cyan Blue)
  End Color:   #009DFF (Dark Blue)
  Angle: 135 degrees
Text: "LAUNCH GAME"
Text Color: #0A0A0A (Black)
Text Size: 16sp, Bold
Corner Radius: 20dp
Effects:
  - Soft shadow beneath
  - Glow effect on press
  - Scale animation (98% on press)
State Animator: Disabled (custom styling)
```

---

## 📊 CARD STYLING

### Standard Card (Glass Morphism)
```
┌────────────────────────────┐
│ Content                    │
│                            │
│ Card styling:              │
│ - Background: #111111      │
│ - Border: 1dp #00C6FF      │
│ - Border Radius: 16dp      │
│ - Padding: 12dp            │
│ - Shadow: Subtle           │
└────────────────────────────┘
```

### Active Card (MODRiTHN)
```
┌────────────────────────────┐
│ MODRiTHN (Green)           │
│                            │
│ Card styling:              │
│ - Background: #1A2A2A      │
│ - Border: 2dp #00FF9C      │
│ - Border Radius: 16dp      │
│ - Text Color: #00FF9C      │
│ - Padding: 12dp            │
│ - Glow: Green effect       │
└────────────────────────────┘
```

---

## ✏️ RESPONSIVE BEHAVIOR

### Tablet/Large Screens
```
Layout scales proportionally:
- Panels maintain 240dp/280dp width
- Center area expands
- All proportions preserved
- Touch targets remain accessible
```

### Phone/Small Landscape
```
Layout adapts gracefully:
- All panels fit on screen
- No horizontal scrolling
- Touch targets: 48dp minimum
- Edge padding: 12dp maintained
```

### Safe Areas (Notch)
```
Top Notch: Top bar shifts down
Side Notch: Panels shift inward
Corner Radius: Respects safe area
Padding: Maintained for all variants
```

---

## 🎨 ANIMATION SPECS

### Button Press
```
Scale: 100% → 98%
Duration: 100ms
Easing: Linear
Opacity: 100% → 95%
```

### Card Hover (Touch)
```
Glow Intensity: 0% → 50%
Duration: 200ms
Color: #00C6FF
Blur Radius: 8dp
```

### Transition Effects
```
Fade In/Out: 300ms (Ease in-out)
Slide Up/Down: 350ms (Spring)
Emphasis: 400ms (Pulse glow)
```

---

## 📐 SPACING SYSTEM

### Standard Dimensions
```
Extra Small:  4dp   (@dimen/_4sdp)
Small:        8dp   (@dimen/_8sdp)
Medium:       12dp  (@dimen/_12sdp)
Large:        16dp  (@dimen/_16sdp)
Extra Large:  24dp  (@dimen/_24sdp)
```

### Element Sizes
```
Icons:        24dp-40dp
Buttons:      48dp-56dp height
Cards:        48dp minimum height
Avatar:       48dp x 48dp
Spinner:      40dp height
Separator:    1dp thickness
Border:       1dp-2dp thickness
```

---

## 🔄 LAYOUT CONSTRAINTS

### ConstraintLayout Positioning
```
Top Bar:
  - Start to parent start
  - End to parent end
  - Top to parent top
  - Height: Fixed 56dp

Left Panel:
  - Start to parent start
  - Top to top separator bottom
  - Bottom to parent bottom
  - Width: Fixed 240dp

Center Area:
  - Start to left panel end
  - End to right panel start
  - Top to top separator bottom
  - Bottom to parent bottom

Right Panel:
  - End to parent end
  - Top to top separator bottom
  - Bottom to parent bottom
  - Width: Fixed 280dp
```

---

## ✅ FINAL VISUAL SUMMARY

### Key Visual Elements
- **Blue Theme**: Consistent #00C6FF throughout
- **Glass Cards**: 16dp radius, subtle borders
- **Gradient Button**: Professional blue gradient
- **Clean Layout**: Proper spacing, no clutter
- **Professional Look**: Premium gaming aesthetic
- **Accessibility**: Large touch targets, high contrast

### User Experience
- **One Glance**: All info visible immediately
- **One Tap**: Direct path to launch game
- **Responsive**: Smooth, snappy interactions
- **Immersive**: Landscape-only, no distractions
- **Gaming Focus**: Everything supports quick gameplay launch

### Design Philosophy
- **Minimal**: Only essential elements
- **Fast**: Quick visual load
- **Clean**: No unnecessary decoration
- **Professional**: Gamer-grade quality
- **Premium**: Zalith-inspired polish

---

**Generated**: April 8, 2026  
**Launcher**: Cryonix Launcher  
**Layout**: Landscape Only  
**Theme**: Premium Blue (#00C6FF)  
**Status**: ✅ FINALIZED & READY

