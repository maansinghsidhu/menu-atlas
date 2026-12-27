# MenuAtlas (`menu-atlas`) — Bespoke Commercial Google Play Specification

- **Global Portfolio Number:** App #50 of 150 (Wave 2 · Position #20/30)
- **Package ID:** `com.northfield.menuatlas`
- **Google Play Title (`<= 30` chars):** `MenuAtlas: Dish & Allergen`
- **Cluster & Pillar:** `B5` — CameraX Optical Rulers, Spatial Layout, Diagram OCR & Assistive Vision (Pillar B — Multimodal AI Scanner, Vision, Audio & Document Studios)
- **Research Rubric Score:** **93/100**
- **Firebase Blaze Project:** `fleet-03-maani`
- **Identity Platform Auth Tenant ID (`FIREBASE_TENANT_ID`):** `menu-atlas-k1w7p`
- **Named Cloud Firestore Database ID (`FIRESTORE_DATABASE_ID`):** `menu-atlas`
- **Privacy Policy URL:** `https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas`

---

## 1. Market Research & Competitor Gap Evidence
- **Value Proposition:** Decode foreign restaurant menus, see dish components, and flash chef-ready severe-allergen cards.
- **Competitor Gap Verified:** Menu and allergen scanners on Play Store draw severe safety complaints for gating allergen alerts behind sudden paywalls mid-scan, failing on dim/stylized restaurant fonts, and omitting cross-contamination chef phrases.
- **Primary ASO Keyword:** `restaurant menu allergen scanner`
- **Secondary ASO Keywords:** `travel allergy card app`, `foreign menu dish translator`, `celiac dining scanner`

## 2. Strictly Bespoke UX & Visual Identity (ZERO Starter Templates Allowed)
- **UX Navigation Paradigm (Build Ground-Up):** **Bottom-Sheet Inspector Deck**
- **Design Archetype:** Culinary Travel Atlas
- **Verified Light/Dark Brand Palette (`>= 4.5:1` WCAG Contrast):**
  - Light Surface: `#FDFBF7` · Dark Surface: `#181411`
  - Primary Accent: `#D97706` · Secondary Accent: `#15803D`
- **Typography Pairing:** Fraunces (dish titles) + Inter (culinary breakdowns and safety cards) + JetBrains Mono (allergen codes) (use `fontFeatureSettings = "tnum"` on all numeric metrics/calculators).
- **Signature Custom Compose `Canvas` / Interactive Control:** Flip-to-Chef Full-Screen Native-Language Severe Allergen Card with Cross-Contamination Warning Icons
- **Native Android Superpower:** Home Screen Glance Emergency Allergen Card Widget and App Shortcut ('Show Chef Card')
- **Permissions Policy:** `android.permission.CAMERA`

## 3. Core Pure-Kotlin Domain Engine
On-device ML Kit multi-script OCR plus offline 14-major-allergen and hidden-culinary-base dictionary (dashi/bonito, roux/wheat, satay/peanut, ghee/dairy, fish sauce) with deterministic negation-aware ('without', 'sans', 'sin') safety flagging.

## 4. Two-Tier Commercial Value & Monetization (Google Play Billing Library v8)

### Generous Free Tier (100% Offline-Capable, Zero Forced Login, Zero Ads)
- 100% offline culinary glossary and severe-allergen travel card generator in 25+ languages with zero paywalls on safety alerts
- On-device CameraX menu text scanner highlighting hidden allergen risks in single-meal view
- One-tap full-screen high-contrast Chef Card with cross-contamination prep warnings
- Plain-text and image share of custom travel allergy card for dining companions

### High-Converting Paid Pro Tier (`com.android.billingclient:billing-ktx:8.0.0`)
- **Play Billing Product IDs & Pricing:**
  - Monthly Subscription (`menuatlas_pro_monthly`): `$4.99/mo`
  - Annual Subscription (`menuatlas_pro_yearly`): `$29.99/yr` *(highlighted best-value plan)*
  - Lifetime One-Time Unlock (`menuatlas_pro_lifetime`): `$49.99`
- **Pro Features:**
- Gemini 2.5 Flash multimodal stylized foreign menu parser explaining cooking method, flavor profile, and subtle hidden-ingredient risks
- Family dietary profile sync across devices via Firebase Auth and Cloud Firestore
- Printable wallet-sized PDF travel allergen card pack and offline trip phrasebook
- Multi-traveler combined allergen filter matrix and saved restaurant dish journal
- **Firebase AI Logic (`com.google.firebase:firebase-ai` -> `gemini-2.5-flash`):**
  Multimodal Gemini 2.5 Flash restaurant menu photo decoder handling stylized, cursive, or vertical menus in dim lighting, explaining unfamiliar dishes and flagging hidden culinary allergens in broths, marinades, and oils as structured JSON.
  *(Must support deterministic offline/CI preview fallback when `google-services.json` is absent in untrusted PR CI or device is offline, and live `Firebase.ai.generativeModel("gemini-2.5-flash")` when `google-services.json` is present!)*
- **Multi-Device Cloud Sync (Identity Platform Tenant + Named Firestore DB):**
  - Tenant-scoped `FirebaseAuth`: `FirebaseAuth.getInstance().apply { tenantId = BuildConfig.FIREBASE_TENANT_ID }` + Google Credential Manager sign-in (strictly optional in Settings/Sync — never block cold start!).
  - Named `FirebaseFirestore`: `FirebaseFirestore.getInstance(FirebaseApp.getInstance(), BuildConfig.FIRESTORE_DATABASE_ID)` syncing owner-scoped collections (`users/{uid}/allergen_profiles`, `users/{uid}/saved_menus`, `users/{uid}/chef_cards`) under `/users/{uid}/records/<collection>/items/{docId}`, `/users/{uid}/backups/{docId}`, `/users/{uid}/preferences/{docId}`, and `/users/{uid}/ai_history/{docId}`.

## 5. Required Skills for This App's Dedicated Builder Chat
- `android-design-craft`
- `ui-ux-craft`
- `firebase-ai-logic-basics`
- `firebase-auth-basics`
- `firestore-rules-author`
- `app-security-audit`
- `android-qa-testing`
- `android-release-aso`

## 6. Mandatory Maestro KVM E2E Flows
- `.maestro/01-offline-chef-card-flip.yaml`
- `.maestro/02-menu-ocr-allergen-flag.yaml`
- `.maestro/03-pro-profile-sync-pdf.yaml`
