# MenuAtlas — Decodificador de Pratos e Atlas de Alérgenos

**Decodifique cardápios de restaurantes estrangeiros, identifique alérgenos culinários ocultos e exiba cartões de emergência para chefs no idioma local — 100% offline.**

O MenuAtlas (`com.northfield.menuatlas`) foi desenvolvido pela **Northfield Software LTD** para viajantes internacionais, famílias e clientes com doença celíaca ou alergias alimentares graves. Ao contrário de scanners que bloqueiam alertas críticos de segurança atrás de paywalls, o MenuAtlas mantém todos os 14 alertas de alérgenos principais, detecção de bases ocultas e cartões de chef em 26 idiomas **100% gratuitos e offline**.

## Principais Capacidades

- **Cartão de Alérgenos Nativa Flip-to-Chef em Tela Cheia**: Cartão interativo em Canvas com giro 3D entre o resumo do viajante em inglês e o alerta de cozinha em alto contraste em 26 idiomas (`ja`, `es`, `fr`, `it`, `de`, `pt`, `zh`, `ko`, `th`, `vi`, `hi`, `id`, `tr`, `ar` e mais), com ícones personalizados de prevenção de contaminação cruzada (fritadeira compartilhada, grelha/wok compartilhado, caldos/molhos ocultos, utensílios limpos).
- **Scanner de Cardápio Offline com CameraX + ML Kit**: Escaneie cardápios de papel em escritas latina, japonesa, coreana, chinesa ou devanagari, ou cole texto de pratos para sinalizar 14 alérgenos principais e mais de 45 bases culinárias ocultas (`dashi`/bonito, `roux`/trigo, `satay`/amendoim, `ghee`/laticínios, `molho de peixe`, `molho de ostra`, `tahini`) com reconhecimento determinista de negação (`without`, `sans`, `sin`, `抜き`).
- **Widget de Emergência na Tela Inicial e Atalho**: Abra seu cartão de chef em tela cheia com um toque na tela inicial ou no atalho do inicializador (`Mostrar Cartão do Chef`).
- **MenuAtlas Pro (Atualização opcional via Google Play Billing v8)**:
  - Decodificador fotográfico de cardápios com **Gemini 2.5 Flash** multimodal, explicando métodos de cozimento, perfis de sabor e riscos ocultos sutis em cardápios estilizados ou com pouca luz.
  - **Matriz de Alérgenos de Grupo Combinado** para múltiplos viajantes e perfis de acompanhantes.
  - **Pacote de Cartões PDF para Carteira** imprimíveis e backup CSV higienizado.
  - Sincronização opcional em nuvem criptografada entre múltiplos dispositivos via Google Sign-In e Cloud Firestore.

## Privacidade e Arquitetura Aberta

- Zero anúncios, zero rastreadores de terceiros e zero cadastros obrigatórios.
- O OCR principal, a análise de alérgenos, o banco de dados Room e os livros de frases em 26 idiomas funcionam offline.
- Leia [PRIVACY_POLICY.pt-BR.md](PRIVACY_POLICY.pt-BR.md) para obter detalhes completos.

## Compilar a Partir do Código-Fonte

```bash
./gradlew spotlessCheck detekt lintDebug testDebugUnitTest
./gradlew assembleDebug
```
