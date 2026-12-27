# MenuAtlas — Design Identity (`com.northfield.menuatlas`)

## 1. Visual Archetype: Culinary Travel Atlas
MenuAtlas feels like a tactile field notebook and emergency kitchen passport crafted for travelers with food allergies. Warm archival parchment paper (`#FDFBF7`) in daylight transitions to roasted espresso ink (`#181411`) in dim bistros and candlelit dining rooms, anchored by high-contrast saffron amber (`#9A4600` / `#F59E0B`) and culinary herb green (`#15803D` / `#4ADE80`).

## 2. Verified WCAG AA Color Palette (`>= 4.5:1`)
| Token | Light Mode | Dark Mode | Purpose |
|---|---|---|---|
| `Surface` / `Background` | `#FDFBF7` | `#181411` | Primary atlas deck canvas |
| `SurfaceVariant` | `#F3EDE2` | `#251F1A` | Recessed dish cards & phrasebook panels |
| `SurfaceContainerHigh` | `#EAE1D3` | `#302821` | Bottom-Sheet Inspector Deck & dialog sheets |
| `Primary` | `#9A4600` (`6.25:1`) | `#F59E0B` (`8.52:1`) | Primary action pills, active deck tab, pro highlight |
| `OnPrimary` | `#FFFFFF` (`6.46:1`) | `#2B1300` (`8.18:1`) | Text/icons on primary accent |
| `BrandSaffron` | `#D97706` | `#F59E0B` | Decorative emblem borders & heat-map pins |
| `Secondary` | `#15803D` (`4.85:1`) | `#4ADE80` (`10.51:1`) | Safe dish indicators & confirmed-negated badges |
| `Error` | `#B91C1C` (`6.26:1`) | `#FCA5A5` (`9.65:1`) | Severe anaphylaxis & allergen danger alerts |
| `Caution` | `#B45309` | `#FBBF24` | Cross-contamination / hidden culinary base warnings |
| `OnSurface` | `#1C1712` (`17.21:1`) | `#F7F1E8` (`16.31:1`) | Primary reading ink |
| `OnSurfaceVariant` | `#4B4035` (`8.65:1`) | `#D6CBBF` (`10.20:1`) | Ingredient metadata & subtitles |

- **Material You Dynamic Color:** Optional toggle in Settings (default `false`) so the Culinary Travel Atlas palette defines the first impression and Play Store screenshots.

## 3. Expressive Typography Pairing
- **Display & Dish Titles:** `Fraunces` (`res/font/fraunces_bold.ttf`) — editorial serif authority for dish names, restaurant cards, and bilingual Chef Card headers.
- **Safety Cards & Breakdowns:** `Inter` (`res/font/inter_regular.ttf`) — crisp legibility at `100%` to `150%` system `fontScale`.
- **Allergen Codes & Numeric Metrics:** `JetBrains Mono` (`res/font/jetbrains_mono_medium.ttf`) with `fontFeatureSettings = "tnum"` on allergen counts, severity scores, scan statistics, and subscription pricing.

## 4. Bespoke UX Navigation: Bottom-Sheet Inspector Deck
- Zero boilerplate bottom navigation bar.
- Single cohesive **Atlas Deck** viewport with:
  - Editorial top bar (`statusBarsPadding()`) hosting active traveler badge, quick Full-Screen Chef Card action, and Settings/Pro trigger.
  - Segmented 3-mode **Atlas Rail** (`Chef Card`, `Scanner`, `Atlas`).
  - Contextual **Bottom-Sheet Inspector Deck** (`ModalBottomSheet`) for dish ingredient dissection, hidden culinary base breakdowns, Pro subscription tiers, and Cloud Sync / Settings.

## 5. Signature Interactive Compose `Canvas` Control
**Flip-to-Chef Full-Screen Native-Language Severe Allergen Card with Cross-Contamination Warning Icons**:
- Custom `Canvas` card framing with corner passport registration marks, perforated kitchen ticket border, severity ribbon, custom vector cross-contamination icons (shared fryer basket, shared grill/wok grate, hidden broth ladle, utensil separation shield), and spring-physics 3D Y-axis flip (`graphicsLayer { rotationY }`) between Traveler English summary and full-contrast Native Chef Card.
- Includes one-tap Full-Screen High-Contrast Kitchen Presentation mode and `HapticFeedbackType.LongPress` / `TextHandleMove` tactile feedback.

## 6. Native Android Superpowers
1. **Jetpack Glance Home Screen Emergency Allergen Card Widget** (`MenuAtlasGlanceWidget`): Displays the active traveler's severe allergens in the selected destination language and launches directly into the Full-Screen Chef Card on tap.
2. **Static App Shortcut (`shortcuts.xml`)**: `"Show Chef Card"` deep-linking straight to the full-screen native-language chef card in emergencies.

## 7. Accessibility & Edge-to-Edge Invariants
- `enableEdgeToEdge()` with `statusBarsPadding()`, `navigationBarsPadding()`, and `imePadding()`.
- `48.dp` minimum touch targets on every icon button, allergen chip, and deck tab.
- Every icon + color risk indicator includes explicit text labels (`SAFE`, `CAUTION`, `DANGER`) — never color alone.
- Tested at `1.5x` `fontScale` without clipping via scrollable card containers and flexible `FlowRow` layouts.
