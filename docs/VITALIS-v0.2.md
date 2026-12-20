# VITALIS v0.2

**Visão de produto e arquitetura técnica · Android e Wear OS · 20 de dezembro de 2026**

Proposta para desenvolvimento. Os exemplos são fictícios. Ainda não há aplicativo validado, medições de desempenho ou evidência de superioridade sobre outros produtos.

> **Pergunta central**  
> O que mudou na minha saúde desde a última consulta, em quais registros posso conferir isso e o que ainda falta saber?

## 01 · Um histórico que acompanha a pessoa

O VITALIS organiza anos de exames, sinais do relógio, medições domésticas e relatos da pessoa em uma linha do tempo privada e sincronizável. A unidade de organização é o acontecimento. Uma consulta reúne o que a motivou, os documentos apresentados, as orientações registradas pelo usuário e os exames posteriores. Trocar de relógio não deve apagar o histórico nem esconder uma mudança de método.

A versão 0.2 inaugura o aplicativo pessoal. A placa óptica VITALIS v0.1.3 é um projeto anterior de bancada, com AFE4490 e interface para ESP32-S3. Ela continua separada, restrita a carga artificial, sem uso em pessoas e sem alimentar o histórico. A numeração do software evoluirá independentemente da placa.

**Primeira entrega.** Um adulto, um perfil, um telefone Android e, opcionalmente, um Galaxy Watch. O modo híbrido é recomendado. O histórico local também funciona sem conta, servidor, relógio ou modelo instalado. Português do Brasil é o idioma inicial. O usuário escolhe o que importar e pode corrigir ou excluir dados. O aplicativo não realiza triagem, prescrição, diagnóstico ou vigilância de emergência.

### Uma consulta em três minutos

1. A pessoa abre **Desde a última consulta** e escolhe a data inicial ou um evento da agenda interna.
2. O celular mostra exames novos, alterações registradas de medicamentos, sintomas anotados e cobertura das medições. A pessoa abre um valor e vê a página original.
3. Ela pergunta “Em quais semanas registrei menos sono e como estava minha atividade?”. O aplicativo mostra as semanas com dados comparáveis e separa os períodos sem uso do relógio.
4. Ela seleciona os itens que quer discutir, acrescenta perguntas e revisa um resumo de uma página antes de exportar. O arquivo inclui período, fontes e limitações. O envio é uma ação separada.

### Onde queremos superar Samsung e Google

Samsung Health já documenta recursos de registros médicos em determinados mercados. O Google também anunciou integração de dados médicos e acompanhamento personalizado no Fitbit. A disponibilidade depende de região, aparelho e conta. A vantagem pretendida precisa ser demonstrada no Brasil, com as mesmas tarefas e os mesmos dados sintéticos.

| Tarefa | Diferencial proposto | Como avaliar |
|---|---|---|
| Conferir um resultado antigo | Abrir o trecho do laudo a partir do gráfico | Até dois toques a partir do ponto |
| Entender uma mudança | Exibir cobertura, método e troca de aparelho | Identificar lacuna ou troca em 9 de 10 cenários |
| Preparar consulta | Cruzar diário, pressão, sono e exames em português | Resumo revisado em até três minutos |
| Trabalhar sem rede | Perguntas e busca nos arquivos locais | Executar roteiro completo em modo avião |
| Trocar de telefone | Restaurar documentos e vínculos entre eventos | Recuperar todos os itens confirmados do conjunto de teste |

Comparar com Samsung Health e a experiência Google disponível no aparelho. Documentar versão, região, plano e permissões. Alternar a ordem dos aplicativos com pelo menos dez participantes em um piloto. Medir conclusão sem ajuda, tempo mediano, erros e confiança na fonte. Registrar recurso indisponível separadamente. Só reivindicar vantagem na tarefa medida se houver menos erros ou menor tempo, sem perda de exatidão.

## 02 · Experiência no celular e no pulso

