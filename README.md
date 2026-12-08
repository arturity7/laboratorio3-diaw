# 🎓 Sistema de Matrículas

> [!NOTE]
> Sistema web para a secretaria de uma universidade gerenciar cursos, disciplinas, professores e alunos, e para os alunos fazerem suas matrículas online.

<table>
  <tr>
    <td width="800px">
      <div align="justify">
        Projeto do <b>Laboratório 03</b> da disciplina <b>Desenvolvimento e Integração de Aplicações Web (DIAW)</b>, do curso de <b>Engenharia de Software da PUC Minas</b> (2º período). O sistema informatiza as matrículas de uma universidade: a <i>secretaria</i> mantém cursos, disciplinas, professores e alunos e controla o período de matrículas; os <i>alunos</i> se matriculam e cancelam matrículas pela web; os <i>professores</i> consultam os alunos de cada disciplina; e o <i>sistema de cobranças</i> é notificado a cada matrícula.
      </div>
    </td>
    <td>
      <div>
        <img src="https://joaopauloaramuni.github.io/image/logo_ES_vertical.png" alt="Logo do Projeto" width="120px"/>
      </div>
    </td>
  </tr>
</table>

---

## 🚧 Status do Projeto

![Status](https://img.shields.io/badge/Status-Concluído-2ea44f?style=for-the-badge) ![Java](https://img.shields.io/badge/Java-25-007ec6?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.10-007ec6?style=for-the-badge&logo=springboot&logoColor=white) ![Maven](https://img.shields.io/badge/Maven-wrapper-007ec6?style=for-the-badge&logo=apachemaven&logoColor=white) ![React](https://img.shields.io/badge/React-19-007ec6?style=for-the-badge&logo=react&logoColor=white) ![Vite](https://img.shields.io/badge/Vite-8-007ec6?style=for-the-badge&logo=vite&logoColor=white) ![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-007ec6?style=for-the-badge&logo=mongodb&logoColor=white) ![Versão](https://img.shields.io/badge/Versão-v1.0.0-blue?style=for-the-badge) ![GitHub last commit](https://img.shields.io/github/last-commit/arturity7/laboratorio3-diaw?style=for-the-badge&logo=clockify)

---

## 📚 Índice
- [Links Úteis](#-links-úteis)
- [Sobre o Projeto](#-sobre-o-projeto)
- [Histórias de Usuário](#-histórias-de-usuário)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura](#-arquitetura)
- [Instalação e Execução](#-instalação-e-execução)
- [Deploy](#-deploy)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Endpoints da API](#-endpoints-da-api)
- [Demonstração](#-demonstração)
- [Testes](#-testes)
- [Documentações utilizadas](#-documentações-utilizadas)
- [Autores](#-autores)
- [Contribuição](#-contribuição)
- [Agradecimentos](#-agradecimentos)
- [Licença](#-licença)

---

## 🔗 Links Úteis
* 📦 **Repositório:** [github.com/arturity7/laboratorio3-diaw](https://github.com/arturity7/laboratorio3-diaw)
* 🌐 **Demo:** a aplicação roda localmente (`http://localhost:5173`), veja [Instalação e Execução](#-instalação-e-execução)
  > 💻 Não há deploy público; o banco de dados fica no **MongoDB Atlas** (nuvem).
* 📖 **Documentação:** diagramas UML em [`docs/diagramas`](docs/diagramas) e prints das telas em [`docs/screenshots`](docs/screenshots)
* 🔌 **API:** lista de endpoints na seção [Endpoints da API](#-endpoints-da-api)

---

## 📝 Sobre o Projeto

**Contexto:** projeto acadêmico do Laboratório 03 de DIAW (PUC Minas). O enunciado descreve uma universidade que quer informatizar o seu sistema de matrículas: a secretaria monta o currículo de cada semestre e mantém as informações de disciplinas, professores e alunos.

**Problema que resolve:** sem o sistema, as matrículas dependem da secretaria fazer tudo à mão (controle de vagas, limite de disciplinas por aluno, quais turmas vão abrir e quanto cada aluno vai pagar). Com ele, o próprio aluno se matricula pela web, as regras são verificadas automaticamente e a cobrança é calculada na hora.

**Valor entregue:**
- o **aluno** monta o seu semestre sozinho e já vê quanto vai pagar;
- o **professor** sabe quem está nas suas turmas;
- a **secretaria** controla o período e descobre no fim quais disciplinas ficam ativas.

Regras principais:

- Cada **curso** tem nome, número de créditos e várias disciplinas.
- O aluno pode se matricular em **4 disciplinas obrigatórias** (1ª opção) e **2 optativas**, somente do **seu curso**.
- As matrículas só podem ser feitas ou canceladas **durante o período de matrículas**.
- Uma disciplina só fica **ativa** se tiver **pelo menos 3 alunos** no fim do período; senão é **cancelada**.
- Cada disciplina tem no máximo **60 alunos**; quando chega nesse número, as matrículas são encerradas.
- Quando o aluno se matricula, o **sistema de cobranças** é notificado.
- O professor pode ver os alunos matriculados nas suas disciplinas.
- Todos os usuários entram com **login e senha**.

### ✅ Requisitos do enunciado × onde foram atendidos

| Requisito | Onde está no projeto |
| :--- | :--- |
| Java 25 + Spring Boot 4 + Maven | [`backend/pom.xml`](backend/pom.xml) |
| React + Vite no front-end | [`frontend/`](frontend) |
| MongoDB Atlas como banco | [`application.properties`](backend/src/main/resources/application.properties) + `backend/.env` |
| Login obrigatório com senha | `AuthController` + `UsuarioService.login` (BCrypt) |
| 4 obrigatórias + 2 optativas por aluno | `MatriculaService.matricular` |
| Matrícula só durante o período | `MatriculaService` + `PeriodoService` |
| Mínimo de 3 alunos para a disciplina ficar ativa | `PeriodoService.encerrar` + `Disciplina.podeAtivar()` |
| Máximo de 60 alunos por disciplina | `Disciplina.estaCheia()` |
| Notificar o sistema de cobranças | `CobrancaService.notificar` (chamado a cada matrícula/cancelamento) |
| Professor vê os alunos das suas disciplinas | `GET /api/disciplinas/{id}/alunos` + `PainelProfessor.jsx` |
| Histórias de usuário | seção [Histórias de Usuário](#-histórias-de-usuário) |
| Diagrama de casos de uso | seção [Diagrama de Casos de Uso](#diagrama-de-casos-de-uso) + [`docs/diagramas/casos-de-uso.puml`](docs/diagramas/casos-de-uso.puml) |
| Diagrama de classes | seção [Diagrama de Classes](#diagrama-de-classes) + [`docs/diagramas/classes.puml`](docs/diagramas/classes.puml) |

---

## 📖 Histórias de Usuário

| ID | Como... | Eu quero... | Para... |
|----|---------|-------------|---------|
| US01 | usuário (aluno, professor ou secretaria) | fazer login com usuário e senha | acessar as funções do meu perfil |
| US02 | secretaria | cadastrar cursos com nome e créditos | organizar o currículo |
| US03 | secretaria | cadastrar disciplinas ligadas a um curso e a um professor | montar o currículo do semestre |
| US04 | secretaria | cadastrar alunos e professores com login e senha | que eles possam usar o sistema |
| US05 | secretaria | abrir um período de matrículas | liberar as matrículas do semestre |
| US06 | secretaria | encerrar o período de matrículas | definir quais disciplinas ficam ativas (≥ 3 alunos) e quais são canceladas |
| US07 | aluno | me matricular em até 4 disciplinas obrigatórias e 2 optativas | montar meu semestre |
| US08 | aluno | cancelar uma matrícula durante o período | mudar de ideia |
| US09 | aluno | ver quanto vou pagar no semestre | saber o valor da cobrança |
| US10 | professor | ver os alunos matriculados em cada disciplina minha | me organizar para as aulas |
| US11 | sistema de cobranças | ser notificado quando um aluno se matricula ou cancela | cobrar o aluno corretamente |

### Critérios de aceitação importantes
- **US07:** não deixa matricular se o período estiver fechado, se a disciplina for de outro curso, se a disciplina tiver 60 alunos, se o aluno já estiver nela ou se ele já tiver atingido o limite (4 obrigatórias / 2 optativas).
- **US06:** disciplinas com menos de 3 alunos ficam `CANCELADA` e não entram na cobrança; as outras ficam `ATIVA`.
- **US01:** a senha é guardada criptografada (BCrypt) e conferida no login.

---

## ✨ Funcionalidades Principais

- 🔐 **Login** para aluno, professor e secretaria (senha com BCrypt).
- 🗂️ **Cadastro** de cursos, disciplinas, alunos e professores (secretaria).
- 📅 **Período de matrículas**: abrir e encerrar (secretaria).
- 📝 **Matrícula e cancelamento** com as regras de limite (aluno).
- 👨‍🏫 **Lista de alunos por disciplina** (professor).
- 💰 **Cobrança**: o valor do semestre é recalculado sempre que o aluno se matricula ou cancela.

---

## 🛠 Tecnologias Utilizadas

As versões abaixo (ou superiores) são as recomendadas para rodar o projeto.

### 💻 Front-end
* **Framework/Biblioteca:** React 19
* **Linguagem:** JavaScript (ES6+)
* **Estilização:** CSS puro (`src/index.css`)
* **Gerenciamento de Estado:** `useState` / `useEffect` do React + `localStorage` para o usuário logado
* **Build Tool:** Vite 8
* **Lint:** oxlint

### 🖥️ Back-end
* **Linguagem/Runtime:** Java 25 (JDK)
* **Framework:** Spring Boot 4.0.10 (Web MVC)
* **Banco de Dados:** MongoDB Atlas
* **Acesso a dados:** Spring Data MongoDB (repositórios)
* **Autenticação:** login com senha criptografada (BCrypt do `spring-security-crypto`)
* **Build:** Apache Maven (Maven Wrapper incluso)

### ⚙️ Infraestrutura & DevOps
* **Cloud:** MongoDB Atlas (cluster gratuito M0, AWS São Paulo)
* **Containerização / CI/CD:** não utilizados neste laboratório
* **Versionamento:** Git + GitHub, com mensagens no padrão Conventional Commits

---

## 🏗 Arquitetura

O back-end segue uma arquitetura em camadas:

```
React (Vite)  --HTTP/JSON-->  Controller  -->  Service  -->  Repository  -->  MongoDB Atlas
```

- **model:** classes do domínio (Usuario, Aluno, Professor, Secretaria, Curso, Disciplina, Matricula, PeriodoMatricula, Cobranca).
- **repository:** interfaces do Spring Data MongoDB.
- **service:** regras de negócio (limites de matrícula, período, cobrança).
- **controller:** endpoints REST usados pelo front.
- **config:** CORS e carga de dados de exemplo.

**Fluxo de dados (exemplo: aluno se matricula):**
1. O aluno clica em "Obrigatória" no `PainelAluno.jsx`, que faz `POST /api/matriculas`.
2. O `MatriculaController` recebe o JSON e chama o `MatriculaService`.
3. O service confere as regras (período aberto, curso do aluno, vagas, limite 4+2, matrícula repetida).
4. Se estiver tudo certo, o `MatriculaRepository` salva no MongoDB Atlas.
5. O `CobrancaService` é notificado e recalcula o valor do semestre do aluno.
6. Se alguma regra falhar, o service lança um erro com a mensagem, que aparece na tela.

**Por que essa arquitetura?** A separação em camadas deixa cada parte com uma responsabilidade só: o controller só recebe e devolve JSON, o service concentra as regras do negócio (fica fácil achar e testar) e o repository isola o acesso ao MongoDB.

**Padrões usados:**
- **Repository** (Spring Data MongoDB) para acesso aos dados.
- **Service Layer** para as regras de negócio.
- **Herança** em `Usuario` → `Aluno`, `Professor` e `Secretaria`, todos salvos na mesma coleção `usuarios` com o campo `tipo`.

**Decisões e limitações:**
- O "sistema de cobranças" é simulado pelo `CobrancaService`, que recalcula o valor do aluno a cada matrícula/cancelamento.
- A autenticação valida usuário e senha (BCrypt); o front guarda o usuário logado no `localStorage`. Não há token (JWT), o que seria uma melhoria futura.

### Diagrama de Casos de Uso

Fonte PlantUML: [`docs/diagramas/casos-de-uso.puml`](docs/diagramas/casos-de-uso.puml)

```mermaid
flowchart LR
    Aluno([👤 Aluno])
    Professor([👤 Professor])
    Secretaria([👤 Secretaria])
    Cobrancas([👤 Sistema de Cobranças])

    subgraph Sistema de Matrículas
        UC1((Fazer login))
        UC2((Matricular em disciplina))
        UC3((Cancelar matrícula))
        UC4((Ver alunos da disciplina))
        UC5((Manter cursos))
        UC6((Manter disciplinas))
        UC7((Manter alunos))
        UC8((Manter professores))
        UC9((Abrir período))
        UC10((Encerrar período))
        UC11((Notificar cobrança))
    end

    Aluno --- UC1
    Aluno --- UC2
    Aluno --- UC3
    Professor --- UC1
    Professor --- UC4
    Secretaria --- UC1
    Secretaria --- UC5
    Secretaria --- UC6
    Secretaria --- UC7
    Secretaria --- UC8
    Secretaria --- UC9
    Secretaria --- UC10
    UC2 -. include .-> UC11
    UC3 -. include .-> UC11
    UC11 --- Cobrancas
```

### Diagrama de Classes

Fonte PlantUML: [`docs/diagramas/classes.puml`](docs/diagramas/classes.puml)

```mermaid
classDiagram
    class Usuario {
        <<abstract>>
        -String id
        -String nome
        -String login
        -String senha
        -String tipo
    }
    class Aluno {
        -String matricula
        -String cursoId
    }
    class Professor
    class Secretaria
    class Curso {
        -String id
        -String nome
        -int creditos
    }
    class Disciplina {
        +int MIN_ALUNOS = 3$
        +int MAX_ALUNOS = 60$
        -String id
        -String nome
        -int creditos
        -double valor
        -StatusDisciplina status
        -long inscritos
        +estaCheia() boolean
        +podeAtivar() boolean
    }
    class Matricula {
        -String id
        -TipoMatricula tipo
        -String semestre
        -LocalDateTime data
    }
    class PeriodoMatricula {
        -String id
        -String semestre
        -LocalDate inicio
        -LocalDate fim
        -boolean aberto
    }
    class Cobranca {
        -String id
        -String semestre
        -double valorTotal
        -LocalDateTime atualizadaEm
    }
    class StatusDisciplina {
        <<enumeration>>
        ABERTA
        ATIVA
        CANCELADA
    }
    class TipoMatricula {
        <<enumeration>>
        OBRIGATORIA
        OPTATIVA
    }
    class MatriculaService {
        +matricular(alunoId, disciplinaId, tipo) Matricula
        +cancelar(matriculaId) void
        +listarDoAluno(alunoId) List~Matricula~
    }
    class PeriodoService {
        +atual() PeriodoMatricula
        +abrir(semestre) PeriodoMatricula
        +encerrar() PeriodoMatricula
    }
    class CobrancaService {
        +notificar(alunoId, semestre) void
    }

    Usuario <|-- Aluno
    Usuario <|-- Professor
    Usuario <|-- Secretaria
    Curso "1" o-- "*" Disciplina
    Aluno "*" --> "1" Curso
    Professor "1" --> "*" Disciplina : leciona
    Aluno "1" --> "0..6" Matricula
    Matricula "*" --> "1" Disciplina
    Aluno "1" --> "*" Cobranca
    MatriculaService ..> PeriodoService
    MatriculaService ..> CobrancaService
    PeriodoService ..> CobrancaService
```

---

## 🔧 Instalação e Execução

### Pré-requisitos
Antes de começar, tenha instalado:

* **Java JDK:** versão **25** ou superior (necessário para o **back-end Spring Boot**)
* **Node.js:** versão **20** ou superior (necessário para o **front-end React**)
* **Gerenciador de pacotes:** npm (vem junto com o Node.js)
* **Conta no [MongoDB Atlas](https://www.mongodb.com/atlas)** com um cluster criado (o plano gratuito M0 serve)

> [!NOTE]
> Não precisa instalar o Maven: o projeto já vem com o **Maven Wrapper** (`mvnw` / `mvnw.cmd`).

---

### 🔑 Variáveis de Ambiente

#### 1 Back-end (Spring Boot)

O back-end precisa só de uma variável: a URI do MongoDB Atlas. O jeito mais fácil é copiar o modelo `backend/.env.example` para `backend/.env` e colocar a sua URI. O Spring lê esse arquivo sozinho (`spring.config.import` no `application.properties`), e o `.env` está no `.gitignore`, então **a senha não vai para o GitHub**.

```bash
cd backend
cp .env.example .env        # Windows (PowerShell): copy .env.example .env
```

Conteúdo do `backend/.env`:

```properties
MONGODB_URI=mongodb+srv://USUARIO:SENHA@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority
```

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `MONGODB_URI` | URI de conexão do MongoDB Atlas | `mongodb+srv://usuario:senha@cluster0.xxxxx.mongodb.net/` |

Também dá para definir a variável direto no terminal, sem o arquivo:

```bash
# PowerShell
$env:MONGODB_URI="mongodb+srv://USUARIO:SENHA@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority"

# Git Bash / Linux / macOS
export MONGODB_URI="mongodb+srv://USUARIO:SENHA@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority"
```

> [!TIP]
> - O nome do banco (`matriculas`) já está no `application.properties`, então não precisa colocar na URI.
> - Use uma senha sem `@ : / ? #`, porque esses caracteres quebram a URI.
> - Se a variável não existir, o sistema tenta usar um MongoDB local (`mongodb://localhost:27017/matriculas`).

#### 2 Front-end (React, Vite)

O front-end **não precisa de variáveis de ambiente**. A URL da API (`http://localhost:8080/api`) fica em [`frontend/src/api.js`](frontend/src/api.js).

| Constante | Descrição | Valor |
| :--- | :--- | :--- |
| `URL_API` | URL base do back-end Spring Boot | `http://localhost:8080/api` |

---

### 📦 Instalação de Dependências

1. **Clone o repositório:**

```bash
git clone https://github.com/arturity7/laboratorio3-diaw.git
cd laboratorio3-diaw
```

2. **Instale as dependências** (o projeto tem duas partes, então cada uma instala separado):

#### Front-end (React)

```bash
cd frontend
npm install
cd ..
```

#### Back-end (Spring Boot)

```bash
cd backend
./mvnw clean install        # Windows: .\mvnw.cmd clean install
cd ..
```

---

### 💾 Inicialização do Banco de Dados (MongoDB Atlas)

1. No [MongoDB Atlas](https://cloud.mongodb.com), crie um cluster gratuito (**M0**).
2. Em **Database Access**, crie um usuário com senha.
3. Em **Network Access**, libere o seu IP (ou `0.0.0.0/0` para testes).
4. Em **Connect → Drivers → Java**, copie a URI e coloque no `backend/.env` (ver [Variáveis de Ambiente](#-variáveis-de-ambiente)).

Não é preciso criar o banco nem as coleções à mão: o MongoDB cria tudo na primeira gravação. Além disso, na **primeira execução** (banco vazio) a classe `DadosIniciais` cadastra dados de exemplo:

| O que é criado | Quantidade |
| :--- | :--- |
| Cursos | 4 (Engenharia de Software, Ciência da Computação, Sistemas de Informação, ADS) |
| Professores | 8 |
| Disciplinas | 26 |
| Alunos | 20 |
| Período de matrículas | 2027/1, já aberto, com matrículas de exemplo |

> [!NOTE]
> Para recriar os dados de exemplo, apague o banco `matriculas` no Atlas (**Browse Collections**) e reinicie o back-end.

---

### ⚡ Como Executar a Aplicação

Execute em modo de desenvolvimento em **dois terminais separados**.

#### Terminal 1: Back-end (Spring Boot)

```bash
cd backend
./mvnw spring-boot:run      # Windows (cmd/PowerShell): .\mvnw.cmd spring-boot:run
```

Espere aparecer `Started MatriculasApplication` no log. A API fica em `http://localhost:8080`.

> [!WARNING]
> Se aparecer `Port 8080 was already in use`, já existe um back-end aberto: feche o outro terminal (Ctrl+C) antes.

#### Terminal 2: Front-end (React, Vite)

```bash
cd frontend
npm run dev
```

Abra **http://localhost:5173** no navegador.

#### 👤 Usuários para teste

| Perfil | Usuário | Senha |
|--------|---------|-------|
| Secretaria | `admin` | `admin` |
| Professor | `carlos.mendes`, `fernanda.costa`, `ricardo.souza`... | `123` |
| Aluno (com matrículas) | `lucas.santos`, `camila.freitas`, `vinicius.cunha`... | `123` |
| Aluno (sem matrículas) | `julia.tavares` | `123` |

#### 🧭 Roteiro rápido para testar
1. Entre como `julia.tavares` / `123` e faça matrículas (4 obrigatórias e 2 optativas). Tente uma 5ª obrigatória: o sistema bloqueia.
2. Entre como `lucas.santos` / `123`, que já tem matrículas, e cancele uma: o valor do semestre diminui.
3. Entre como professor (`carlos.mendes` / `123`) e clique em **Ver alunos** em uma disciplina.
4. Entre como `admin` / `admin` e, na aba **Período**, clique em **Encerrar período**: disciplinas com menos de 3 alunos ficam `CANCELADA` e as outras `ATIVA`.
5. Ainda como `admin`, abra um novo período (ex: `2027/2`) e confira a aba **Cobranças**.

---

## 🚀 Deploy

O projeto ainda não está publicado. Para gerar os artefatos de produção:

```bash
# Front-end: gera a pasta frontend/dist
cd frontend
npm run build

# Back-end: gera o .jar em backend/target
cd ../backend
./mvnw clean package        # Windows: .\mvnw.cmd clean package
java -jar target/matriculas-0.0.1-SNAPSHOT.jar
```

Os arquivos de `frontend/dist` são estáticos e podem ser servidos por qualquer servidor web (Vercel, Netlify, Nginx). Para simular localmente: `npx serve frontend/dist`.

---

## 📂 Estrutura de Pastas

```
.
├── backend/                         # API Spring Boot
│   ├── .env.example                 # modelo do .env (URI do MongoDB Atlas)
│   ├── mvnw / mvnw.cmd              # Maven Wrapper
│   ├── pom.xml                      # dependências do Maven
│   └── src/main/
│       ├── resources/application.properties   # configuração do Spring e do MongoDB
│       └── java/br/pucminas/matriculas/
│           ├── config/              # CORS e dados de exemplo
│           ├── controller/          # endpoints REST
│           ├── model/               # classes do domínio
│           ├── repository/          # Spring Data MongoDB
│           └── service/             # regras de negócio
├── frontend/                        # React + Vite
│   └── src/
│       ├── api.js                   # função que chama o back-end
│       ├── App.jsx                  # escolhe o painel pelo tipo do usuário
│       ├── index.css                # estilos
│       └── pages/                   # Login, PainelAluno, PainelProfessor, PainelSecretaria
├── docs/
│   ├── diagramas/                   # diagramas UML (PlantUML)
│   └── screenshots/                 # prints das telas
├── LICENSE
└── README.md
```

---

## 🔌 Endpoints da API

| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/api/login` | Login (`{ login, senha }`) |
| GET | `/api/usuarios?tipo=ALUNO` | Lista usuários (filtro opcional por tipo) |
| POST | `/api/alunos` | Cria aluno |
| POST | `/api/professores` | Cria professor |
| POST | `/api/secretarias` | Cria usuário da secretaria |
| DELETE | `/api/usuarios/{id}` | Remove usuário |
| GET/POST | `/api/cursos` | Lista / cria cursos |
| DELETE | `/api/cursos/{id}` | Remove curso |
| GET | `/api/disciplinas?professorId=` | Lista disciplinas (com nº de inscritos) |
| POST | `/api/disciplinas` | Cria disciplina |
| DELETE | `/api/disciplinas/{id}` | Remove disciplina |
| GET | `/api/disciplinas/{id}/alunos` | Alunos matriculados na disciplina |
| GET | `/api/matriculas?alunoId=` | Matrículas do aluno |
| POST | `/api/matriculas` | Matricula (`{ alunoId, disciplinaId, tipo }`) |
| DELETE | `/api/matriculas/{id}` | Cancela matrícula |
| GET | `/api/periodo` | Período atual |
| POST | `/api/periodo/abrir` | Abre período (`{ semestre }`) |
| POST | `/api/periodo/encerrar` | Encerra período e ativa/cancela disciplinas |
| GET | `/api/cobrancas?alunoId=` | Cobranças |

---

## 🎥 Demonstração

Prints tirados do sistema rodando com o banco no MongoDB Atlas. As imagens ficam em [`docs/screenshots`](docs/screenshots).

### 🌐 Aplicação Web

| Tela | Captura de Tela |
| :---: | :---: |
| **Login** | **Painel do Aluno** |
| <img src="docs/screenshots/login.jpg" alt="Tela de login" width="400px"> | <img src="docs/screenshots/aluno.jpg" alt="Painel do aluno com matrículas e valor do semestre" width="400px"> |
| **Painel do Professor** | **Secretaria: Período de matrículas** |
| <img src="docs/screenshots/professor.jpg" alt="Painel do professor com os alunos de uma disciplina" width="400px"> | <img src="docs/screenshots/secretaria-periodo.jpg" alt="Controle do período de matrículas" width="400px"> |
| **Secretaria: Disciplinas** | **Secretaria: Cobranças** |
| <img src="docs/screenshots/secretaria-disciplinas.jpg" alt="Cadastro e lista de disciplinas" width="400px"> | <img src="docs/screenshots/secretaria-cobrancas.jpg" alt="Cobranças enviadas pelo sistema" width="400px"> |

### 💻 Exemplo de Saída no Terminal (API)

#### 1. Login com usuário e senha corretos

```bash
curl -X POST http://localhost:8080/api/login \
     -H "Content-Type: application/json" \
     -d '{"login":"julia.tavares","senha":"123"}'
```

**Saída Esperada** (a senha nunca volta na resposta):
```json
{
  "id": "6b183cb6aee04b16f88b1931",
  "nome": "Júlia Queiroz Tavares",
  "login": "julia.tavares",
  "matricula": "2025020",
  "cursoId": "6b183ca4aee04b16f88b1900",
  "tipo": "ALUNO"
}
```

#### 2. Login com senha errada

```bash
curl -X POST http://localhost:8080/api/login \
     -H "Content-Type: application/json" \
     -d '{"login":"julia.tavares","senha":"errada"}'
```

**Saída Esperada:**
```json
{
  "status": 401,
  "error": "Unauthorized",
  "message": "Login ou senha inválidos",
  "path": "/api/login"
}
```

#### 3. Consultar o período de matrículas atual

```bash
curl http://localhost:8080/api/periodo
```

**Saída Esperada:**
```json
{
  "id": "6b183cbdaee04b16f88b1932",
  "semestre": "2027/1",
  "inicio": "2026-12-08",
  "fim": null,
  "aberto": true
}
```

---

## 🧪 Testes

### Testes Unitários e de Integração
Não foram escritos testes automatizados neste laboratório (melhoria futura com **JUnit 5** + **Spring Boot Test**).

### Testes Manuais (E2E)
As regras de negócio foram testadas manualmente pela interface e pela API (cURL), seguindo o [roteiro de teste](#-roteiro-rápido-para-testar):

| # | Cenário | Resultado esperado | Resultado |
| :-: | :--- | :--- | :-: |
| 1 | Login com senha correta | Entra no painel do perfil | ✅ |
| 2 | Login com senha errada | Mensagem "Login ou senha inválidos" | ✅ |
| 3 | Aluno se matricula em 4 obrigatórias | Matrículas salvas, valor atualizado | ✅ |
| 4 | Aluno tenta a 5ª obrigatória | Bloqueado com mensagem | ✅ |
| 5 | Aluno tenta a 3ª optativa | Bloqueado com mensagem | ✅ |
| 6 | Aluno tenta disciplina de outro curso | Bloqueado ("Essa disciplina não é do seu curso") | ✅ |
| 7 | Aluno repete a mesma disciplina | Bloqueado com mensagem | ✅ |
| 8 | Matrícula com o período fechado | Bloqueado com mensagem | 🔍 conferido no código |
| 9 | Disciplina com 60 alunos | Não aceita mais matrículas | 🔍 conferido no código (`estaCheia()`) |
| 10 | Cancelar matrícula | Matrícula removida e cobrança recalculada | ✅ |
| 11 | Encerrar período | ≥ 3 alunos → `ATIVA`; menos → `CANCELADA` (sai da cobrança) | ✅ |
| 12 | Professor vê os alunos da disciplina | Lista com matrícula, nome e login | ✅ |

> ✅ = testado executando o sistema · 🔍 = regra conferida no código (difícil de reproduzir com os dados de exemplo)

---

## 🔗 Documentações utilizadas

* 📖 [Documentação do **Spring Boot**](https://docs.spring.io/spring-boot/index.html)
* 📖 [**Spring Data MongoDB**](https://docs.spring.io/spring-data/mongodb/reference/)
* 📖 [**MongoDB Atlas**](https://www.mongodb.com/docs/atlas/)
* 📖 [Documentação do **React**](https://react.dev/reference/react)
* 📖 [Guia do **Vite**](https://vite.dev/guide/)
* 📖 [**Conventional Commits**](https://www.conventionalcommits.org/pt-br/v1.0.0/)

---

## 👥 Autores

| 👤 Nome | 🖼️ Foto | :octocat: GitHub |
|---------|----------|-----------------|
| Arthur Gabriel de Oliveira Fonseca Santos | <div align="center"><img src="https://github.com/arturity7.png" width="70px" height="70px"></div> | <div align="center"><a href="https://github.com/arturity7"><img src="https://joaopauloaramuni.github.io/image/github6.png" width="50px" height="50px"></a></div> |

---

## 🤝 Contribuição

1. Faça um `fork` do projeto.
2. Crie uma branch (`git checkout -b feature/minha-feature`).
3. Faça commit das mudanças seguindo o [Conventional Commits](https://www.conventionalcommits.org/pt-br/v1.0.0/) (`git commit -m 'feat: adiciona funcionalidade X'`).
4. Faça o `push` (`git push origin feature/minha-feature`).
5. Abra um **Pull Request**.

---

## 🙏 Agradecimentos

* [**Engenharia de Software PUC Minas**](https://www.instagram.com/engsoftwarepucminas/) - pela estrutura acadêmica.
* [**Prof. Dr. João Paulo Aramuni**](https://github.com/joaopauloaramuni) - pelos ensinamentos na disciplina DIAW.

---

## 📄 Licença

Este projeto é distribuído sob a **[Licença MIT](LICENSE)**.
