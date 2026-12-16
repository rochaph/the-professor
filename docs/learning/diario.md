# Diário de estudos

Registro de cada sessão e banco de perguntas de revisão. A rotina das 15h usa este arquivo para escolher
as perguntas de revisão do dia.

## Banco de revisão

Perguntas curtas, feitas em múltipla escolha (4 alternativas, uma correta). Prioridade na revisão:
❌ → ⚠️ → nunca perguntada → ✅ mais antiga.

Resultado: ✅ acertou · ⚠️ parcial · ❌ errou · — ainda não perguntada

| # | Pergunta | Origem | Última revisão | Resultado |
|---|---|---|---|---|
| 1 | Por que Maven e não Gradle neste projeto? | 2026-10-14 | 2026-11-14 | ✅ |
| 2 | Para que serve o Maven Wrapper? | 2026-10-14 | 2026-11-14 | ✅ |
| 3 | Que problema a arquitetura em camadas tradicional causa no domínio? | 2026-10-15 | 2026-11-14 | ✅ |
| 4 | O que é um port de entrada? E um de saída? | 2026-10-15 | 2026-11-07 | ✅ |
| 5 | Por que o port de saída é declarado no centro, e não no adapter? | 2026-10-15 | 2026-11-26 | ✅ |
| 6 | Qual princípio do SOLID sustenta a Arquitetura Hexagonal? | 2026-10-15 | 2026-11-26 | ✅ |
| 7 | Quando a Arquitetura Hexagonal *não* vale a pena? | 2026-10-15 | 2026-12-02 | ✅ |
| 8 | Módulo único + ArchUnit vs. multi-módulo: quando cada um detecta a violação? | 2026-10-15 | 2026-12-10 | ✅ |
| 9 | Por que o multi-módulo não elimina o ArchUnit? | 2026-10-15 | 2026-12-15 | ✅ |
| 10 | Por que os casos de uso não levam `@Service` nem `@Transactional` aqui? | 2026-10-15 | 2026-11-10 | ✅ |
| 11 | Chamar o `payments` via HTTP gera que tipo de port, e onde ficam interface e implementação? | 2026-10-25 | 2026-11-11 | ✅ |
| 12 | No multi-módulo, em que módulo fica a `@SpringBootApplication` e quais módulos têm Spring no classpath? | 2026-10-25 | 2026-11-05 | ✅ |
| 13 | O que é o composition root e qual módulo cumpre esse papel? | 2026-10-27 | 2026-11-11 | ✅ |
| 14 | Como evitar um `@Bean` por caso de uso sem pôr Spring no `application`? | 2026-10-27 | 2026-11-10 | ✅ |
| 15 | Herdar `spring-boot-starter-parent` coloca o Spring no classpath do `domain`? | 2026-10-27 | 2026-11-05 | ✅ |
| 16 | ADR 0002: por que Go só no `notifications`, e não em todos os serviços? | 2026-10-27 | 2026-11-05 | ✅ |
| 17 | ADR 0002: por que Java 25 e não Java 21? | 2026-11-01 | 2026-11-05 | ✅ |
| 18 | Como o Spring Boot decide o que autoconfigurar? | 2026-11-05 | 2026-11-05 | ✅ |
| 19 | Por que injeção pelo construtor, e não `@Autowired` no campo? | 2026-11-05 | 2026-11-05 | ✅ |
| 20 | O que faz um método de `@RestController` devolver JSON? | 2026-11-05 | 2026-11-05 | ✅ |
| 21 | Por que um arquivo apagado de `src` ainda pode valer depois de `mvnw verify`? | 2026-11-05 | 2026-11-05 | ✅ |
| 22 | Em que charset o Spring Boot lê `application.properties` e `application.yml`? | 2026-11-05 | 2026-11-07 | ✅ |
| 23 | ADR 0005: por que o API Gateway fica no `bff`, e não em um serviço separado? | 2026-11-05 | 2026-11-05 | ✅ |
| 24 | Qual a diferença entre Ingress, API Gateway e BFF? | 2026-11-05 | 2026-11-07 | ✅ |
| 25 | Por que `pet_id` na tabela de atendimentos não tem foreign key? | 2026-11-05 | 2026-11-05 | ✅ |
| 26 | O que acontece ao editar uma migration Flyway que já foi aplicada? | 2026-11-05 | 2026-11-05 | ✅ |
| 27 | Numa transação, `setStatus()` numa entidade carregada, sem `save()`: o que acontece? | 2026-11-07 | 2026-11-10 | ✅ |
| 28 | Por que `@Enumerated(EnumType.STRING)` e não o padrão `ORDINAL`? | 2026-11-07 | 2026-11-07 | ✅ |
| 29 | Por que `timestamptz`, e não `timestamp`, para o horário do atendimento? | 2026-11-07 | 2026-11-10 | ✅ |
| 30 | Quando é aceitável editar uma migration Flyway já aplicada? | 2026-11-07 | 2026-11-07 | ✅ |
| 31 | Por que não receber a `@Entity` direto no `@RequestBody`? | 2026-11-10 | 2026-11-11 | ✅ |
| 32 | O que um `POST` que cria um recurso deve responder, pela convenção REST? | 2026-11-10 | 2026-11-10 | ✅ |
| 33 | Anotações de validação no DTO, mas o request inválido passa: qual a causa provável? | 2026-11-10 | 2026-11-11 | ✅ |
| 34 | Por que o JPA exige um construtor sem argumentos na entidade? | 2026-11-10 | 2026-11-10 | ✅ |
| 35 | O que o Problem Details (RFC 9457) padroniza? | 2026-11-11 | 2026-11-11 | ✅ |
| 36 | `"petId": "abc"` num POST: que etapa recusa o request? | 2026-11-11 | 2026-11-14 | ✅ |
| 37 | Exceção inesperada no handler global: o que a API deve devolver? | 2026-11-11 | 2026-11-11 | ✅ |
| 38 | Por que o service lança exceção própria, e não `ResponseStatusException`? | 2026-11-11 | 2026-11-11 | ✅ |
| 39 | O que o `@WebMvcTest` carrega? | 2026-11-25 | 2026-11-25 | ✅ |
| 40 | Por que testar contra Postgres real, e não H2? | 2026-11-25 | 2026-11-25 | ✅ |
| 41 | O que o `@ServiceConnection` faz no container de teste? | 2026-11-25 | 2026-11-25 | ✅ |
| 42 | Pela pirâmide de testes, onde fica a maior parte dos testes de regra de negócio? | 2026-11-25 | 2026-11-25 | ✅ |
| 43 | Por que um `Instant` gravado em `timestamptz` pode voltar diferente do enviado? | 2026-11-25 | 2026-11-26 | ✅ |
| 44 | Por que o `@TestConfiguration` precisa de `@Import` em cada classe de teste? | 2026-11-25 | 2026-12-02 | ✅ |
| 45 | Por que renomear a tabela numa nova migration, e não editando a `V1` já aplicada? | 2026-11-26 | 2026-11-26 | ✅ |
| 46 | Como renomear uma coluna em produção, com rolling deploy, sem derrubar o serviço (expand/contract)? | 2026-11-26 | 2026-11-26 | ✅ |
| 47 | Trocou `POSTGRES_DB` no `.env` e o banco novo não existe: por quê? | 2026-11-26 | 2026-12-02 | ✅ |
| 48 | Por que renomear o campo da entidade e a migration no mesmo passo, com `ddl-auto: validate`? | 2026-11-26 | 2026-11-26 | ✅ |
| 49 | Modelo anêmico vs. rico: quando cada um é a escolha certa? | 2026-12-02 | 2026-12-15 | ✅ |
| 50 | Saga orquestrada vs. coreografada: qual o projeto usa, e onde aparece a outra? | 2026-12-06 | 2026-12-15 | ❌ |
| 51 | Por que `POST /reviews/{id}/cancel`, e não `DELETE /reviews/{id}`, para cancelar? | 2026-12-02 | 2026-12-10 | ✅ |
| 52 | Um service `@Transactional` lança uma exceção checked depois de gravar: o que acontece com a transação? | 2026-12-09 | 2026-12-10 | ✅ |
| 53 | No teste da recusa, por que verificar `never().save(...)`, além da exceção? | 2026-12-09 | 2026-12-10 | ✅ |
| 54 | O `cancel()` muda o status sem chamar `save()`: por que o `UPDATE` chega ao banco? | 2026-12-10 | 2026-12-10 | ✅ |
| 55 | `@Mock` de repository sem `given(...)`: o que o `findById` devolve? | 2026-12-10 | 2026-12-10 | ✅ |
| 56 | O teste unitário do `cancel()`, com repository mockado, prova o quê, e o que ele não prova? | 2026-12-10 | 2026-12-10 | ✅ |
| 57 | Por que `getId()` é `null` numa entidade criada com `new`, e quando o id passa a existir? | 2026-12-10 | 2026-12-15 | ✅ |
| 58 | Por que `MatchScore` é um value object e `Review` é uma entidade? | 2026-12-15 | 2026-12-15 | ✅ |
| 59 | Por que o `Review` guarda `teamId` e `matchId`, e não objetos `Team` e `Match`? | 2026-12-15 | 2026-12-15 | ✅ |
| 60 | Por que `Review.request(...)` recebe `now` por parâmetro, e não chama `Instant.now()`? | 2026-12-15 | 2026-12-15 | ✅ |
| 61 | Por que não pôr `@Entity` no próprio `domain.Review`? | 2026-12-15 | 2026-12-15 | ✅ |

