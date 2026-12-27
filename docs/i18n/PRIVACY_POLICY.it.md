# Informativa sulla Privacy — MenuAtlas

**Data di entrata in vigore:** 27 dicembre 2026  
**Sviluppatore:** Northfield Software LTD (Maani Singh)  
**Indirizzo:** 89 Queens Head Road, Birmingham, Regno Unito  
**Contatto:** maanindersinghsidhu@gmail.com  
**URL Online:** https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas

## 1. Funzionamento Offline e Raccolta Dati Minima
MenuAtlas è progettato per funzionare al 100% offline per la sicurezza alimentare di base. I profili allergenici, le analisi dei piatti scansionati e i diari dei ristoranti salvati sono memorizzati localmente sul tuo dispositivo tramite Android Room e DataStore.

- **Nessuna Pubblicità o Tracker di Analytics:** MenuAtlas non contiene SDK pubblicitari di terze parti o tracker comportamentali.
- **Nessun Account Obbligatorio:** Non ti viene mai richiesto di creare un account o effettuare l'accesso per utilizzare le schede chef offline o la scansione dei menu offline.

## 2. Fotocamera e OCR sul Dispositivo
Quando concedi l'autorizzazione `CAMERA`, MenuAtlas utilizza CameraX e il riconoscimento del testo ML Kit sul dispositivo per estrarre il testo dai menu dei ristoranti. I fotogrammi della fotocamera vengono elaborati in memoria e non vengono trasmessi o archiviati su server esterni durante le scansioni offline.

## 3. Funzionalità Pro Facoltative (Gemini AI e Sync Cloud)
- **Decodificatore Menu Gemini 2.5 Flash (Pro):** Solo quando tocchi esplicitamente *Decodifica con Gemini 2.5 Flash*, la foto o il testo del menu selezionato viene inviato in modo sicuro tramite TLS a Firebase AI Logic di Google per restituire spiegazioni dei piatti e avvisi sugli allergeni.
- **Sincronizzazione Cloud Facoltativa:** Solo quando accedi esplicitamente con Google Credential Manager nelle Impostazioni, i tuoi profili allergenici, le scansioni recenti e il diario dei piatti vengono sincronizzati con il tuo account Cloud Firestore privato e isolato (`users/{uid}/records/...`). Puoi uscire o eliminare i tuoi dati sincronizzati in qualsiasi momento.
- **Google Play Billing:** Gli abbonamenti e gli sblocchi a vita sono gestiti direttamente da Google Play. Northfield Software LTD non riceve né memorizza mai i dettagli della tua carta di pagamento.

## 4. Esportazione ed Eliminazione dei Dati
Puoi esportare o importare i tuoi profili tramite backup CSV sanitizzato o eliminare le voci del diario direttamente nell'app. Per richiedere la cancellazione dei record di sincronizzazione cloud opzionali, contatta `maanindersinghsidhu@gmail.com`.

## 5. Disclaimer Medico
MenuAtlas è un ausilio di comunicazione e lettura dei menu. Conferma sempre gli ingredienti direttamente con il personale di cucina del ristorante prima di cenare in caso di allergie gravi o pericolose per la vita.
