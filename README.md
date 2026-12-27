# MenuAtlas — Dish Decoder & Severe Allergen Atlas

**Decode foreign restaurant menus, spot hidden culinary allergens, and flash chef-ready native-language emergency cards — 100% offline.**

MenuAtlas (`com.northfield.menuatlas`) is built by **Northfield Software LTD** for international travelers, families, and diners with celiac disease or severe food allergies. Unlike scanners that gate critical safety alerts behind paywalls, MenuAtlas keeps all 14 major allergen alerts, hidden-base detection, and 26-language Chef Cards **100% free and offline**.

## Key Capabilities

- **Flip-to-Chef Full-Screen Native Allergen Card**: Interactive Compose `Canvas` card with 3D flip between Traveler English summary and high-contrast Kitchen Alert in 26 languages (`ja`, `es`, `fr`, `it`, `de`, `pt`, `zh`, `ko`, `th`, `vi`, `hi`, `id`, `tr`, `ar`, and more), complete with custom cross-contamination prep icons (shared fryer, shared grill/wok, hidden broths/sauces, clean utensils).
- **Offline CameraX + ML Kit Multi-Script Menu Scanner**: Scan paper menus in Latin, Japanese, Korean, Chinese, or Devanagari scripts, or paste dish text to flag 14 major allergens and 45+ hidden culinary bases (`dashi`/bonito, `roux`/wheat, `satay`/peanut, `ghee`/dairy, `fish sauce`, `oyster sauce`, `tahini`) with deterministic negation awareness (`without`, `sans`, `sin`, `抜き`).
- **Home Screen Glance Emergency Widget & App Shortcut**: Launch your full-screen Chef Card in one tap from the home screen or launcher shortcut (`Show Chef Card`).
- **MenuAtlas Pro (Optional Upgrade via Google Play Billing v8)**:
  - Multimodal **Gemini 2.5 Flash** menu photo decoder explaining cooking methods, flavor profiles, and subtle hidden risks on stylized or dim-lit menus.
  - Multi-traveler **Combined Group Allergen Matrix** and companion profiles.
  - Printable wallet-sized **PDF Travel Allergen Card Pack** and sanitized CSV backup.
  - Optional encrypted multi-device cloud sync via Google Sign-In & Cloud Firestore.

## Privacy & Open Architecture

- Zero ads, zero third-party ad trackers, zero mandatory sign-up wall.
- Core OCR, allergen analysis, Room database, and 26-language phrasebooks work offline.
- Read [PRIVACY_POLICY.md](PRIVACY_POLICY.md) for complete details.

## Build From Source

```bash
./gradlew spotlessCheck detekt lintDebug testDebugUnitTest
./gradlew assembleDebug
```
