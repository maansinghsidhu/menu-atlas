# MenuAtlas — Gericht-Decoder & Atlas für schwere Allergene

**Dekodieren Sie ausländische Restaurantmenüs, erkennen Sie versteckte kulinarische Allergene und zeigen Sie kochbereite Notfallkarten in Landessprache an — 100% offline.**

MenuAtlas (`com.northfield.menuatlas`) wurde von **Northfield Software LTD** für internationale Reisende, Familien und Gäste mit Zöliakie oder schweren Lebensmittelallergien entwickelt. Im Gegensatz zu Scannern, die kritische Sicherheitswarnungen hinter Paywalls verstecken, hält MenuAtlas alle 14 Hauptallergenwarnungen, die Erkennung versteckter Basen und Chefkoch-Karten in 26 Sprachen **100 % kostenlos und offline**.

## Hauptfunktionen

- **Native Flip-to-Chef Vollbild-Allergenkarte**: Interaktive Canvas-Karte mit 3D-Umdrehung zwischen englischer Zusammenfassung und kontrastreicher Küchenwarnung in 26 Sprachen (`ja`, `es`, `fr`, `it`, `de`, `pt`, `zh`, `ko`, `th`, `vi`, `hi`, `id`, `tr`, `ar` u.v.m.), komplett mit benutzerdefinierten Symbolen gegen Kreuzkontamination (geteilte Fritteuse, geteilter Grill/Wok, versteckte Brühen/Saucen, saubere Utensilien).
- **Offline CameraX + ML Kit Menü-Scanner**: Scannen Sie Papiermenüs in lateinischen, japanischen, koreanischen, chinesischen oder Devanagari-Schriften oder fügen Sie Gerichtetext ein, um 14 Hauptallergene und über 45 versteckte kulinarische Basen (`dashi`/Bonito, `roux`/Weizen, `satay`/Erdnuss, `ghee`/Milchprodukte, `Fischsauce`, `Austernsauce`, `Tahini`) mit deterministischer Verneinungserkennung (`without`, `sans`, `sin`, `抜き`) zu markieren.
- **Startbildschirm-Notfall-Widget & App-Verknüpfung**: Starten Sie Ihre Vollbild-Chefkochkarte mit einem Tippen vom Startbildschirm oder Launcher-Shortcut (`Chefkoch-Karte anzeigen`).
- **MenuAtlas Pro (Optionales Upgrade über Google Play Billing v8)**:
  - Multimodaler **Gemini 2.5 Flash** Menü-Foto-Dekodierer zur Erklärung von Garmethoden, Geschmacksprofilen und subtilen versteckten Risiken auf stilisierten oder schlecht beleuchteten Menüs.
  - **Kombinierte Gruppen-Allergenmatrix** für mehrere Reisende und Begleitprofile.
  - Druckbare, geldbörsengerechte **PDF-Reise-Allergenkartenpakete** und bereinigte CSV-Backups.
  - Optionale verschlüsselte Cloud-Synchronisierung über mehrere Geräte hinweg via Google Sign-In & Cloud Firestore.

## Datenschutz & Offene Architektur

- Keine Werbung, keine Werbe-Tracker von Drittanbietern und kein erzwungener Registrierungszwang.
- Kern-OCR, Allergenanalyse, Room-Datenbank und Sprachführer in 26 Sprachen funktionieren offline.
- Lesen Sie [PRIVACY_POLICY.de.md](PRIVACY_POLICY.de.md) für vollständige Details.

## Aus dem Quellcode bauen

```bash
./gradlew spotlessCheck detekt lintDebug testDebugUnitTest
./gradlew assembleDebug
```
