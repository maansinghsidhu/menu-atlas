# Política de Privacidade — MenuAtlas

**Data de Vigência:** 27 de dezembro de 2026  
**Desenvolvedor:** Northfield Software LTD (Maani Singh)  
**Endereço:** 89 Queens Head Road, Birmingham, Reino Unido  
**Contato:** maanindersinghsidhu@gmail.com  
**URL Online:** https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas

## 1. Funcionamento Offline e Coleta Mínima de Dados
O MenuAtlas foi projetado para funcionar 100% offline para garantir a segurança essencial contra alergias alimentares. Perfis de alérgenos, análises de pratos escaneados e diários de restaurantes salvos são armazenados localmente no seu dispositivo usando Android Room e DataStore.

- **Sem Anúncios ou Rastreadores de Análise:** O MenuAtlas não contém SDKs de publicidade de terceiros ou rastreadores de comportamento.
- **Sem Conta Obrigatória:** Você nunca é obrigado a criar uma conta ou fazer login para usar os Cartões de Chef offline ou o scanner de cardápios offline.

## 2. Câmera e OCR no Dispositivo
Quando você concede a permissão de `CÂMERA`, o MenuAtlas usa o CameraX e o reconhecimento de texto ML Kit no dispositivo para extrair texto de cardápios de restaurantes. Os quadros da câmera são processados na memória e não são transmitidos ou armazenados em servidores externos durante escaneamentos offline.

## 3. Recursos Pro Opcionais (Gemini AI e Sincronização em Nuvem)
- **Decodificador de Cardápio Gemini 2.5 Flash (Pro):** Somente quando você toca explicitamente em *Decodificar com Gemini 2.5 Flash*, a foto ou o texto do cardápio selecionado é enviado com segurança por TLS ao Google Firebase AI Logic para retornar explicações de pratos e alertas de alérgenos.
- **Sincronização em Nuvem Opcional:** Somente quando você faz login explicitamente com o Google Credential Manager nas Configurações, seus perfis de alérgenos, escaneamentos recentes e diário de pratos são sincronizados com sua conta privada do Cloud Firestore isolada por locatário (`users/{uid}/records/...`). Você pode sair ou excluir seus dados sincronizados a qualquer momento.
- **Faturamento do Google Play:** Assinaturas e desbloqueios vitalícios são processados diretamente pelo Google Play. A Northfield Software LTD nunca recebe ou armazena os dados do seu cartão de pagamento.

## 4. Exportação e Exclusão de Dados
Você pode exportar ou importar seus perfis por meio de um backup CSV higienizado ou excluir entradas do diário diretamente no aplicativo. Para solicitar a exclusão de registros de sincronização em nuvem opcional, entre em contato com `maanindersinghsidhu@gmail.com`.

## 5. Aviso Médico
O MenuAtlas é um auxílio de comunicação e leitura de cardápios. Confirme sempre os ingredientes diretamente com a equipe da cozinha do restaurante antes de jantar, caso você tenha alergias graves ou fatais.