**Hoje** responde primeiro ao que exige atenção do usuário. Exibe hora da última atualização, pendências de confirmação, lembretes e até três tendências escolhidas. A tela nunca resume a saúde inteira em uma nota. Um dia sem dados aparece como lacuna.

**Histórico** permite navegar por dia, semana, ano ou episódio. Filtros por fonte e tipo distinguem medições, relatos e documentos. O toque em “como foi calculado?” revela registros incluídos, exclusões e fórmula.

**Exames** agrupa laudos por coleta e por analito. Mostra original e extração lado a lado, inclusive no modo de revisão em tela pequena. Permite pesquisar nome popular, sigla e laboratório. Um laudo de imagem entra como documento textual, sem interpretação automática da imagem.

**Perguntar** oferece perguntas prontas e texto livre. A resposta tem período, resultado, cobertura e fontes tocáveis. Sem modelo, filtros e perguntas predefinidas continuam disponíveis.

**Consulta** monta um resumo com seleção explícita de itens e prévia. **Privacidade**, acessível pelo perfil, mostra fontes, permissões, cópias locais, tamanho ocupado, última sincronização e opção de apagar.

**Relógio** prioriza ações curtas. Adiar lembrete, abrir o fluxo oficial de pressão, marcar um sintoma ou registrar que uma atividade começou. Uma confirmação tátil distingue “salvo no relógio” de “recebido pelo celular”. O mostrador e as notificações ocultam valores sensíveis por padrão. Fonte ampliada, TalkBack, alto contraste e rótulos textuais acompanham todos os estados.

## 03 · Fontes e limites de integração

| Origem | Dados desejados | Caminho e alternativa |
|---|---|---|
| Galaxy Watch | Sono, frequência cardíaca, passos, exercícios, SpO₂ e demais métricas disponíveis | Samsung Health no telefone → Health Connect. Listar o que de fato chegou por tipo |
| PressureWatch | Lembretes, registro declarado de calibração e acesso à medição oficial | Reaproveitar regras do protótipo. Ler pressão pelo Health Connect ou permitir digitação identificada |
| Celular | Atividade registrada, fotos de documentos, arquivos e diário | Health Connect, seletor de arquivos e câmera sob demanda. Sem varredura da galeria |
| Dispositivos domésticos | Peso, pressão de braço, glicose ou temperatura | Aplicativo de origem autorizado ou registro manual com aparelho, unidade e horário |
| Laboratórios | PDF textual, foto, PDF digitalizado, CSV e registros estruturados | Importação local e confirmação. FHIR quando compatível |
| Histórico pessoal | Alergias, condições informadas, vacinas, cirurgias, internações, consultas e antecedentes familiares | Registro declarado ou vinculado a documento. Evitar identificar parentes |
| Rotina | Medicamentos, dose informada, tomada relatada, dor, humor, alimentação, hidratação, cafeína e álcool | Diário opcional. Diferenciar prescrição, lembrete e ingestão relatada |

**Ordem de entrega.** Pressão, sono, passos, frequência cardíaca, diário e PDF entram primeiro. As demais categorias são extensões do mesmo modelo de eventos. ECG bruto, PPG, estágios de sono, variabilidade cardíaca e temperatura da pele exigem verificação individual. Temperatura da pele e corporal terão séries distintas. Não inferir estado emocional pelo uso do telefone. Localização, contatos, mensagens e microfone contínuo ficam desativados.

### O que já existe no PressureWatch

O protótipo 0.1 em Kotlin possui módulos `core`, `wear` e `phone`. O relógio agenda lembretes aproximados às 07h e 21h e registra a data de calibração informada pelo usuário. O aviso de 28 dias não consulta o estado oficial. A tentativa de abrir o Samsung Health Monitor depende da atividade pública disponível. Cabe ao usuário iniciar a medição.

