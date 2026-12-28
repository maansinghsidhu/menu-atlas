# MenuAtlas — Décodeur de plats & Atlas des allergènes graves

**Décodez les menus de restaurants étrangers, repérez les allergènes cachés et affichez des cartes d'urgence pour les chefs dans la langue locale — 100% hors-ligne.**

MenuAtlas (`com.northfield.menuatlas`) est conçu par **Northfield Software LTD** pour les voyageurs internationaux, les familles et les convives souffrant de la maladie cœliaque ou d'allergies alimentaires graves. Contrairement aux scanners qui bloquent les alertes de sécurité derrière des paywalls, MenuAtlas garde les 14 alertes d'allergènes majeurs, la détection des bases cachées et les cartes de chef en 26 langues **100 % gratuites et hors-ligne**.

## Fonctionnalités Clés

- **Carte d'allergènes native Flip-to-Chef en plein écran** : Carte interactive en Canvas avec bascule 3D entre le résumé voyageur en anglais et l'alerte cuisine à haut contraste en 26 langues (`ja`, `es`, `fr`, `it`, `de`, `pt`, `zh`, `ko`, `th`, `vi`, `hi`, `id`, `tr`, `ar`, etc.), avec des icônes de préparation contre la contamination croisée (friteuse partagée, gril/wok partagé, bouillons/sauces cachés, ustensiles propres).
- **Scanner de menu hors-ligne CameraX + ML Kit** : Scannez des menus papier en écritures latine, japonaise, coréenne, chinoise ou devanagari, ou collez du texte pour signaler 14 allergènes majeurs et plus de 45 bases culinaires cachées (`dashi`/bonito, `roux`/blé, `satay`/arachide, `ghee`/laitier, `sauce poisson`, `sauce huître`, `tahini`) avec reconnaissance déterministe des négations (`without`, `sans`, `sin`, `抜き`).
- **Widget d'urgence et raccourci d'application** : Lancez votre carte de chef en plein écran en un geste depuis l'écran d'accueil ou le raccourci (`Afficher la carte du chef`).
- **MenuAtlas Pro (Mise à niveau optionnelle via Google Play Billing v8)** :
  - Décodeur photo de menu multimodal **Gemini 2.5 Flash** expliquant les méthodes de cuisson, les profils de saveur et les risques cachés subtils sur les menus stylisés ou sombres.
  - **Matrice d'allergènes de groupe combinée** pour plusieurs voyageurs et profils d'accompagnants.
  - **Pack de cartes PDF portefeuille imprimables** et sauvegarde CSV nettoyée.
  - Synchronisation cloud chiffrée optionnelle entre plusieurs appareils via Google Sign-In & Cloud Firestore.

## Confidentialité & Architecture Ouverte

- Zéro publicité, zéro traqueur tiers et zéro inscription obligatoire.
- Le moteur OCR principal, l'analyse d'allergènes, la base de données Room et les lexiques en 26 langues fonctionnent hors-ligne.
- Lisez [PRIVACY_POLICY.fr.md](PRIVACY_POLICY.fr.md) pour plus de détails.

## Compiler depuis le code source

```bash
./gradlew spotlessCheck detekt lintDebug testDebugUnitTest
./gradlew assembleDebug
```
