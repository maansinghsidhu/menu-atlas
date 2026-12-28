# MenuAtlas — Decodificador de platos y atlas de alérgenos

**Decodifica menús de restaurantes extranjeros, detecta alérgenos culinarios ocultos y muestra tarjetas de emergencia listas para el chef en el idioma local, 100% sin conexión.**

MenuAtlas (`com.northfield.menuatlas`) ha sido desarrollado por **Northfield Software LTD** para viajeros internacionales, familias y comensales con enfermedad celíaca o alergias alimentarias graves. A diferencia de los escáneres que bloquean las alertas críticas de seguridad tras muros de pago, MenuAtlas mantiene las alertas de los 14 alérgenos principales, la detección de bases ocultas y las tarjetas de chef en 26 idiomas **100% gratuitas y sin conexión**.

## Capacidades Principales

- **Tarjeta de Alérgenos Nativa Flip-to-Chef en Pantalla Completa**: Tarjeta interactiva con Canvas y giro 3D entre el resumen del viajero en inglés y la alerta de cocina de alto contraste en 26 idiomas (`ja`, `es`, `fr`, `it`, `de`, `pt`, `zh`, `ko`, `th`, `vi`, `hi`, `id`, `tr`, `ar`, entre otros), completa con iconos personalizados de preparación contra contaminación cruzada (freidora compartida, parrilla/wok compartido, caldos/salsas ocultas, utensilios limpios).
- **Escáner de Menú Offline con CameraX + ML Kit**: Escanea menús de papel en alfabetos latino, japonés, coreano, chino o devanagari, o pega texto de platos para marcar 14 alérgenos principales y más de 45 bases culinarias ocultas (`dashi`/bonito, `roux`/trigo, `satay`/cacahuete, `ghee`/lácteos, `salsa de pescado`, `salsa de ostras`, `tahini`) con reconocimiento determinista de negaciones (`without`, `sans`, `sin`, `抜き`).
- **Widget de Emergencia y Acceso Directo**: Lanza tu tarjeta de chef en pantalla completa con un solo toque desde la pantalla de inicio o el acceso directo del lanzador (`Mostrar tarjeta de chef`).
- **MenuAtlas Pro (Actualización opcional mediante Google Play Billing v8)**:
  - Decodificador fotográfico de menús con **Gemini 2.5 Flash** multimodal que explica métodos de cocción, perfiles de sabor y riesgos ocultos sutiles en menús estilizados o con poca luz.
  - **Matriz de Alérgenos de Grupo Combinado** para múltiples viajeros y perfiles de acompañantes.
  - **Paquete de tarjetas PDF de viaje** tamaño billetera imprimibles y copia de seguridad CSV desinfectada.
  - Sincronización cifrada opcional en la nube entre múltiples dispositivos mediante Google Sign-In y Cloud Firestore.

## Privacidad y Arquitectura Abierta

- Cero anuncios, cero rastreadores publicitarios de terceros y cero muros de registro obligatorios.
- El OCR principal, el análisis de alérgenos, la base de datos Room y los frasearios en 26 idiomas funcionan sin conexión.
- Lee [PRIVACY_POLICY.es.md](PRIVACY_POLICY.es.md) para más detalles.

## Compilación desde el Código Fuente

```bash
./gradlew spotlessCheck detekt lintDebug testDebugUnitTest
./gradlew assembleDebug
```
