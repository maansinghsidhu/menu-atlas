# Política de Privacidad — MenuAtlas

**Fecha de vigencia:** 27 de diciembre de 2026  
**Desarrollador:** Northfield Software LTD (Maani Singh)  
**Dirección:** 89 Queens Head Road, Birmingham, Reino Unido  
**Contacto:** maanindersinghsidhu@gmail.com  
**URL en línea:** https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas

## 1. Funcionamiento sin conexión y mínima recopilación de datos
MenuAtlas está diseñado para funcionar 100% sin conexión para garantizar la seguridad esencial contra alergias alimentarias. Los perfiles de alérgenos, los análisis de platos escaneados y los diarios de restaurantes guardados se almacenan localmente en tu dispositivo utilizando Android Room y DataStore.

- **Sin anuncios ni rastreadores de análisis:** MenuAtlas no contiene SDKs de publicidad de terceros ni rastreadores de comportamiento.
- **Sin cuenta obligatoria:** Nunca se te exige crear una cuenta ni iniciar sesión para utilizar tarjetas de chef sin conexión o el escaneo de menús sin conexión.

## 2. Cámara y OCR en el dispositivo
Cuando otorgas el permiso de `CÁMARA`, MenuAtlas utiliza CameraX y el reconocimiento de texto ML Kit en el dispositivo para extraer texto de los menús de los restaurantes. Los fotogramas de la cámara se procesan en la memoria y no se transmiten ni almacenan en servidores externos durante los escaneos sin conexión.

## 3. Funciones Pro Opcionales (Gemini AI y Sincronización en la Nube)
- **Decodificador de menús Gemini 2.5 Flash (Pro):** Solo cuando tocas explícitamente *Decodificar con Gemini 2.5 Flash*, la foto o texto del menú seleccionado se envía de forma segura a través de TLS a Google Firebase AI Logic para devolver explicaciones de platos y alertas de alérgenos.
- **Sincronización en la nube opcional:** Solo cuando inicias sesión explícitamente con Google Credential Manager en los Ajustes, tus perfiles de alérgenos, escaneos recientes y diario de platos se sincronizan con tu cuenta privada de Cloud Firestore aislada por inquilino (`users/{uid}/records/...`). Puedes cerrar sesión o eliminar tus datos sincronizados en cualquier momento.
- **Facturación de Google Play:** Las suscripciones y desbloqueos vitalicios son procesados directamente por Google Play. Northfield Software LTD nunca recibe ni almacena los datos de tu tarjeta de pago.

## 4. Exportación y eliminación de datos
Puedes exportar o importar tus perfiles mediante una copia de seguridad CSV desinfectada o eliminar entradas del diario directamente en la aplicación. Para solicitar la eliminación de los registros de sincronización opcional en la nube, contacta a `maanindersinghsidhu@gmail.com`.

## 5. Aviso médico
MenuAtlas es una ayuda de comunicación y lectura de menús asistida. Confirma siempre los ingredientes directamente con el personal de la cocina del restaurante antes de cenar si tienes alergias graves o potencialmente mortales.
