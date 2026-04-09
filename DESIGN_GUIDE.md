# Cryonix Launcher - Visual Design Guide

## 📱 PORTRAIT MODE VISUAL LAYOUT

```
╔═══════════════════════════════════════╗
║ 📋  📚  💬  📁  (Icons + Labels)      ║ ← Quick Actions Bar
║ Wiki Versions Discord Files            ║    Height: wrap_content
║───────────────────────────────────────║    Padding: large (16dp)
║ ◆ Selected Version                     ║ ← Version Selector
║   [Version Dropdown] ✎ Edit            ║    Height: wrap_content
║───────────────────────────────────────║    Padding: large
║ RAM Usage: 0 MB                        ║ ← Info Section
║ Status: Idle                           ║    Height: wrap_content
║───────────────────────────────────────║    Padding: large
║                                        ║
║                                        ║
║  [Fragment Container Content]          ║ ← Main Content
║  (Lists, menus, etc.)                  ║    Flex: grows to fill
║                                        ║
║                                        ║
║───────────────────────────────────────║
║           ┏━━━━━━━━━━━┓               ║ ← Play Button
║           ┃   PLAY    ┃               ║    Height: 56dp
║           ┗━━━━━━━━━━━┛               ║    Margin: large
║╚═══════════════════════════════════════╝
```

### Component Breakdown:

