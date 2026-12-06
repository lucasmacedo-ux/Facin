
<div align="center">

<img src="src/main/resources/static/img/logo-facin.png" alt="FACIN" width="240">

# FACIN — Fácil Informação

**Sistema de cadastro e gerenciamento de dados acadêmicos**

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.5-6DB33F)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Interface-005F0F)
![Spring Security](https://img.shields.io/badge/Spring_Security-Segurança-6DB33F)
![Status](https://img.shields.io/badge/Status-Versão_Acadêmica_Concluída-success)

Sistema web de cadastro digital e gerenciamento de dados de alunos, desenvolvido no âmbito do Projeto Extensionista Integrador II da UNITINS, em parceria com a Universidade Federal do Tocantins (UFT).

</div>

---

## 📋 Identificação do projeto

| Item | Descrição |
|---|---|
| **Projeto** | FACIN (Fácil Informação) |
| **Instituição de ensino** | Universidade Estadual do Tocantins — UNITINS |
| **Instituição parceira** | Universidade Federal do Tocantins — UFT |
| **Curso** | Tecnologia em Análise e Desenvolvimento de Sistemas |
| **Disciplina** | Projeto Extensionista Integrador II |
| **Integrante** | Lucas Macedo Leal |
| **Modalidade** | Desenvolvimento individual |
| **Período** | 2026/2 |
| **Status** | Versão acadêmica concluída |

## 📌 Problema atendido

O projeto surgiu a partir da identificação de dificuldades relacionadas ao cadastro manual de alunos, realizado por meio de formulários em papel.

Esse processo pode tornar o cadastramento lento, sujeito a erros de preenchimento, difícil de consultar e vulnerável à perda ou ao extravio de documentos.

O FACIN propõe a digitalização desse processo, contribuindo para a organização das informações, a redução do retrabalho e a melhoria do gerenciamento dos dados acadêmicos.

## 🎯 Objetivo da solução

Digitalizar o cadastro de alunos, permitindo que cada estudante registre e atualize seus próprios dados por meio de uma aplicação web, com armazenamento em banco de dados relacional e acesso controlado pelo administrador.

### Objetivos específicos

- Reduzir a dependência de formulários físicos.
- Facilitar o cadastro e a atualização de informações.
- Centralizar os dados dos alunos.
- Implementar mecanismos de autenticação e autorização.
- Restringir o acesso às informações conforme o perfil do usuário.
- Facilitar a consulta e o gerenciamento administrativo.
- Reduzir riscos relacionados ao acesso indevido aos dados.
- Aplicar os conhecimentos adquiridos durante o curso.

## ⚙️ Funcionalidades

### Perfil do aluno

- [x] Pré-cadastro com e-mail institucional.
- [x] Geração de código de verificação de seis dígitos.
- [x] Confirmação da conta e definição de senha.
- [x] Autenticação individual.
- [x] Cadastro de dados pessoais.
- [x] Cadastro de informações de filiação.
- [x] Cadastro de informações de formação.
- [x] Cadastro de informações de contato.
- [x] Atualização dos próprios dados.
- [x] Validação de CPF e campos obrigatórios.
- [x] Controle de duplicidade de informações.
- [x] Encerramento da sessão.

### Perfil do administrador

- [x] Autenticação administrativa.
- [x] Painel de gerenciamento.
- [x] Listagem dos alunos cadastrados.
- [x] Pesquisa por nome.
- [x] Visualização detalhada dos cadastros.
- [x] Mascaramento do CPF na listagem.
- [x] Exclusão de cadastros com confirmação.
- [x] Restrição de acesso por perfil.
- [x] Encerramento da sessão.

### Recursos gerais

- [x] Persistência de dados em MySQL.
- [x] Validação de informações no servidor.
- [x] Armazenamento de senhas com hash BCrypt.
- [x] Controle de acesso baseado em papéis (RBAC).
- [x] Interface visual padronizada.
- [x] Mensagens de validação e feedback ao usuário.
- [x] Configuração de credenciais por variáveis de ambiente.
- [x] Versionamento do código-fonte.

## 🔄 Fluxo principal

```mermaid
flowchart TD
    A[Acesso ao FACIN] --> B{Possui conta?}
    B -->|Não| C[Pré-cadastro institucional]
    C --> D[Geração do código de verificação]
    D --> E[Confirmação do código e definição de senha]
    E --> F[Login]
    B -->|Sim| F
    F --> G{Perfil autenticado}
    G -->|Aluno| H[Cadastro individual]
    G -->|Administrador| I[Painel administrativo]
    H --> J[Validação dos dados]
    J --> K[(MySQL)]
    I --> L[Consulta e gerenciamento]
    L --> K

    classDef verde fill:#176b45,color:#fff,stroke:#104c32
    class A,F,H,I verde
```

## 🛠️ Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 17 | Linguagem principal do backend |
| Spring Boot 3.3.5 | Desenvolvimento e configuração da aplicação |
| Spring Web | Controladores e requisições HTTP |
| Spring Data JPA | Persistência e acesso ao banco de dados |
| Hibernate | Mapeamento objeto-relacional |
| Spring Validation | Validação dos dados |
| Spring Security | Autenticação e autorização |
| BCrypt | Proteção de senhas e códigos de verificação |
| SecureRandom | Geração de códigos aleatórios |
| MySQL | Banco de dados relacional |
| Thymeleaf | Renderização dinâmica das interfaces |
| HTML5 | Estrutura das páginas |
| CSS3 | Estilização e identidade visual |
| JavaScript | Interações e comportamentos da interface |
| Maven | Gerenciamento de dependências e compilação |
| SLF4J | Registro de informações da aplicação |
| Git | Controle de versão |
| GitHub | Hospedagem e disponibilização do código-fonte |

## 🏗️ Arquitetura do sistema

O FACIN utiliza uma arquitetura web baseada no padrão MVC (Model-View-Controller), com separação de responsabilidades entre apresentação, controle, serviços, segurança e persistência.

```mermaid
flowchart TD
    A[Navegador do usuário] --> B[HTML, CSS, JavaScript e Thymeleaf]
    B --> C[Spring Security]
    C --> D[Controllers]
    D --> E[Services]
    D --> F[Repositories]
    E --> F
    F --> G[JPA e Hibernate]
    G --> H[(MySQL)]

    classDef verde fill:#176b45,color:#fff,stroke:#104c32
    class C,D,E verde
```

### Estrutura do projeto

```text
Facin/
├── src/main/
│   ├── java/br/unitins/facin/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── security/
│   │   ├── service/
│   │   └── FacinApplication.java
│   └── resources/
│       ├── static/
│       │   ├── css/
│       │   └── img/
│       ├── templates/
│       │   ├── admin/
│       │   ├── cadastro.html
│       │   ├── login.html
│       │   ├── pre-cadastro.html
│       │   └── verificar.html
│       └── application.properties
├── .gitignore
├── pom.xml
└── README.md
```

### Modelo de dados

O banco de dados possui três entidades principais:

| Entidade | Responsabilidade |
|---|---|
| Conta | Gerenciamento das credenciais e da verificação da conta do aluno |
| Aluno | Armazenamento das informações cadastrais |
| Administrador | Gerenciamento das credenciais administrativas |

A separação entre conta e cadastro permite organizar as informações de autenticação independentemente dos dados pessoais do aluno.

## 🖥️ Interfaces do sistema

| Interface | Finalidade |
|---|---|
| Login | Autenticação de alunos e administradores |
| Pré-cadastro | Registro inicial do e-mail institucional |
| Verificação | Confirmação do código e criação da senha |
| Cadastro individual | Inserção e atualização dos dados do aluno |
| Painel administrativo | Listagem, pesquisa e gerenciamento |
| Detalhes do aluno | Consulta das informações cadastradas |

A identidade visual foi aprimorada ao longo do desenvolvimento, buscando proporcionar maior clareza, consistência e facilidade de utilização.

## 🔐 Segurança e privacidade

A segurança constitui um dos principais aspectos do FACIN.

### Autenticação e autorização

- Autenticação utilizando Spring Security.
- Controle de acesso baseado nos perfis `ROLE_ADMIN` e `ROLE_ALUNO`.
- Restrição das rotas administrativas.
- Restrição do acesso do aluno ao próprio cadastro.
- Redirecionamento conforme o perfil autenticado.
- Proteção CSRF disponibilizada pelo Spring Security.

### Proteção das credenciais

- Armazenamento de senhas utilizando hash BCrypt.
- Geração de códigos de verificação com SecureRandom.
- Armazenamento dos códigos de verificação em formato de hash.
- Código de verificação com validade de dez minutos.
- Limite de cinco tentativas por código.
- Intervalo mínimo de sessenta segundos para reenvio.
- Validação de requisitos mínimos de senha.

### Proteção dos dados

- Validação das informações no servidor.
- Controle de duplicidade de CPF e e-mail.
- Mascaramento do CPF na listagem administrativa.
- Utilização de variáveis de ambiente para credenciais.
- Confirmação antes da exclusão de cadastros.

### Boas práticas

- Não versionar senhas, tokens ou chaves de acesso.
- Não publicar dados pessoais reais no repositório.
- Utilizar dados fictícios durante testes e demonstrações.
- Manter configurações sensíveis fora do controle de versão.

## 📧 Verificação institucional e ambiente demonstrativo

O FACIN possui um mecanismo de pré-cadastro baseado em e-mail institucional, utilizando por padrão o domínio `@mail.uft.edu.br`.

Para fins de demonstração acadêmica e redução dos custos operacionais, o envio dos códigos de verificação é simulado por meio do console do servidor.

A lógica de geração, armazenamento, expiração e validação dos códigos está implementada.

O mecanismo de entrega foi desenvolvido de maneira desacoplada, utilizando a interface `EnviadorDeCodigo` e sua implementação `EnviadorConsole`.

Essa abordagem permite substituir o mecanismo demonstrativo por um serviço real de envio de e-mails em uma futura implantação, sem a necessidade de reformular todo o fluxo de pré-cadastro.

> **Nota:** o ambiente demonstrativo não comprova a titularidade real do endereço de e-mail informado. A integração com um serviço institucional de envio deverá ser realizada antes de uma implantação em produção.

## 🚀 Como executar

### Pré-requisitos

- JDK 17 ou superior compatível.
- Apache Maven.
- MySQL instalado e em execução.
- Git.
- Navegador web.

### 1. Clonar o repositório

```bash
git clone https://github.com/lucasmacedo-ux/Facin.git
cd Facin
```

### 2. Configurar o banco de dados e o administrador

As credenciais devem ser configuradas por variáveis de ambiente.

#### Windows — PowerShell

```powershell
$env:DB_USER="seu_usuario"
$env:DB_PASSWORD="sua_senha"
$env:ADMIN_USER="nome_do_admin"
$env:ADMIN_PASSWORD="senha_do_admin"
```

#### Linux ou macOS

```bash
export DB_USER=seu_usuario
export DB_PASSWORD=sua_senha
export ADMIN_USER=nome_do_admin
export ADMIN_PASSWORD=senha_do_admin
```

O sistema utiliza por padrão um banco de dados chamado `facin`, com conexão local na porta 3306.

A URL de conexão também pode ser personalizada pela variável `DB_URL`.

O Hibernate realiza a criação ou atualização das tabelas durante a inicialização da aplicação.

### 3. Executar a aplicação

```bash
mvn spring-boot:run
```

### 4. Acessar o sistema

| Página | Endereço |
|---|---|
| Login | http://localhost:8080/login |
| Pré-cadastro | http://localhost:8080/pre-cadastro |
| Cadastro individual | http://localhost:8080/cadastro |
| Painel administrativo | http://localhost:8080/admin |

As páginas protegidas exigem autenticação e o perfil correspondente.

Durante a demonstração do pré-cadastro, o código de verificação deverá ser consultado no console do servidor.

## 📈 Evolução do projeto

O FACIN foi desenvolvido de maneira incremental durante o semestre.

| Etapa | Desenvolvimento |
|---|---|
| Incremento I | Cadastro de alunos, validação e persistência |
| Incremento II | Autenticação administrativa e painel de gerenciamento |
| Testes e avaliação | Identificação de dificuldades e oportunidades de melhoria |
| Aprimoramento | Pré-cadastro, contas individuais e melhorias de segurança |
| Consolidação | Reformulação visual e organização da versão acadêmica final |

As melhorias foram orientadas pelas necessidades identificadas durante o desenvolvimento e pelas sugestões recebidas na avaliação externa.

## 🧪 Testes e validação

Ao longo do desenvolvimento, foram realizadas avaliações funcionais da solução, considerando o preenchimento dos formulários, a validação das informações, o acesso ao sistema e o gerenciamento dos cadastros.

A avaliação externa foi formalmente registrada por meio de um instrumento de validação institucional.

## 🤝 Validação externa — UFT

Em 04 de dezembro de 2026, foi registrada a avaliação do FACIN junto ao setor administrativo do Campus Graciosa da Universidade Federal do Tocantins.

### Resultados registrados

| Critério | Avaliação |
|---|---|
| Facilidade de uso | Muito fácil |
| Clareza das funcionalidades | Sim |
| Atendimento às necessidades do setor | Totalmente |
| Funcionamento geral | Muito bom |
| Organização dos dados | Sim |
| Dificuldades relatadas | Nenhuma relevante |

### Feedbacks recebidos

- Aprimoramento da identidade visual.
- Implementação de pré-cadastro.
- Aprimoramento da autenticação administrativa.
- Melhorias gerais de segurança.
- Correção de eventuais erros identificados.

O instrumento de validação foi assinado pelo responsável pelo teste e pelo coordenador da instituição parceira.

O documento original permanece preservado separadamente para fins de comprovação acadêmica.

A avaliação representa o reconhecimento da solução no contexto analisado, não constituindo autorização automática para implantação na infraestrutura institucional.

## 🎓 Integração dos conhecimentos acadêmicos

O desenvolvimento do FACIN permitiu integrar conhecimentos de diferentes áreas do curso de Tecnologia em Análise e Desenvolvimento de Sistemas:

- Programação orientada a objetos.
- Desenvolvimento de aplicações web.
- Banco de dados.
- Engenharia de software.
- Segurança da informação.
- Qualidade de software.
- Gestão de projetos.
- Controle de versão.
- Interação humano-computador.

## 🔮 Possibilidades de evolução

Embora a versão acadêmica esteja concluída, o projeto permite futuras expansões:

- Integração com serviço real de envio de e-mails.
- Recuperação de senha.
- Autenticação em dois fatores.
- Implementação de CAPTCHA.
- Ampliação dos testes automatizados.
- Registro de auditoria administrativa.
- Implantação em infraestrutura institucional.
- Adequação dos controles de segurança e privacidade ao ambiente de produção.

Esses recursos representam possibilidades de evolução e não fazem parte necessariamente do escopo da versão acadêmica atual.

## 📦 Status do projeto

🟢 **Versão acadêmica concluída — dezembro de 2026.**

O código-fonte encontra-se disponibilizado neste repositório para fins acadêmicos, demonstração e avaliação da solução desenvolvida.

A implantação em ambiente institucional de produção depende de configurações, avaliações e autorizações adicionais.

## 👨‍💻 Autor

**Lucas Macedo Leal**

Tecnologia em Análise e Desenvolvimento de Sistemas

Universidade Estadual do Tocantins — UNITINS

Projeto Extensionista Integrador II — 2026/2

[GitHub](https://github.com/lucasmacedo-ux)

---

<div align="center">

**FACIN — Fácil Informação**

Desenvolvido com dedicação à inovação, à organização das informações e à melhoria dos processos acadêmicos.

2026

</div>

