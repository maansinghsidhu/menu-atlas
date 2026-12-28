# Privacy Policy — MenuAtlas

**Effective Date:** December 27, 2026  
**Developer:** Northfield Software LTD (Maani Singh)  
**Address:** 89 Queens Head Road, Birmingham, UK  
**Contact:** maanindersinghsidhu@gmail.com  
**Online URL:** https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas

## 1. Offline-First & Minimal Data Collection
MenuAtlas is engineered to work 100% offline for core food allergy safety. Allergen profiles, scanned dish analyses, and saved restaurant journals are stored locally on your device using Android Room and DataStore.

- **No Advertising or Analytics Trackers:** MenuAtlas contains zero third-party advertising SDKs or behavioral trackers.
- **No Forced Account:** You are never required to create an account or sign in to use offline Chef Cards or offline menu scanning.

## 2. Camera & On-Device OCR
When you grant `CAMERA` permission, MenuAtlas uses CameraX and on-device ML Kit text recognition to extract text from restaurant menus. Camera frames are processed in memory and are not transmitted or stored on external servers during offline scans.

## 3. Optional Pro Features (Gemini AI & Cloud Sync)
- **Gemini 2.5 Flash Menu Decoder (Pro):** Only when you explicitly tap *Decode with Gemini 2.5 Flash* is the selected menu photo or text sent securely over TLS to Google Firebase AI Logic to return dish explanations and allergen flags.
- **Optional Cloud Sync:** Only when you explicitly sign in with Google Credential Manager in Settings are your allergen profiles, recent scans, and dish journal synced to your private, tenant-isolated Cloud Firestore account (`users/{uid}/records/...`). You may sign out or delete your synced data at any time.
- **Google Play Billing:** Subscriptions and lifetime unlocks are processed directly by Google Play. Northfield Software LTD never receives or stores your payment card details.

## 4. Data Export & Deletion
You can export or import your profiles via sanitized CSV backup or delete journal entries directly in the app. To request deletion of optional cloud sync records, contact `maanindersinghsidhu@gmail.com`.

## 5. Medical Disclaimer
MenuAtlas is an assistive communication and menu-reading aid. Always confirm ingredients directly with restaurant kitchen staff before dining if you have severe or life-threatening allergies.
