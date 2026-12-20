# VITALIS

Histórico pessoal de saúde para Android e Wear OS. A proposta reúne medições do Galaxy Watch, acompanhamento de pressão com PressureWatch, exames laboratoriais e diário pessoal em uma linha do tempo pesquisável.

**v0.2.0-A · Minhas fontes** — piloto Android para telefone com Android 14 ou superior. A integração do Galaxy Watch ocorre por meio dos registros que o Samsung Health disponibiliza no Health Connect. A compatibilidade física está em avaliação.

[![Compilação do Android](https://github.com/charlesmmorais/vitalis/actions/workflows/android.yml/badge.svg)](https://github.com/charlesmmorais/vitalis/actions/workflows/android.yml)

## Instalação de teste

1. Com login no GitHub, abra [Android no Actions](https://github.com/charlesmmorais/vitalis/actions/workflows/android.yml). Escolha a execução bem-sucedida da versão desejada e baixe o artefato **VITALIS-Android**. Os artefatos expiram em 14 dias.
2. Extraia o ZIP. Confira o SHA-256 do APK com o arquivo SHA256.txt. No Windows, use `Get-FileHash .\VITALIS-0.2.0-A.apk -Algorithm SHA256`. Use somente uma compilação de origem conferida.
3. Abra o APK no telefone. A assinatura de depuração pode mudar entre execuções. Se o Android indicar conflito de assinatura, remova somente a versão de teste anterior após conferir o pacote `dev.vitalis.personal`. Será preciso conceder novamente o acesso. Não desative as proteções do aparelho.
4. Selecione uma categoria por vez na tela **Minhas fontes**. Confira se o aplicativo de origem tem permissão para compartilhar a categoria. Sincronize o relógio no Samsung Health e toque em **Atualizar**.

### O que esta versão faz

Lê a janela móvel de sete dias em primeiro plano, com paginação, e apresenta número de registros por aplicativo, horário mais recente e estado da permissão. O horário de sono, passos e frequência cardíaca corresponde ao fim do intervalo. Não há comunicação direta com o relógio, gravação em banco, rede ou permissão de escrita. Os registros são relidos ao retornar à tela. Dados de pressão podem não ser compartilhados pelo fabricante.

### Roteiro de validação no aparelho

| Cenário | Resultado esperado |
|---|---|
| Primeiro uso | Categorias sem autorização exibem botão individual |
| Conceder somente passos | Demais categorias continuam sem acesso |
| Categoria sem dados | Estado autorizado sem registros, sem inventar valores |
| Revogar no Health Connect | Ao retornar, a origem revogada não exibe histórico |
| Modo avião | Registros já presentes no Health Connect permanecem acessíveis |
| Relógio desconectado | Último registro permanece datado, sem sugerir conexão em tempo real |
| Retomar após sincronização | Dados novos aparecem quando disponíveis na origem |

Registre apenas versão do sistema, resultado por cenário e falhas técnicas. Não anexe informações de saúde em relatórios públicos.

### Compilar

JDK 17, Gradle 8.11.1 e Android SDK 36 com Build Tools 35.0.0. Configure o SDK no Android Studio ou em ANDROID_HOME. Na raiz, execute `gradle :app:testDebugUnitTest :app:assembleDebug`. O APK fica em `app/build/outputs/apk/debug/app-debug.apk`. O projeto não inclui Gradle Wrapper.

## [Ler a visão de produto e a arquitetura v0.2](docs/VITALIS-v0.2.md)

Os recursos abaixo pertencem ao plano de evolução. O objetivo é responder “o que mudou desde a última consulta?” e permitir que a pessoa confira cada valor no registro original.

- Consultas rápidas no celular e MedGemma 2 E4B offline.
- Sincronização entre dispositivos, backup e análise de lotes na nuvem.
- Revisão de laudos em português e resumo para consulta.
- Comparação de desempenho e usabilidade com as soluções disponíveis no aparelho.

## Próximas validações

Validar as fontes disponíveis no Health Connect em um telefone pareado com Galaxy Watch, testar ausência de dados e importar um laudo sintético. O aplicativo independe da antiga placa óptica de bancada.

## Uso responsável

Projeto de organização pessoal em desenvolvimento. Não se destina a diagnóstico, tratamento ou atendimento de emergência. Use apenas dados sintéticos em exemplos, testes e issues públicas.