## Registro

Uma entrada por sessão, da mais recente para a mais antiga.

<!--
### AAAA-MM-DD · Mxx · título da missão

- **Status:** concluída | parcial | versão mínima
- **Aprendi:** 2–3 frases com as próprias palavras
- **Quiz do dia:** acertos / total; perguntas novas entram no banco de revisão
- **Ponto fraco:** o que precisa voltar na revisão
-->

### 2026-12-15 · M08 · Ports e caso de uso (versão mínima)

- **Status:** versão mínima (ports declarados e compilando; segunda missão do dia)
- **Aprendi:** o port de entrada (`RequestReviewUseCase`, com `RequestReviewCommand`) é o que a aplicação oferece; o de saída
  (`ReviewRepository`) é só o que o caso de uso precisa, sem estender `JpaRepository`. A lista de status ativos é passada
  pelo núcleo em `existsByMatchIdAndStatusIn`, para a regra não ir parar no adapter.
- **Quiz do dia:** não aplicado (fica para o fechamento da missão).
- **Ponto fraco:** ainda não avaliado.
- **Próximo passo:** classe que implementa `RequestReviewUseCase`, sem anotações Spring, e teste com repositório em memória.

### 2026-12-15 · M07 · Domínio puro

- **Status:** concluída
- **Aprendi:** pacote `domain` sem Spring nem JPA. `MatchScore` é um value object que não deixa criar placar impossível.
  `Review` protege a própria máquina de estados: não há `setStatus`, o id nasce no `request()` (sem esperar o JPA) e o
  relógio entra por parâmetro. A regra 2 (uma análise ativa por partida) não cabe no agregado, porque exige buscar outras
  análises: fica para o caso de uso (M08). No teste, em relação à M06, não há o que simular, e só se chega a um estado pelo
  caminho que o domínio permite (`startProcessing()` no lugar de `setStatus(READY)`).