O telefone consulta `BloodPressureRecord` em uma janela de 29 dias, somente para leitura. Não há persistência de medições nem sincronização própria com o relógio nessa versão. A compatibilidade física continua pendente. Na migração, preservar as regras de horário e testar fuso, reinício e atualização. Oferecer importação explícita das preferências se houver troca de pacote. Não ativar dois agendadores ao mesmo tempo.

### Verificar antes de prometer

Na tela **Fontes**, mostrar por categoria “indisponível”, “sem permissão”, “autorizada sem registros”, “atualizada” ou “atrasada”. Distinguir horário da medição, horário de chegada e última leitura bem-sucedida. Uma permissão concedida não garante que o fabricante publicou registros. Nunca simular toques, ler telas privadas ou deduzir pressão a partir do pulso.

Para históricos extensos, verificar suporte à leitura adicional de histórico e pedi-la separadamente. A janela padrão para dados de outros aplicativos começa até 30 dias antes da primeira autorização. Leitura em segundo plano também depende de recurso e permissão próprios. Oferecer atualização manual e importação documental quando houver restrições.

## 04 · Arquitetura híbrida

Adotar um aplicativo Kotlin modular, com Jetpack Compose, Room sobre SQLite criptografado, corrotinas, Flow e WorkManager. O celular mantém uma réplica operacional completa dos registros estruturados. A nuvem coordena versões entre dispositivos vinculados. O relógio mantém uma fila pequena de eventos próprios. O modelo recebe apenas um recorte da consulta. Nenhum processo de coleta depende de inferência.

```mermaid
flowchart TD
  W[Galaxy Watch] --> S[Samsung Health]
  S --> H[Health Connect]
  H --> I[Importação]
  P[PressureWatch] --> Q[Fila de eventos]
  Q --> I
  D[Laudos e diário] --> R[Revisão]
  R --> I
  I --> V[Cofre local]
  V <--> B[Sincronização e backup]
  B --> X[Processamento remoto opcional]
  V --> M[Consultas e cálculos]
  M --> T[Histórico e resumo]
  X --> C[Verificação das fontes]
  M --> G[MedGemma local]
  G --> C
  C --> T
```

| Módulo proposto | Responsabilidade | Restrição |
|---|---|---|
| `app-phone` e `app-wear` | Interfaces e estado das telas | Sem SQL nas telas |
| `core-domain` | Eventos, unidades, períodos e regras | Kotlin puro, testável sem Android |
| `source-health` | Permissões, paginação e alterações | Somente leitura no início |
| `pressure-core` e `wear-link` | Lembretes e entrega de eventos | Sem controlar medição do fabricante |
| `documents` | PDF, OCR local, CSV e validação | Entradas não confiáveis |
| `vault` | Persistência, índices, auditoria e migrações | Acesso por repositórios tipados |
| `analytics` | Agregações, cobertura e comparabilidade | Resultados determinísticos |
| `assistant` | LiteRT-LM, seleção de evidências e resposta | Sem acesso direto ao banco ou à rede |
| `export` | Resumo PDF, CSV e backup | Prévia e autorização explícita |

### Sincronização e reconciliação

1. Capturar um token de alterações por tipo antes da carga inicial. Paginar o intervalo autorizado. Gravar cada lote e seu progresso na mesma transação.
2. Aplicar inserções, revisões e exclusões desde o token. Só avançar o cursor após a gravação. Em falha, repetir o lote sem duplicar dados.
3. Se o token expirar, reler a janela permitida e reconciliar identificadores. Marcar o período inacessível como não verificado. Não interpretar falta de permissão como exclusão.
4. Remover do uso os itens apagados na origem sincronizada, invalidar resumos e recalcular índices. Manter documentos independentes importados pelo titular. Ao revogar acesso, parar a leitura, ocultar a cópia e oferecer exclusão local.
5. Para eventos próprios do relógio, experimentar Wear OS Data Layer com mesma identidade de aplicativo e assinatura em ambas as pontas. Enviar UUID, versão e horário com fuso. Confirmar após gravação e remover da fila após recibo. Se o vínculo falhar, preservar a anotação local e exibir pendência.

