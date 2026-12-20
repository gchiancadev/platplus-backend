# PlatPlus Backend

Backend da plataforma **PlatPlus**, desenvolvida para o ENIAC Academy, ambiente responsável pela realização do estágio supervisionado do Centro Universitário ENIAC.

## Sobre o projeto

O PlatPlus é um sistema desenvolvido com o objetivo de auxiliar a gestão e o acompanhamento dos projetos realizados no ambiente de estágio supervisionado do ENIAC Academy.

A plataforma busca oferecer suporte aos supervisores e PMOs (*Project Management Offices*) no controle, organização e acompanhamento dos projetos, contribuindo para uma gestão mais estruturada das atividades desenvolvidas pelos estagiários.

Este repositório contém a implementação do backend da aplicação, responsável pela camada de serviços, regras de negócio e persistência de dados.

## Tecnologias utilizadas

- **Java 21**
- **Spring Boot 4.2.0**
- **Spring Web MVC**
- **Spring Data JPA**
- **PostgreSQL**
- **Flyway** — gerenciamento de migrações do banco de dados.
- **Bean Validation** — validação de dados.
- **Lombok**
- **Maven** — gerenciamento de dependências e build.

## Pré-requisitos

Antes de executar o projeto, é necessário possuir:

- JDK 21 ou superior.
- PostgreSQL.
- Git.

## Configuração e execução

### 1. Clone o repositório

```bash
git clone https://github.com/gchiancadev/platplus-backend.git
```

### 2. Acesse a pasta do projeto

```bash
cd platplus-backend
```

### 3. Configure as variáveis de ambiente

Utilize o arquivo `.env.example` como referência para configurar as variáveis necessárias:

```env
DB_URL=jdbc:postgresql://SEU_HOST:5432/postgres?sslmode=require
DB_USERNAME=SEU_USUARIO
DB_PASSWORD=SUA_SENHA
```

Configure essas variáveis no ambiente em que a aplicação será executada, de acordo com a configuração do Spring Boot.

### 4. Execute a aplicação

**Windows:**

```bash
.\mvnw.cmd spring-boot:run
```

**Linux ou macOS:**

```bash
./mvnw spring-boot:run
```

## Estrutura do projeto

```text
platplus-backend/
├── .mvn/
├── src/
├── .env.example
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Roadmap — Próximos passos

O projeto possui melhorias planejadas para ampliar sua segurança, integração com serviços externos e capacidade de comunicação.

- **Spring Security:** implementar autenticação e autorização para controlar o acesso aos recursos da aplicação.
- **Integração com Google Drive API:** permitir a integração com o Google Drive para facilitar o armazenamento e acesso aos documentos relacionados aos projetos.
- **Integração com Google Chat API:** implementar notificações automáticas para os PMOs sempre que um projeto avançar para uma nova etapa, mantendo os responsáveis informados sobre o andamento dos projetos.

## Contexto de desenvolvimento

Projeto desenvolvido no contexto do estágio supervisionado do Centro Universitário ENIAC, com aplicação voltada às necessidades de gestão do ENIAC Academy.

## Autor

**Gabryel Chianca**

- GitHub: [@gchiancadev](https://github.com/gchiancadev)
- LinkedIn: [Gabryel Chianca](https://www.linkedin.com/in/gabryelchianca/)