- **Nas minhas palavras (por que tirar o `setStatus`):** a regra fica atrelada à classe `Review` e aos métodos dela, o que
  não permite erros de reprocessamento, como setar o status como pendente em outro lugar do código.
- **Decisão:** o `MatchScore` aceita qualquer quantidade de rounds, com empate (treino, MR8, prorrogações); recusa só
  negativo e 0–0. Aquecimento e faca não entram no placar.
- **Quiz do dia:** 4/4. Revisão: 3/4 (#50 ❌; #57, #49, #9 ✅).
- **Ponto fraco:** quem orquestra a Saga: é o `reviews`, não o `payments` (#50). Cancelar só vale em `PENDING`, nunca em
  `PROCESSING`.
- **Próximo passo:** M08. O service ainda usa a `entity.Review`; o `domain.Review` só entra no fluxo na M08 e na M09.

### 2026-12-10 · M06 · Regras de negócio e a dor (fechamento)

- **Status:** concluída
- **Aprendi:** `POST /reviews/{id}/cancel`: 404 se não existe, 409 (`ReviewCannotBeCancelledException`) se não está
  `PENDING`, e `CANCELLED` sem `save()`, por dirty checking dentro do `@Transactional`. Dois tropeços no teste da recusa: faltou
  o `given(findById)` (o mock devolve `Optional.empty()` e virou 404), e a mensagem usava `review.getId()`, que é `null`
  numa entidade criada com `new` (o JPA só gera o id ao persistir); o certo é o `id` do parâmetro.
- **A dor (complemento):** o teste precisa do `setStatus(READY)` público para montar o cenário, o mesmo setter que deixa
  qualquer código quebrar a máquina de estados. A regra de cancelamento ficou no service, separada dos dados que ela protege.
- **Quiz do dia:** 3/4 (#57 ❌). Revisão: 4/4 (#8, #51, #52, #53).
- **Ponto fraco:** quando o JPA gera o id (#57).

### 2026-12-09 · M06 · Regras de negócio e a dor (versão mínima)

- **Status:** versão mínima (enum e regra 2 com teste; cancelamento fica para a próxima sessão)
- **Aprendi:** `ReviewStatus` com os estados do domínio novo. Regra 2 com query derivada do Spring Data
  (`existsByMatchIdAndStatusIn`), `BLOCKING_STATUSES` com nome, `ReviewAlreadyExistsException` (`RuntimeException`, para o
  `@Transactional` fazer rollback) e 409 com Problem Details no handler. O teste confere a exceção e o `never().save(...)`.
- **A dor:** a regra 1 vive no DTO e depende do `@Valid` no controller; a regra 2 se espalhou por service (o `if` e o
  conjunto de status), repository (a query), exceção e handler. Nada impede `setStatus(PENDING)` numa análise `READY`:
  a máquina de estados só existe nas regras implícitas de quem escreve o código.
- **Quiz do dia:** não aplicado (sessão sem perguntas, a pedido).
- **Ponto fraco:** enxergar que a regra se espalha além do service (respondi "só no service").
- **Próximo passo:** `POST /reviews/{id}/cancel` (só `PENDING`; 409 nos demais; 404 se não existe), com testes.

### 2026-12-02 · M06 · Regras de negócio e a dor

- **Status:** parcial (regras definidas; código ainda não começou)
- **Aprendi:** modelo anêmico (regra no service) vs. rico (a entidade protege as invariantes): o rico vale quando há
  estados e transições, e o anêmico, num CRUD. A M06 é anêmica de propósito, para sentir a dor antes da M07.
  Regras fechadas: só partida jogada; uma análise por partida (`FAILED` e `CANCELLED` liberam novo pedido); cancelar só
  em `PENDING`. Em 2026-12-06: a Saga será orquestrada pelo `reviews`, e o `notifications` reage por coreografia (ADR no Bloco 2).
- **Quiz do dia:** não aplicado. Revisão: 3/4 (#8 ❌; #44, #47, #7 ✅).
- **Ponto fraco:** quando o ArchUnit detecta a violação (fase de testes, não produção) (#8).
- **Próximo passo:** enum `ReviewStatus` com os estados novos, depois a regra 2 com teste.

### 2026-11-26 · M05b · Migrar o domínio para o coach de CS2

- **Status:** concluída (o primeiro rename foi feito por mim pela IDE; o restante, o Claude fez a meu pedido)
- **Aprendi:** refatorar com a rede de testes da M05: os testes conferem que só os nomes mudaram. A tabela foi renomeada
  numa `V2` (`ALTER TABLE ... RENAME`), sem tocar na `V1`, porque o checksum dela está no histórico do Flyway. Em produção,
  com rolling deploy, renomear coluna é expand/contract (criar a nova, gravar nas duas, copiar, ler da nova, remover a antiga).
  Campo da entidade e migration mudam juntos, senão o `ddl-auto: validate` não deixa a aplicação subir. O `POSTGRES_DB`
  só vale com o volume vazio, por isso o `docker compose down -v`. Entrou um teste novo: partida futura dá 400 (`@PastOrPresent`).
- **Quiz do dia:** 3/4 (#47 ❌). Revisão: 3/4 (#44 ❌; #43, #5, #6 ✅).
- **Ponto fraco:** quando a imagem do Postgres roda o init (#47); por que a `@TestConfiguration` precisa de `@Import` (#44).

### 2026-11-25 · M05 · Testes no Spring

- **Status:** concluída
- **Aprendi:** três níveis de teste: unitário do service (Mockito, sem Spring), slice do controller (`@WebMvcTest`, service
  simulado) e integração (`@SpringBootTest` + Testcontainers, Postgres real). O teste com banco real pegou o que os mocks
  não pegariam: o `timestamptz` guarda microssegundos, e o Java gera nanossegundos. Cada classe de teste monta o próprio
  contexto, por isso o `@Import` em cada uma; sem ele, o teste usa o banco do `.env`, e um `deleteAll()` apagaria os dados locais.
- **Decisão:** depois da M05, migrar o domínio para um coach de CS2 com IA (missão M05b). É escopo, não vira ADR.
- **Quiz do dia:** 4/4. Revisão (2026-11-14): 4/4 (#36, #1, #2, #3).
- **Ponto fraco:** montar sozinho o primeiro teste; ler o último `Caused by` quando o contexto não sobe.

### 2026-11-11 · M04 · CRUD de agendamento em camadas (fechamento)

- **Status:** concluída
- **Aprendi:** Bean Validation com `@NotNull`/`@Future` no record e `@Valid` no controller. Problem Details (RFC 9457)
  com um `@RestControllerAdvice` que estende `ResponseEntityExceptionHandler`: 404 para `ReviewNotFoundException`
  e 400 com uma lista `errors` (e não uma propriedade por campo, que colidiria com `status`/`type` e sobrescreveria
  erros). JSON malformado é recusado pelo Jackson antes da validação. O Git local corrompeu (objetos vazios após um
  desligamento do WSL) e foi restaurado a partir do GitHub.
- **Quiz do dia:** 3/4 (#36 ❌). Revisão: 4/4.
- **Ponto fraco:** ordem desserialização (Jackson) → validação (Bean Validation) (#36).

### 2026-11-10 · M04 · CRUD de agendamento em camadas

- **Status:** parcial (POST e GET funcionando; faltam Bean Validation e Problem Details)
- **Aprendi:** contrato antes do código: UUID, camelCase, data ISO-8601 com fuso e `201` com `Location` e corpo.
  DTOs em `record` separados da entidade, com `AppointmentResponse.from(...)`. A entidade nasce `PENDING` por um
  construtor próprio, mas o JPA ainda precisa do construtor sem argumentos para ler do banco. `@Transactional(readOnly = true)`
  no GET e uma `ReviewNotFoundException` própria, para o service não saber de HTTP. Bean Validation foi apresentada,
  mas não implementada.
- **Quiz do dia:** 2/4 (#31 ❌, #33 ❌). Revisão: 4/4.
- **Ponto fraco:** por que DTO e não entidade no `@RequestBody` (#31); `@Valid` dispara a validação (#33).
- **Próximo passo:** `spring-boot-starter-validation`, `@NotNull`/`@Future` no `CreateAppointmentRequest` e `@Valid` no
  controller; depois Problem Details com `@RestControllerAdvice` (404 e 400).

### 2026-11-07 · M03 · Postgres, JPA e Flyway (fechamento)

- **Status:** concluída
- **Aprendi:** Flyway com `V1__create_appointments.sql` aplicada na subida e checksum no `flyway_schema_history`;
  migration só se edita enquanto não saiu da máquina, depois disso é uma nova versão. Entidade `Appointment` com
  `JpaRepository` e `ddl-auto: validate` (o Flyway cria o schema, o Hibernate só confere). Data Mapper (JPA) vs.
  Active Record (Eloquent). Tropeços que viraram lição: `timestamp` sem fuso, escopos `compile`/`runtime` trocados,
  bloco `jpa` fora de `spring:` (ignorado em silêncio) e campos `public` que pulam o proxy do Hibernate.
- **Quiz do dia:** 2/4 (#27 ❌, #29 ❌). Revisão: 3/4 (#14 ❌ pela segunda vez; exemplo resolvido mostrado).
- **Ponto fraco:** dirty checking (#27); o que o `timestamptz` guarda (#29); `@UseCase` com `includeFilters` (#14).

### 2026-11-05 · M03 · Postgres, JPA e Flyway

- **Status:** parcial (Postgres no compose com `.env`; a aplicação ainda não conecta ao banco)
- **Aprendi:** cada serviço tem o próprio container de banco, e por isso `pet_id` não tem foreign key. Nas portas do
  compose, o IP define de onde o banco aceita conexões: sem IP, o Docker usa `0.0.0.0`; com `127.0.0.1`, só a própria
  máquina. O Flyway foi só apresentado: versiona o schema em SQL e usa checksum para detectar migration editada.
  Decisão: o `bff` será também o API Gateway, com Spring Cloud Gateway, no Bloco 3 (ADR 0005).
- **Quiz do dia:** 3/4 (#24 ❌). Revisão: 3/4 (#14 ❌).
- **Ponto fraco:** diferença entre Ingress, API Gateway e BFF (#24); `@UseCase` própria com `includeFilters` (#14).
- **Próximo passo:** dependências do Flyway e `datasource` no `application.yaml`, depois `V1__create_appointments.sql`.

### 2026-11-05 · M02 · Spring Boot do zero

- **Status:** concluída (iniciada em 2026-10-28; versão mínima em 2026-11-01)
- **Aprendi:** `GET /clinic` passando por controller → service → `@ConfigurationProperties`. IoC, beans, starters e
  autoconfiguração pelo classpath, em paralelo com o service container do Laravel. Dois tropeços viraram lição: o
  Spring Boot lê `.properties` em ISO-8859-1 (só o YAML é UTF-8), o que corrompeu o acento; e um arquivo apagado de
  `src` continua em `target` até o `clean`.
- **Quiz do dia:** 4/4. Revisão: 3/4 (#12 ❌).
- **Ponto fraco:** quais módulos têm Spring no classpath (#12); sintaxe de `record`.

### 2026-10-27 · M01 · ADR do multi-módulo (fechamento) e novo Bloco 1

- **Status:** concluída
- **Aprendi:** o `bootstrap` é o composition root: o único lugar que conhece as classes concretas e liga as peças.
  Casos de uso entram via `@Bean` porque `@Service` prenderia o `application` ao Spring; uma anotação `@UseCase`
  própria com `includeFilters` evita um `@Bean` por caso de uso.
- **Decisão:** o Bloco 1 foi reordenado. Spring Boot em camadas primeiro (M02–M06), refatoração para hexagonal e
  multi-módulo depois (M07–M11): uma novidade por vez, e sentir a dor antes do remédio. ADRs passam a ser escritos
  pelo Claude, em formato curto, e nunca são missão.
- **Quiz do dia:** não aplicado. Revisão: 4/4 (#1, #2, #4, #11) e checagem 2/2 (#10, #13).
- **Ponto fraco:** nenhum novo; Spring Boot em si ainda não foi praticado.

### 2026-10-25 · M01 · ADR do multi-módulo

- **Status:** parcial (checagem de ports feita; ADR 0004 rascunhado, aguardando aceite)
- **Aprendi:** port de entrada é o que a aplicação oferece ("me chamam"); port de saída é o que ela precisa ("eu chamo"),
  e as duas interfaces moram no `application`. Banco e outro serviço são a mesma coisa para o caso de uso: um port de saída.
  O Spring fica só em `adapters` e `bootstrap`; os casos de uso entram via `@Bean`.
- **Quiz do dia:** não aplicado. Revisão: #1 ⚠️, #2 ⚠️, #4 ❌.
- **Ponto fraco:** diferença entre port de entrada e de saída; papel do Maven Wrapper (fixar a versão).

### 2026-10-23 · Mudança de domínio

- **Status:** concluída; sem ADR (decisão de escopo do projeto, não de arquitetura)
- **Aprendi:** o que um domínio precisa ter para exercitar o roteiro: fluxo com compensação (Saga), recurso disputado,
  login com papéis, algo assíncrono e um agregado com estados. O domínio veterinário dá sentido real ao OAuth:
  o tutor autoriza a clínica a ler a carteira do pet (autorização delegada, com escopo e revogação).
- **Quiz do dia:** não aplicado.
- **Ponto fraco:** ainda não avaliado.

### 2026-10-18 · Rotina diária e escolha de domínio

- **Status:** concluída
- **Aprendi:** rotina diária criada (plano, diário e routine das 15h). Ideias de domínio comparadas: e-commerce, CS2 e veterinária.
- **Quiz do dia:** não aplicado.
- **Ponto fraco:** —

### 2026-10-15 · Conceito de Arquitetura Hexagonal

- **Status:** concluída (antes da rotina diária existir)
- **Aprendi:** Ports & Adapters; inversão de dependência; diferença entre módulo único + ArchUnit e multi-módulo.
  Decisão: multi-módulo em todos os serviços (vira ADR 0004 na M01).
- **Quiz do dia:** não aplicado. Ficaram em aberto 2 perguntas de checagem:
  1. No caso de uso "agendar atendimento", quais seriam os ports (in e out), e em qual módulo mora cada interface e cada implementação?
  2. Por que o `ReviewRepository` é declarado no `application`, e não no módulo de adapters?
- **Ponto fraco:** ainda não avaliado.

### 2026-10-14 · Ferramenta de build

- **Status:** concluída
- **Aprendi:** Maven vs. Gradle e como escrever um ADR com forças, alternativas justas e custos aceitos.
  Resultado: [ADR 0003](../adr/0003-maven-como-ferramenta-de-build.md).
- **Quiz do dia:** não aplicado.
- **Ponto fraco:** a primeira versão do ADR não tinha contexto específico nem custos.