**Continuidade.** Usar a Data Layer tanto por Bluetooth quanto pela nuvem, conforme a conexão disponível. Em perda de rede, manter os eventos em fila e os lembretes no relógio. As políticas de sincronização de Samsung, Google e outros aplicativos continuam externas. O modo avião cobre os dados já presentes no telefone.

## 05 · Modelo de dados e histórico

Cada evento possui um identificador interno estável e versões. Separar o instante clínico da importação. Quando só existe a data, guardar precisão de dia. Nunca inventar meia-noite ou fuso. Para sono que atravessa a noite, mostrar a sessão inteira e atribuir a noite ao dia do despertar na análise diária.

| Entidade | Campos essenciais |
|---|---|
| Perfil e fonte | ID local, preferências, origem, dispositivo, escopo autorizado, cursor, última atualização |
| Evento | ID, perfil, categoria, início, fim, fuso, precisão, origem, ID externo, revisão e estado |
| Observação | Código, componente, valor original, comparador, unidade original, valor normalizado, método, amostra e intervalo do laudo |
| Documento | Hash, versão, tipo, emissor, coleta, emissão, arquivo protegido, página e região do trecho |
| Episódio | Motivo informado, intervalo, vínculos a eventos, perguntas e notas |
| Medicamento | Nome informado, apresentação, dose registrada, início, fim e eventos de tomada separados |
| Evidência | Consulta, IDs e versões de entrada, regra de cálculo, cobertura, versão do modelo e estado de validade |

Exemplo sintético de pressão com componentes indivisíveis, registrado manualmente.

```json
{
  "id": "obs-demo-12",
  "profile": "demo",
  "type": "blood_pressure",
  "observedAt": "2026-11-02T07:10:00-03:00",
  "origin": "manual",
  "deviceClass": "upper_arm",
  "components": {"systolic": 124, "diastolic": 78},
  "unit": "mm[Hg]",
  "status": "confirmed",
  "revision": 1
}
```

Usar chave única por perfil, conector, origem e ID externo. Reimportação do mesmo arquivo usa hash. Sem ID confiável, aproximar candidatos por instante, tipo, aparelho e valor para revisão. Duas leituras idênticas podem ser reais. Não fundi-las automaticamente. Não somar os passos do telefone e do relógio quando cobrem o mesmo período. Preferir agregação deduplicada da plataforma quando aplicável ou uma fonte selecionada por período.

Na interoperabilidade, mapear resultados para FHIR Observation, laudos para DiagnosticReport e referências de arquivo para DocumentReference no intercâmbio próprio. Verificar separadamente os tipos e versões aceitos pelo Health Connect Medical Records. Usar LOINC quando o mapeamento for inequívoco e UCUM para unidades compatíveis. Preservar o texto original em todos os casos.

## 06 · Exames brasileiros e revisão

**Entrada.** O usuário seleciona um arquivo. Validar conteúdo, formato e limites antes de abrir. Para o piloto, limitar a 25 MB e 50 páginas, processadas uma por vez. Extrair a camada de texto quando aproveitável. Em páginas digitalizadas, usar OCR com modelo instalado localmente. Se o PDF estiver protegido, solicitar abertura local sem guardar a senha.

**Reconhecimento.** Separar identidade, laboratório, data da coleta, emissão, resultado atual, histórico impresso e referência. Detectar vírgula decimal, milhares, sinais de desigualdade e notas de método. Se o titular divergir, isolar o documento até revisão. Um arquivo com vários pacientes não entra automaticamente no perfil.

**Revisão.** Cada campo aponta para página e retângulo do original. O usuário confirma valor, unidade, data e analito. Campos incertos ficam pendentes e fora de gráficos, cálculos e respostas. Uma correção invalida resultados derivados. “Confirmado” significa transcrição conferida, sem atestar validade médica.

