# Filmoteca TheBobo's

[![Esteira CI](https://github.com/LeoSima/desktop-app-filmoteca-thebobos/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/LeoSima/desktop-app-filmoteca-thebobos/actions/workflows/ci.yml)

Aplicação desktop multiplataforma para consultar, filtrar, ordenar e gerenciar sugestões de filmes trazidas do histórico do bot, construída com **Angular**, **Spring Boot** e **Tauri**, persistindo dados em **PostgreSQL (Neon DB)**.

## ✨ Funcionalidades

- **Listagem paginada no backend e no frontend:** paginação via Spring Data JPA com seleção de itens por página (`5`, `20`, `50` e `100`, padrão `20`).
- **Filtro por nome:** busca textual por nome do filme integrada à consulta paginada.
- **Ordenação dinâmica:** ordenação ascendente e descendente por **nome**, **data da sugestão** ou **ID**.
- **Interface desktop com tema escuro:** layout em dark mode com navegação lateral, cards responsivos e feedback de carregamento/erro.
- **Arquitetura em camadas e tratamento global de erros:** separação entre Controller, Service, Repository e DTOs, com resposta padronizada de exceções.
- **Testes automatizados:** testes unitários e de camada web com JUnit 5, Mockito e Spring MVC Test (`MockMvc`).

## 🧱 Arquitetura e Tecnologias

- **Frontend:** Angular (componentes standalone, `HttpClient`, controle de fluxo moderno `@if` / `@for`).
- **Desktop Wrapper:** Tauri (empacotamento desktop e integração de janela/ícones).
- **Backend:** Java 17, Spring Boot 4.1.2, Spring Web, Spring Data JPA.
- **Banco de Dados:** PostgreSQL (hospedado no Neon DB).
- **Testes:** JUnit 5, Mockito, `spring-boot-starter-webmvc-test`.

## 📁 Estrutura do Projeto

```text
.
├── backend/            # API REST em Spring Boot (Controller, Service, Repository, DTO, Exception, Testes)
├── src/                # Aplicação frontend em Angular (componentes, serviços, assets)
├── src-tauri/          # Configuração nativa, código Rust e ícones do Tauri
├── angular.json
├── package.json
├── LICENSE
└── README.md

## 🚀 Como Executar Localmente

### Pré-requisitos
- **Java 17** e **Maven**
- **Node.js** e **npm**
- **Rust / Cargo** e dependências do **Tauri** (para rodar como aplicação desktop)
- Instância **PostgreSQL** acessível (ex.: Neon DB)

### 1. Backend (Spring Boot)
Configure as variáveis de ambiente ou propriedades locais de conexão com o banco (sem commitar credenciais reais) e inicie a API:

```bash
cd backend
./mvnw spring-boot:run
```

Para rodar os testes automatizados:

```bash
./mvnw test
```

### 2. Frontend e Desktop (Angular + Tauri)
Na raiz do repositório, instale as dependências e inicie o app:

```bash
npm install
npm run tauri dev
```

(Para rodar apenas a interface web no navegador durante o desenvolvimento, utilize `npm start` / `ng serve`.)

### 📌 Próximos Passos
- Expandir as demais seções do menu lateral (Meus Filmes, Sorteador, Grupos).
- Finalizar ajustes de ícone/empacotamento no Tauri.
- Ampliar a cobertura de testes e adicionar automação de CI no GitHub Actions.

### 📄 Licença
Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes