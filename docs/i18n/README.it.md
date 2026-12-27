# MenuAtlas — Guida e Traduzione in Italiano

**Decodifica i menu dei ristoranti stranieri, individua gli allergeni culinari nascosti e mostra carte d'emergenza in lingua nativa pronte per lo chef — 100% offline.**

MenuAtlas (`com.northfield.menuatlas`) è sviluppato da **Northfield Software LTD** per viaggiatori internazionali, famiglie e persone con celiachia o gravi allergie alimentari. A differenza di altri scanner che bloccano gli avvisi di sicurezza critici dietro paywall, MenuAtlas mantiene tutti i 14 avvisi sui principali allergeni, il rilevamento delle basi nascoste e le schede chef in 26 lingue **totalmente gratuite e offline**.

## Funzionalità Principali

- **Scheda Allergeni Flip-to-Chef a Schermo Intero**: Scheda interattiva in Compose con rotazione 3D tra il riepilogo in inglese per il viaggiatore e l'avviso cucina ad alto contrasto in 26 lingue (`it`, `ja`, `es`, `fr`, `de`, `pt`, `zh`, `ko`, `th`, `vi`, `hi`, `id`, `tr`, `ar` e altre), complete di icone per la prevenzione della contaminazione crociata (friggitrice condivisa, griglia/wok condivisi, brodi/salse nascosti, utensili puliti).
- **Scanner Menu Offline CameraX + ML Kit Multi-Script**: Scansiona menu cartacei in caratteri latini, giapponesi, coreani, cinesi o devanagari, oppure incolla il testo dei piatti per segnalare 14 allergeni principali e oltre 45 basi culinarie nascoste (`dashi`/bonito, `roux`/grano, `satay`/arachidi, `ghee`/latticini, `salsa di pesce`, `salsa d'ostriche`, `tahini`) con riconoscimento deterministico delle negazioni (`senza`, `sans`, `sin`, `抜き`).
- **Widget d'Emergenza Glance e Collegamento Rapido**: Avvia la tua scheda chef a schermo intero con un solo tocco dalla schermata iniziale o dal launcher (`Mostra scheda chef`).
- **MenuAtlas Pro (Aggiornamento Facoltativo tramite Google Play Billing v8)**:
  - Decodificatore foto menu multimodale **Gemini 2.5 Flash** che spiega metodi di cottura, profili di sapore e rischi nascosti su menu stilizzati o in scarsa illuminazione.
  - **Matrice Allergeni di Gruppo Combinata** per più viaggiatori e profili accompagnatori.
  - **Pacchetto PDF Tascabile per Scheda Allergie** e backup CSV sanitizzato.
  - Sincronizzazione cloud cifrata opzionale tra più dispositivi tramite Google Sign-In & Cloud Firestore.

## Privacy e Architettura Open

- Zero pubblicità, zero tracker pubblicitari di terze parti, nessun obbligo di registrazione.
- OCR principale, analisi allergeni, database Room e frasari in 26 lingue funzionano offline.
- Leggi l'informativa sulla privacy completa in [PRIVACY_POLICY.it.md](PRIVACY_POLICY.it.md).

## Compilazione dal Sorgente

```bash
./gradlew spotlessCheck detekt lintDebug testDebugUnitTest
./gradlew assembleDebug
```
