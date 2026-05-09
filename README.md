# kino-catalog-api

Projeto integrador da disciplina de Programação de Sistemas II. A ideia foi construir uma API REST de catálogo de cinema usando Spring Boot, integrando com a API do TMDB pra buscar filmes reais.

## O que o projeto faz

- Importa filmes diretamente da TMDB pelo ID
- Lista filmes populares em tempo real
- Permite cadastrar usuários e fazer avaliações de filmes
- Tem uma lista de desejos por usuário
- Interface web própria pra interagir com tudo isso (sem precisar do Swagger)

## Tecnologias usadas

- Java 17
- Spring Boot 3.3
- Spring Data JPA + Hibernate
- Banco de dados H2 (arquivo local)
- API externa: [TMDB](https://www.themoviedb.org/documentation/api)
- Swagger/OpenAPI pra documentação dos endpoints
- HTML + JS puro no frontend

## Como rodar

**Pré-requisitos:** Java 17+ e Maven instalados.

```bash
git clone https://github.com/seu-usuario/kino-catalog-api.git
cd kino-catalog-api
./mvnw spring-boot:run
```

Depois é só acessar `http://localhost:8080` no navegador.

O console do H2 fica em `http://localhost:8080/h2-console` e a documentação dos endpoints em `http://localhost:8080/swagger-ui/index.html`.

## Estrutura do projeto

```
src/main/java/com/luizfilipe/kino/
├── client/       # integração com a API do TMDB
├── config/       # configurações do Swagger e RestTemplate
├── controller/   # endpoints REST
├── dto/          # objetos de request e response
├── model/        # entidades do banco de dados
├── repository/   # acesso ao banco
└── service/      # lógica de negócio
```

## Modelo de dados

O banco tem 5 tabelas: `filmes`, `diretores`, `usuarios`, `avaliacoes` e `lista_desejos`.

## Endpoints principais

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/filmes/populares` | Lista filmes populares da TMDB |
| POST | `/api/filmes/importar/{tmdbId}` | Importa um filme da TMDB e salva localmente |
| GET | `/api/filmes` | Lista todos os filmes salvos |
| POST | `/api/usuarios` | Cadastra um usuário |
| POST | `/api/avaliacoes` | Registra uma avaliação |
| POST | `/api/lista-desejos` | Adiciona filme à lista de desejos |

---

Feito por Luiz Filipe Batista — Projeto Integrador, Programação de Sistemas II
