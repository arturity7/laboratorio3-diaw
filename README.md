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

![Java](https://img.shields.io/badge/Java-25-007ec6?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.10-007ec6?style=for-the-badge&logo=springboot&logoColor=white) ![Maven](https://img.shields.io/badge/Maven-wrapper-007ec6?style=for-the-badge&logo=apachemaven&logoColor=white) ![React](https://img.shields.io/badge/React-19-007ec6?style=for-the-badge&logo=react&logoColor=white) ![Vite](https://img.shields.io/badge/Vite-8-007ec6?style=for-the-badge&logo=vite&logoColor=white) ![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-007ec6?style=for-the-badge&logo=mongodb&logoColor=white) ![Versão](https://img.shields.io/badge/Versão-v1.0.0-blue?style=for-the-badge) ![GitHub last commit](https://img.shields.io/github/last-commit/arturity7/laboratorio3-diaw?style=for-the-badge&logo=clockify)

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
* 📖 **Diagramas UML:** [`docs/diagramas`](docs/diagramas)
* 🔌 **API:** lista de endpoints na seção [Endpoints da API](#-endpoints-da-api)

---

## 📝 Sobre o Projeto

Uma universidade quer informatizar o seu sistema de matrículas. A secretaria monta o currículo de cada semestre e mantém as informações de disciplinas, professores e alunos.

Regras principais:

- Cada **curso** tem nome, número de créditos e várias disciplinas.
- O aluno pode se matricular em **4 disciplinas obrigatórias** (1ª opção) e **2 optativas**, somente do **seu curso**.
- As matrículas só podem ser feitas ou canceladas **durante o período de matrículas**.
- Uma disciplina só fica **ativa** se tiver **pelo menos 3 alunos** no fim do período; senão é **cancelada**.
- Cada disciplina tem no máximo **60 alunos**; quando chega nesse número, as matrículas são encerradas.
- Quando o aluno se matricula, o **sistema de cobranças** é notificado.
- O professor pode ver os alunos matriculados nas suas disciplinas.
- Todos os usuários entram com **login e senha**.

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

### 💻 Front-end
* **Biblioteca:** React 19
* **Build Tool:** Vite
* **Linguagem:** JavaScript
* **Estilização:** CSS puro

### 🖥️ Back-end
* **Linguagem:** Java 25
* **Framework:** Spring Boot 4.0.10 (Web MVC + Spring Data MongoDB)
* **Build:** Apache Maven (Maven Wrapper incluso)
* **Banco de Dados:** MongoDB Atlas
* **Autenticação:** login com senha criptografada (BCrypt do `spring-security-crypto`)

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
- JDK 25 (ou mais novo)
- Node.js 20+ e npm
- Uma conta no [MongoDB Atlas](https://www.mongodb.com/atlas) com um cluster criado

> Não precisa instalar o Maven, o projeto já vem com o Maven Wrapper (`mvnw`).

### 🔑 Variáveis de Ambiente

O back-end lê a URI do banco da variável `MONGODB_URI`. O jeito mais fácil é copiar o modelo `backend/.env.example` para `backend/.env` e colocar a sua URI do Atlas. O `.env` está no `.gitignore`, então a senha não vai para o GitHub.

```bash
cd backend
cp .env.example .env        # Windows (PowerShell): copy .env.example .env
```

Conteúdo do `backend/.env`:

```properties
MONGODB_URI=mongodb+srv://USUARIO:SENHA@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority
```

Também dá para definir a variável direto no terminal, sem arquivo:

```bash
# PowerShell
$env:MONGODB_URI="mongodb+srv://USUARIO:SENHA@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority"

# Git Bash / Linux
export MONGODB_URI="mongodb+srv://USUARIO:SENHA@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority"
```

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `MONGODB_URI` | URI de conexão do MongoDB Atlas | `mongodb+srv://usuario:senha@cluster0.xxxxx.mongodb.net/` |

- O nome do banco (`matriculas`) já está no `application.properties`, então não precisa colocar na URI.
- Use uma senha sem `@ : / ? #`, porque esses caracteres quebram a URI.
- No Atlas, libere o seu IP em **Network Access**.
- Se a variável não existir, o sistema tenta usar um MongoDB local (`mongodb://localhost:27017/matriculas`).

O front-end não usa variáveis de ambiente: a URL da API (`http://localhost:8080/api`) fica em `frontend/src/api.js`.

### 📦 Instalação de Dependências

```bash
git clone https://github.com/arturity7/laboratorio3-diaw.git
cd laboratorio3-diaw

# Front-end
cd frontend
npm install
cd ..

# Back-end
cd backend
./mvnw clean install      # Windows: .\mvnw.cmd clean install
cd ..
```

### ⚡ Como Executar a Aplicação

São dois terminais abertos ao mesmo tempo: um para o back-end e outro para o front-end.

**Resumo:**
1. Crie o `backend/.env` com a sua `MONGODB_URI` (ver acima).
2. Terminal 1: `cd backend` e `.\mvnw.cmd spring-boot:run`.
3. Espere aparecer `Started MatriculasApplication` no log.
4. Terminal 2: `cd frontend`, `npm install` e `npm run dev`.
5. Abra `http://localhost:5173` e entre com `admin` / `admin`.

#### Terminal 1: Back-end (Spring Boot)

```bash
cd backend
./mvnw spring-boot:run      # no Windows (cmd/PowerShell): .\mvnw.cmd spring-boot:run
```

Sobe em `http://localhost:8080`. Se aparecer `Port 8080 was already in use`, é porque já tem um back-end aberto: feche o outro terminal (Ctrl+C) antes. Na primeira execução (banco vazio) o sistema cria dados de exemplo: 4 cursos, 8 professores, 26 disciplinas, 20 alunos e o período **2027/1** já aberto com algumas matrículas.

| Perfil | Usuário | Senha |
|--------|---------|-------|
| Secretaria | `admin` | `admin` |
| Professor | `carlos.mendes`, `fernanda.costa`, `ricardo.souza`... | `123` |
| Aluno | `lucas.santos`, `camila.freitas`, `vinicius.cunha`... | `123` |
| Aluno sem matrícula | `julia.tavares` | `123` |

> Para recriar os dados de exemplo, apague o banco `matriculas` e reinicie o back-end.

#### Terminal 2: Front-end (React, Vite)

```bash
cd frontend
npm install
npm run dev
```

Abra `http://localhost:5173`.

#### Roteiro rápido para testar
1. Entre como `julia.tavares` / `123` e faça matrículas (4 obrigatórias e 2 optativas). Tente uma 5ª obrigatória.
2. Entre como `lucas.santos` / `123`, que já tem matrículas, e cancele uma: o valor do semestre diminui.
3. Entre como um professor (ex: `carlos.mendes` / `123`) e veja os alunos de cada disciplina.
4. Entre como `admin` / `admin` e **encerre o período**: disciplinas com menos de 3 alunos ficam canceladas.
5. Ainda como `admin`, abra um novo período (ex: `2027/2`).

---

## 🚀 Deploy

O projeto ainda não está publicado. Para gerar os artefatos de produção:

```bash
# Front-end: gera a pasta frontend/dist
cd frontend
npm run build

# Back-end: gera o .jar em backend/target
cd ../backend
./mvnw clean package
java -jar target/matriculas-0.0.1-SNAPSHOT.jar
```

---

## 📂 Estrutura de Pastas

```
.
├── backend/                         # API Spring Boot
│   ├── pom.xml
│   └── src/main/java/br/pucminas/matriculas/
│       ├── config/                  # CORS e dados de exemplo
│       ├── controller/              # endpoints REST
│       ├── model/                   # classes do domínio
│       ├── repository/              # Spring Data MongoDB
│       └── service/                 # regras de negócio
├── frontend/                        # React + Vite
│   └── src/
│       ├── api.js                   # função que chama o back-end
│       ├── App.jsx                  # escolhe o painel pelo tipo do usuário
│       └── pages/                   # Login, PainelAluno, PainelProfessor, PainelSecretaria
├── docs/diagramas/                  # diagramas UML (PlantUML)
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

| Tela | Descrição |
| :--- | :--- |
| **Login** | Entrada com usuário e senha para os três perfis. |
| **Painel do Aluno** | Resumo (curso, período, obrigatórias/optativas, valor) e matrícula nas disciplinas do curso. |
| **Painel do Professor** | Disciplinas do professor e lista de alunos matriculados. |
| **Painel da Secretaria** | Abas de Período, Cursos, Disciplinas, Alunos, Professores e Cobranças. |

> Capturas de tela serão adicionadas após a apresentação final.

---

## 🧪 Testes

Os testes foram feitos manualmente seguindo o [roteiro de teste](#roteiro-rápido-para-testar), cobrindo:
- login com senha certa e errada;
- limite de 4 obrigatórias e 2 optativas;
- bloqueio de disciplina de outro curso, disciplina lotada e matrícula repetida;
- matrícula fora do período;
- encerramento do período (ativa com ≥ 3 alunos, cancela com menos);
- recálculo da cobrança.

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

| 👤 Nome | :octocat: GitHub |
|---------|-----------------|
| Arthur Gabriel de Oliveira Fonseca Santos | [@arturity7](https://github.com/arturity7) |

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

Este projeto é distribuído sob a **Licença MIT**.