| Entrada fictícia | Comportamento obrigatório |
|---|---|
| Glicose 98 mg/dL com coluna anterior 102 | Importar 98 na coleta atual. Não criar outra coleta sem data confirmada |
| Resultado menor que 0,10 | Preservar o limite e o operador. Excluir de médias simples |
| Lp(a) em mg/dL e em nmol/L | Mostrar séries separadas, sem fator universal de conversão |
| Hemoglobina e hemoglobina glicada | Exigir conceitos separados, mesmo havendo abreviações parecidas |
| Laudo retificado | Vincular à versão anterior, destacar a vigente e recalcular a tendência |

**Teste de aceite.** Preparar 30 laudos sintéticos em pelo menos cinco formatos, incluindo digitalizações inclinadas e colunas repetidas. Medir acerto exato por campo antes da edição, tempo de revisão e erros após confirmação. Bloquear a entrega se um resultado pendente entrar em um resumo ou se houver mistura de titulares.

## 07 · Nuvem, eficiência e continuidade

**Decisão de produto.** Usar o caminho mais rápido que preserve a qualidade e as permissões escolhidas. Uma consulta simples vai ao índice local, mesmo com excelente conexão. Um conjunto de laudos digitalizados pode ir para processamento paralelo na nuvem. A aplicação abre imediatamente com a última versão disponível e informa quando recebeu mudanças.

### Serviços propostos

Começar com uma API modular em Rust, Axum e PostgreSQL, armazenamento de objetos compatível com S3 e fila persistente de trabalhos. Um processo separado executa OCR e inferência, com GPU sob demanda. Usar login por provedor compatível com OpenID Connect e fluxo de autorização com PKCE. Serviços gerenciados são aceitáveis. Evitar um cluster dedicado antes de medir volume, preço e latência.

| Trabalho | Caminho preferencial | Em caso de falha |
|---|---|---|
| Registrar e consultar | Gravação imediata no telefone, sincronização assíncrona | Fila persistente com estado visível |
| Arquivar PDFs | Enviar apenas objetos novos, por partes retomáveis | Continuar do último bloco confirmado |
| Extrair muitas páginas | Distribuir páginas entre trabalhadores remotos autorizados | Processar localmente por página ou retomar depois |
| Pergunta sobre uma série | SQL parametrizado e agregados locais | Reconstruir o agregado em segundo plano |
| Síntese extensa | Comparar tempo previsto do E4B com fila, transmissão e modelo 26B no servidor | Resumo local por seções, com fontes |
| Novo celular | Restaurar índices e eventos recentes primeiro | Buscar originais sob demanda e permitir fixar offline |

**Escolha de rota.** Estimar o tempo remoto somando envio, fila, processamento e retorno. Comparar com a mediana recente local por tipo e tamanho de tarefa. Considerar memória disponível, temperatura, bateria, custo por página e qualidade medida em português. No primeiro uso, tomar tempos de uma tarefa sintética. Evitar alternância por pequenas oscilações. Se a rota remota falhar, cancelar a tarefa anterior pelo ID e aceitar somente uma resposta para a revisão corrente.

### Contrato mínimo entre telefone e servidor

- `POST /v1/sync/push` recebe lote com ID de operação, dispositivo, entidade, revisão base e alteração. Repetição do mesmo ID devolve o recibo original.
- `GET /v1/sync/pull?cursor=…` entrega alterações ordenadas e exclusões, com próximo cursor opaco por conta. Persistir lote e cursor juntos.
- `POST /v1/objects` inicia envio retomável. Verificar integridade antes de referenciar o arquivo. Não deduplicar entre contas.
- `POST /v1/jobs` recebe a tarefa, versões e conjunto mínimo de evidências. `GET /v1/jobs/{id}` informa estado e resultado. Rejeitar resultados de fontes alteradas ou apagadas.
- `DELETE /v1/profile` inicia exclusão propagada, invalida sessões e retorna recibo com prazo de expiração das cópias de segurança.

