# Politique de confidentialité — MenuAtlas

**Date d'entrée en vigueur :** 27 décembre 2026  
**Développeur :** Northfield Software LTD (Maani Singh)  
**Adresse :** 89 Queens Head Road, Birmingham, Royaume-Uni  
**Contact :** maanindersinghsidhu@gmail.com  
**URL en ligne :** https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas

## 1. Fonctionnement hors-ligne et collecte minimale de données
MenuAtlas est conçu pour fonctionner à 100 % hors-ligne pour la sécurité alimentaire. Les profils d'allergènes, les analyses de plats et les journaux de restaurants sont stockés localement sur votre appareil à l'aide d'Android Room et DataStore.

- **Pas de publicité ni de traqueurs analytiques :** MenuAtlas ne contient aucun SDK publicitaire tiers ni traqueur comportemental.
- **Pas de compte obligatoire :** Vous n'êtes jamais obligé de créer un compte ou de vous connecter pour utiliser les cartes de chef ou le scanner de menu hors-ligne.

## 2. Appareil photo et OCR sur l'appareil
Lorsque vous accordez l'autorisation de la `CAMÉRA`, MenuAtlas utilise CameraX et la reconnaissance de texte ML Kit sur l'appareil pour extraire le texte des menus. Les images de la caméra sont traitées en mémoire et ne sont ni transmises ni stockées sur des serveurs externes lors des scans hors-ligne.

## 3. Fonctionnalités Pro optionnelles (IA Gemini & Synchronisation Cloud)
- **Décodeur de menu Gemini 2.5 Flash (Pro) :** Uniquement lorsque vous appuyez explicitement sur *Décoder avec Gemini 2.5 Flash*, la photo ou le texte du menu sélectionné est envoyé en toute sécurité via TLS à Google Firebase AI Logic pour renvoyer des explications et des alertes d'allergènes.
- **Synchronisation cloud optionnelle :** Uniquement lorsque vous vous connectez explicitement avec Google Credential Manager dans les paramètres, vos profils d'allergènes, vos scans récents et votre journal sont synchronisés avec votre compte Cloud Firestore privé et isolé (`users/{uid}/records/...`). Vous pouvez vous déconnecter ou supprimer vos données synchronisées à tout moment.
- **Facturation Google Play :** Les abonnements et déblocages à vie sont traités directement par Google Play. Northfield Software LTD ne reçoit ni ne stocke jamais les détails de votre carte de paiement.

## 4. Exportation et suppression des données
Vous pouvez exporter ou importer vos profils via une sauvegarde CSV nettoyée ou supprimer des entrées de journal directement dans l'application. Pour demander la suppression des données de synchronisation cloud, contactez `maanindersinghsidhu@gmail.com`.

## 5. Avertissement médical
MenuAtlas est une aide à la communication et à la lecture de menus. Confirmez toujours les ingrédients directement auprès du personnel de cuisine du restaurant si vous souffrez d'allergies graves ou potentiellement mortelles.
