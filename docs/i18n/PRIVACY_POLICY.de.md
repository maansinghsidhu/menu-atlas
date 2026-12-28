# Datenschutzrichtlinie — MenuAtlas

**Gültig ab:** 27. Dezember 2026  
**Entwickler:** Northfield Software LTD (Maani Singh)  
**Anschrift:** 89 Queens Head Road, Birmingham, UK  
**Kontakt:** maanindersinghsidhu@gmail.com  
**Online-URL:** https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas

## 1. Offline-First & Minimale Datenerhebung
MenuAtlas ist so konzipiert, dass es für die grundlegende Lebensmittelsicherheit zu 100 % offline funktioniert. Allergenprofile, gescannte Gerichtsanalysen und gespeicherte Restaurantjournale werden lokal auf Ihrem Gerät mithilfe von Android Room und DataStore gespeichert.

- **Keine Werbung oder Analyse-Tracker:** MenuAtlas enthält keine Werbe-SDKs von Drittanbietern oder Verhaltens-Tracker.
- **Kein Zwangskonto:** Sie müssen niemals ein Konto erstellen oder sich anmelden, um Offline-Chefkoch-Karten oder das Offline-Menütkannieren zu nutzen.

## 2. Kamera & On-Device-OCR
Wenn Sie die `KAMERA`-Berechtigung erteilen, verwendet MenuAtlas CameraX und On-Device-ML-Kit-Texterkennung, um Text aus Restaurantmenüs zu extrahieren. Kamerabilder werden im Speicher verarbeitet und bei Offline-Scans weder an externe Server übertragen noch dort gespeichert.

## 3. Optionale Pro-Funktionen (Gemini AI & Cloud-Sync)
- **Gemini 2.5 Flash Menü-Dekodierer (Pro):** Nur wenn Sie ausdrücklich auf *Mit Gemini 2.5 Flash dekodieren* tippen, wird das ausgewählte Menüfoto oder der Text sicher über TLS an Google Firebase AI Logic gesendet, um Gerichterklärungen und Allergenwarnungen zurückzugeben.
- **Optionale Cloud-Synchronisierung:** Nur wenn Sie sich in den Einstellungen ausdrücklich mit dem Google Credential Manager anmelden, werden Ihre Allergenprofile, letzten Scans und Ihr Gerichtsjournal mit Ihrem privaten, mandantenisolierten Cloud Firestore-Konto (`users/{uid}/records/...`) synchronisiert. Sie können sich jederzeit abmelden oder Ihre synchronisierten Daten löschen.
- **Google Play Billing:** Abonnements und lebenslange Freischaltungen werden direkt von Google Play verarbeitet. Northfield Software LTD empfängt oder speichert niemals Ihre Zahlungskartendaten.

## 4. Datenexport & -löschung
Sie können Ihre Profile über ein bereinigtes CSV-Backup exportieren oder importieren oder Journaleinträge direkt in der App löschen. Um die Löschung optionaler Cloud-Sync-Datensätze zu beantragen, wenden Sie sich an `maanindersinghsidhu@gmail.com`.

## 5. Medizinischer Haftungsausschluss
MenuAtlas ist eine Hilfshilfe für Kommunikation und Menülesen. Bestätigen Sie Inhaltsstoffe bei schweren oder lebensbedrohlichen Allergien vor dem Essen immer direkt mit dem Küchenpersonal des Restaurants.