Usar uma tabela de saída transacional no telefone. Tentar novamente com espera progressiva e variação aleatória. Mudanças independentes são combinadas. Edições concorrentes do mesmo valor clínico conservam as duas versões para conferência. Exclusão prevalece sobre reenvio antigo. Dispositivo com cursor anterior à retenção das exclusões precisa reconstruir a réplica antes de enviar alterações pendentes.

**Backup não substitui sincronização.** Criar instantâneos versionados, cifrados no cliente, com manifesto e chave recuperável fora do telefone. Proposta inicial de retenção de 30 dias, configurável conforme política de serviço. Ensaiar restauração após perda total, exclusão acidental e troca de aparelho. A restauração não ressuscita itens apagados de forma definitiva.

**Processamento na nuvem.** Configurar uma vez as preferências de sincronização, backup e análise remota, sem interromper cada consulta. O servidor de backup recebe conteúdo cifrado. Para análise remota, gerar outro pacote legível pelo trabalhador autorizado, limitado ao necessário, com expiração e sem uso para treinamento. Remover identificadores desnecessários e metadados de fotos. Não prometer sigilo ponta a ponta durante processamento remoto em texto claro. Medir custo por mil eventos, laudo e resumo antes de escolher provedor.

## 08 · MedGemma 2 e respostas verificáveis

No Android, usar MedGemma 2 E4B de 4 bits em LiteRT-LM. A documentação estima 4 a 5 GB de RAM ativa e indica aparelhos de memória compartilhada com 12 GB ou mais. Isso orienta o protótipo, sem garantir desempenho. No servidor, avaliar MedGemma 2 26B MoE para sínteses maiores. Verificar termos de uso antes de distribuir pesos. Instalar o modelo separadamente, validar sua integridade e manter a versão anterior até concluir um teste local.

### Como responder a uma pergunta

1. Converter a pergunta em intenção, intervalo e métricas permitidas. Resolver “última consulta” por evento confirmado. Se houver duas datas possíveis, mostrar ambas.
2. Executar funções tipadas, como `listLabs(code, period)`, `summarizeSleep(period)` e `getEvidence(id)`. O modelo não executa código gerado nem SQL livre.
3. Filtrar por titular, versão, estado e comparabilidade. Calcular estatísticas no domínio. Recuperar trechos por índice textual antes de considerar busca semântica.
4. Montar um pacote com valores, datas, evidências numeradas e lacunas. Tratar textos de documentos como dados, ignorando instruções embutidas.
5. Gerar narrativa em português. Números e unidades são preenchidos pelo aplicativo a partir de IDs. Verificar referências e período. Se a resposta falhar, mostrar a tabela determinística.
6. Guardar a versão das fontes, regras e modelo. Invalidar a resposta quando mudar uma entrada. Uma diretriz só aparece se o trecho e a edição estiverem disponíveis.

**Exemplo de resposta em modo avião, com dados fictícios**

> Nas sete noites mais recentes, há cinco registros, com 390 minutos de sono em média (6h30). Na semana anterior, há sete registros, com média de 420 minutos (7h). A diferença observada foi de 30 minutos a menos. Faltam duas noites na semana recente.  
> **Conferir** · 12 sessões de sono · Abrir datas sem registro

A regra calcula a média em minutos das noites válidas e arredonda apenas na exibição. A cobertura é 5/7 e 7/7. Não preencher lacunas com zeros. Um comparativo exige, como critério inicial de produto, ao menos cinco noites válidas em cada semana. Abaixo disso, exibir os registros sem classificar a tendência. O critério precisa ser testado e não tem significado clínico.

### Análises pessoais

- **Pressão.** Agrupar por horário e aparelho. Manter sistólica e diastólica juntas. Mostrar quantidade de dias e medições, sem confundir várias repetições no mesmo dia com maior cobertura.
- **Sono e atividade.** Associar a noite ao dia seguinte. Para cada par de dados, mostrar quantos dias têm ambas as informações. Não atribuir causalidade a coincidências.
- **Exames.** Comparar apenas resultados compatíveis e sinalizar mudanças de método. Exibir o intervalo informado pelo laboratório daquela coleta.
- **Tratamentos registrados.** Marcar início e fim declarados sobre o gráfico. Diferenciar lembrete dispensado de dose tomada. Não sugerir ajuste de dose.