#### 1️⃣ Quick Actions Bar (Top)
- **Layout**: LinearLayout (horizontal)
- **Items**: Wiki, Versions, Discord, Files
- **Each Item**: 
  - Icon: 24dp × 24dp (cyan #00E5FF)
  - Label: 10sp text (light gray #E0E0E0)
  - Layout: Vertical with center gravity
  - Spacing: 1/4 of width (layout_weight=1)

#### 2️⃣ Separator 1
- **Style**: Thin line 1dp height
- **Color**: Cyan #00E5FF (alpha 0.3)
- **Width**: Full width, minus padding

#### 3️⃣ Version Selector
- **Logo Icon**: 20dp × 20dp (green #00FF9C)
- **Label**: "Selected Version" (12sp, gray #B0B0B0)
- **Dropdown**: Full width with 48dp height
- **Edit Button**: 40dp × 40dp (cyan tint)
- **Layout**: Horizontal arrangement

#### 4️⃣ Separator 2
- **Same as Separator 1**

#### 5️⃣ Info Section
- **RAM Usage**: Text only, no box
  - Label: "RAM Usage:" (12sp, gray)
  - Value: "0 MB" (12sp, green #00FF9C)
- **Status**: Text only
  - Label: "Status:" (12sp, gray)
  - Value: "Idle" (12sp, cyan #00E5FF)
- **Layout**: Two horizontal rows

#### 6️⃣ Fragment Container
- **Flex height**: Grows between info section and play button
- **Content**: Whatever fragment is loaded

#### 7️⃣ Play Button
- **Size**: Full width - margins (large = 16dp)
- **Height**: 56dp
- **Background**: Neon green #00FF9C (rounded 8dp)
- **Text**: "PLAY" (bold, 16sp, dark #0B0F14)
- **Margin**: large (16dp) all sides
- **StateListAnimator**: None (flat, no shadow elevation)

---

## 💻 LANDSCAPE MODE VISUAL LAYOUT

```
╔════════╦════════════════════════════╦════════╗
║        ║                            ║        ║
║ 📍     ║  ◆ Game Version            ║        ║
║ Home   ║  [Version Dropdown] ✎      ║ PLAY   ║
║        ║  ─────────────────────────  ║ Button ║
║ 📚     ║                            ║        ║
║ Ver    ║  [Fragment Container       ║ RAM    ║
║        ║   Content Area]            ║ 0 MB   ║
║ ⚙️     ║                            ║        ║
║ Set    ║                            ║ Status ║
║        ║                            ║ Idle   ║
║ 📁     ║                            ║        ║
║ Files  ║                            ║        ║
║        ║                            ║        ║
╚════════╩════════════════════════════╩════════╝
  80dp        Flexible                 120dp
```

### Component Breakdown:

#### 1️⃣ Left Sidebar (Navigation)
- **Width**: 80dp (fixed)
- **Height**: Match parent (full screen height)
- **Background**: Black #000000 with 50% alpha
- **Padding**: medium (8dp)
- **Layout**: LinearLayout (vertical, center top)

**Navigation Items**: (same spacing pattern for each)
- **Icon**: 28dp × 28dp (cyan #00E5FF)
- **Label**: 9sp text (light gray #E0E0E0)
- **Top Margin**: large (16dp) for first, medium (8dp) for others
- **Arrangement**: Vertical with center gravity

#### 2️⃣ Main Content Area (Center)
- **Width**: 0dp (flex: between left sidebar and right panel)
- **Height**: Match parent

**Sub-components**:
1. **Version Selector Section** (top)
   - Logo icon + "Game Version" label
   - Dropdown + edit button (horizontal)
   - Height: wrap_content
   
2. **Separator** (thin cyan line)

3. **Fragment Container** (flex fill)
   - Grows to fill remaining space

#### 3️⃣ Right Panel (Info + Action)
- **Width**: 120dp (fixed)
- **Height**: Match parent (full screen height)
- **Background**: Black #000000 with 50% alpha
- **Padding**: large (16dp)
- **Layout**: LinearLayout (vertical, center)

**Components**:
1. **Play Button** (center top)
   - Size: match_parent × 48dp
   - Margin bottom: large
   - Colors/style: same as portrait

2. **Info Section** (below button)
   - **RAM Display**:
     - Label: "RAM" (10sp, gray)
     - Value: "0 MB" (12sp, green, monospace)
     - Layout: Vertical, center horizontal
   
   - **Status Display** (margin top: large):
     - Label: "Status" (10sp, gray)
     - Value: "Idle" (12sp, cyan)
     - Layout: Vertical, center horizontal

---

## 🎨 COLOR REFERENCE

### Backgrounds:
```
Main BG:  #0B0F14 (Dark almost black, with slight blue tint)
Panel BG: #000000 (Pure black, 50% alpha)
Separator: #00E5FF (Cyan, 30% alpha)
```

### Text:
```
Primary:   #E0E0E0 (Light gray - button labels)
Secondary: #B0B0B0 (Medium gray - descriptions)
Accent:    #00E5FF (Cyan - icons, status indicators)
Success:   #00FF9C (Green - active, RAM, logo, play button)
```

### Button:
```
Play Button:
  Background: #00FF9C (Neon green)
  Text Color: #0B0F14 (Dark)
  Corner Radius: 8dp
  No elevation/shadow
```

---

## 📐 SPACING SCALE (dimen references)

Standard spacing values used:
- **padding_small**: 4dp
- **padding_medium**: 8dp
- **padding_large**: 16dp (most common)
- **padding_extra_large**: 24dp

---

## 🔲 RESPONSIVE BEHAVIOR

### Portrait Adjustments:
- All elements stack vertically
- Full width sections
- 1-column layout

### Landscape Adjustments:
- 3-column layout (sidebar | content | panel)
- Fixed-width sidebars for stability
- Content area expands/contracts as needed

### Fragment Container:
- Portrait: Constrained between separators and button
- Landscape: Fills remaining space in center area

---

## ⚡ INTERACTION ELEMENTS

### Buttons:
- **No rounded corners** except Play button (8dp)
- **No shadows** (flat design)
- **Tint colors**: Interactive elements use cyan or green
- **Touch feedback**: ?attr/selectableItemBackgroundBorderless for image buttons

### Text:
- **Hierarchy**: Size and color convey importance
- **Labels**: Always present with icons
- **Descriptions**: Secondary gray text

### Icons:
- **Size**: 24dp (actions), 28dp (sidebar), 20dp (logo)
- **Color**: Tinted cyan or green
- **Tint attribute**: Allows dynamic color changes

---

## 🧮 Layout Calculations

### Portrait Container Heights:
```
Total = Top Bar + Sep1 + Ver Sel + Sep2 + Info + Fragment + Button
≈ 60dp + 1dp + 90dp + 1dp + 60dp + FLEX + 56dp
```

### Landscape Column Widths:
```
Total = LeftSidebar + MainContent + RightPanel
= 80dp + FLEX + 120dp
```

---

## 🎯 Design System Rules

1. **Minimum touch target**: 48dp (all buttons/interactive elements)
2. **Line height**: 1.5x for comfortable reading
3. **Icon padding**: 8dp minimum around icons
4. **Separator spacing**: Thin lines (1dp) with alpha
5. **Nesting limit**: Max 3 levels of constraint/linear layouts
6. **Text colors**: Only 3 options (primary, secondary, accent)

---

This design maintains visual consistency while being extremely clean and minimal.
The use of icons + labels makes everything instantly recognizable.
The neon accent colors (#00E5FF, #00FF9C) create visual interest without clutter.