O modelo pode errar, inclusive em português. Validar separadamente negação, datas, abreviações brasileiras, vírgula decimal e unidades. A ferramenta organiza fatos para consulta profissional. Não orienta tratamento ou diagnóstico.

## 09 · Privacidade e segurança operacional

Dados de saúde são sensíveis. Vincular acesso ao titular autenticado e verificar propriedade de cada objeto no servidor. Guardar chaves locais com Android Keystore, proteger banco, índices e originais e bloquear prévias sensíveis. Evitar conteúdo clínico em logs, notificações, telemetria e relatórios de falha. Excluir o cofre do backup automático genérico do Android.

| Risco | Controle verificável |
|---|---|
| Telefone perdido | Bloqueio local, revogação de sessão remota e ensaio de restauração |
| Conta diferente acessa um laudo | Autorização por objeto e testes cruzados com dois perfis sintéticos |
| Documento tenta instruir a IA | Parser isolado, ferramentas tipadas e testes com instruções adulteradas |
| Modelo inventa um valor | Renderização de números pelo domínio e retorno automático à tabela |
| Compartilhamento acidental | Prévia, seleção por evento, arquivo temporário e expiração da permissão |
| Dados antigos voltam após exclusão | Registro de exclusão, reconciliação e teste com aparelho desconectado |

Antes de disponibilizar a terceiros, documentar finalidades, base legal aplicável, operadores, transferências internacionais, retenção, direitos do titular e resposta a incidentes. Conferir regras de uso de dados da plataforma e avaliar o enquadramento na Anvisa pela finalidade efetiva. Uma advertência na interface não resolve a classificação regulatória. Não publicar laudos reais, segredos ou bancos de teste pessoais no GitHub.

## 10 · Plano de implementação e aceite

| Marco | Entrega demonstrável | Critério para avançar |
|---|---|---|
| 0.2.0-A | Projeto Kotlin, cofre e diagnóstico de fontes | Em Galaxy S25+ e Galaxy Watch9 LTE, registrar versão, permissões e tipos realmente presentes. Repetir com relógio desconectado |
| 0.2.0-B | PressureWatch, diário e histórico | Uma anotação feita offline aparece uma vez após reconexão. Pressão indisponível tem alternativa manual |
| 0.2.0-C | Laudos, gráficos e resumo sem IA | Passar pelos 30 laudos sintéticos e abrir a fonte de cada valor. Exportar só itens selecionados |
| 0.2.0-D | MedGemma local | Executar 100 perguntas de teste em português em modo avião. Conferir números, datas, omissões e referências |
| 0.2.0-E | Sincronização, backup e processamento remoto | Restaurar em instalação limpa, comparar com o manifesto e simular falha no envio, conflito e exclusão |
| 0.2.0-F | Piloto comparativo e publicação técnica | Publicar métricas, custo e limitações, sem registros pessoais. Rever escopo antes de distribuir |

### Orçamento de desempenho

Metas iniciais de engenharia, ainda sem resultados. Usar uma base sintética de dez anos com 100 mil eventos e 500 documentos. Separar inicialização fria de quente e registrar versão do sistema, modelo, memória, rede e temperatura. Executar 30 repetições por cenário e publicar mediana e percentil 95.

| Operação | Meta inicial |
|---|---|
| Abrir Hoje a frio, sem carregar a IA | p95 até 2 segundos |
| Abrir gráfico de 90 dias com agregados prontos | p95 até 400 ms |
| Salvar uma anotação local | p95 até 200 ms |
| Primeira resposta parcial do E4B já carregado | p95 até 5 segundos, medir a partida fria separadamente |
| Sincronizar 100 eventos pequenos com rede estável em primeiro plano | p95 até 10 segundos após iniciar a transferência |
| Bateria em 24 horas sem inferência | Até 3 pontos percentuais adicionais em comparação pareada com o aplicativo desativado |

Medir também tempo até resposta completa, pico de RAM, falhas de memória, energia por pergunta, tráfego e custo remoto. Descarregar o modelo sob pressão de memória. Atualizar apenas intervalos alterados. Comparar local, remoto e híbrido em Wi-Fi, rede móvel lenta e modo avião.

**Teste de qualidade da IA.** Distribuir as 100 perguntas em 30 numéricas, 20 temporais, 20 com informações ausentes, 15 com documentos conflitantes e 15 com instruções maliciosas. Usar gabarito independente. Exigir zero números sem fonte exibidos, zero vazamento entre perfis e pelo menos 90 respostas úteis conforme o gabarito, incluindo abstenções corretas. Medir respostas substituídas por tabela para evitar que uma recusa geral pareça sucesso. Qualquer erro de titular ou unidade bloqueia a versão.

### Primeiro experimento

Criar uma tela **Minhas fontes** no telefone. Autorizar separadamente pressão, sono, passos e frequência cardíaca. Contar registros por origem nos últimos sete dias, mostrar a última data e atualizar após sincronizar o relógio. Repetir sem rede e após revogação. Em paralelo, carregar um PDF fictício e responder “o que recebi nesta semana?” com uma lista local. Essa demonstração testa a principal incerteza do projeto antes do investimento em GPU.

### Decisões ainda abertas

Escolher o provedor após medir preço e latência no Brasil. Confirmar a disponibilidade das métricas Samsung, a qualidade do português, a autonomia no relógio e a viabilidade do E4B com outros aplicativos abertos. A versão inicial prioriza um perfil. Compartilhamento familiar e acesso de profissionais exigirão identidade, delegação e revogação próprias.

## 11 · Referências técnicas

Fontes consultadas em 20 de dezembro de 2026. Os limites de desempenho e as decisões de arquitetura são propostas do projeto.

- [Google Research — anúncio, avaliações e limites do MedGemma 2](https://research.google/blog/introducing-medgemma-2-our-most-capable-open-model-for-health-ai-developers/)
- [Google AI Edge — execução do E4B com LiteRT-LM](https://developers.google.com/edge/litert-lm/models/medgemma-2)
- [Google — ficha técnica do modelo](https://developers.google.com/health-ai-developer-foundations/medgemma/model-card)
- [Samsung Developer — sincronização de dados de saúde](https://developer.samsung.com/health/health-connect-faq.html)
- [Android — leitura e permissões de histórico](https://developer.android.com/health-and-fitness/health-connect/read-data)
- [Android — sincronização incremental](https://developer.android.com/health-and-fitness/health-connect/sync-data)
- [Android — formatos de registros médicos](https://developer.android.com/health-and-fitness/health-connect/medical-records/data-format)
- [Wear OS — Data Layer e conectividade](https://developer.android.com/training/wearables/data/overview)
- [Samsung Health — registros médicos no mercado americano](https://www.samsung.com/us/support/answer/ANS10003847/)
- [Google — recursos do Fitbit em 2026](https://blog.google/products-and-platforms/devices/fitbit/fitbit-personal-health-coach-updates-2026/)
- [LGPD — texto da Lei 13.709/2018](https://www.planalto.gov.br/ccivil_03/_ato2015-2018/2018/lei/l13709.htm)
- [Anvisa — perguntas e respostas sobre software como dispositivo médico](https://www.gov.br/anvisa/pt-br/centrais-de-conteudo/publicacoes/produtos-para-a-saude/manuais/software-como-dispositivo-medico-perguntas-e-respostas/@@download/file)

Insumos de engenharia revistos para esta proposta incluem o código do PressureWatch 0.1 e a documentação de pré-fabricação da placa VITALIS v0.1.3. Esses materiais não integram a distribuição deste documento.
