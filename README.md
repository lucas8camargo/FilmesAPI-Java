# API de Cadastro de Filmes — Java Spring Boot + MySQL

API REST criada para fins de estudo, com as mesmas funcionalidades da versão em ASP.NET Core.
Permite operações de CRUD em um catálogo de filmes utilizando **Spring Boot**, **Spring Data JPA** e **MySQL** em container Docker.

FilmesAPI com .NET 8.0 e SQL Server
https://github.com/lucas8camargo/FilmesAPI

---

## Tecnologias utilizadas

| .NET (original)              | Java (este projeto)                  |
|------------------------------|--------------------------------------|
| ASP.NET Core Web API         | Spring Boot 3 + Spring Web           |
| Entity Framework Core        | Spring Data JPA + Hibernate          |
| SQL Server                   | MySQL 8                              |
| Swashbuckle (Swagger)        | Springdoc OpenAPI (Swagger UI)       |
| .NET 8                       | Java 17                              |
| NuGet                        | Maven                                |
| `dotnet run`                 | `mvn spring-boot:run`                |

---

## Funcionalidades da API

- Cadastrar um novo filme
- Listar todos os filmes
- Buscar filme por ID
- Atualizar dados de um filme
- Excluir um filme

---

## Pré-requisitos

- [Java 17+](https://adoptium.net/)
- [Maven 3.8+](https://maven.apache.org/)
- [Docker Desktop](https://www.docker.com/products/docker-desktop/)

---

## Docker — Subindo o MySQL

### 1. Baixar a imagem do MySQL 8
```bash
docker pull mysql:8.0
```

### 2. Criar e executar o container
```bash
docker run -e MYSQL_ROOT_PASSWORD=YourStrong@Passw0rd \
           -e MYSQL_DATABASE=filmes_db \
           -p 3306:3306 \
           --name mysql-filmes \
           -d mysql:8.0
```

> O banco `filmes_db` será criado automaticamente.
> A tabela `filmes` é criada pelo Hibernate na primeira execução (`ddl-auto=update`).

---

## Principais Comandos Maven

### Compilar o projeto
```bash
mvn compile
```

### Executar a API
```bash
mvn spring-boot:run
```

### Build (gera o JAR)
```bash
mvn clean package
```

### Executar o JAR gerado
```bash
java -jar target/filmes-api-0.0.1-SNAPSHOT.jar
```

---

## Acessar o Swagger UI

```
http://localhost:8080/swagger-ui.html
```

---

## Endpoints disponíveis

| Método   | Endpoint              | Descrição                     |
|----------|-----------------------|-------------------------------|
| `GET`    | `/api/filmes`         | Lista todos os filmes         |
| `GET`    | `/api/filmes/{id}`    | Busca um filme por ID         |
| `POST`   | `/api/filmes`         | Cadastra um novo filme        |
| `PUT`    | `/api/filmes/{id}`    | Atualiza um filme existente   |
| `DELETE` | `/api/filmes/{id}`    | Remove um filme               |

---

## Exemplo de JSON para criação (POST)

```json
{
  "titulo": "O Poderoso Chefão",
  "diretor": "Francis Ford Coppola",
  "anoLancamento": "24/03/1972"
}
```

**Resposta (201 Created):**
```json
{
  "id": 1,
  "titulo": "O Poderoso Chefão",
  "diretor": "Francis Ford Coppola",
  "anoLancamento": "24/03/1972",
  "dataCriacao": "03/05/2026 14:30"
}
```

> - O campo `dataCriacao` é preenchido **automaticamente** com data e hora (sem segundos).
> - O campo `anoLancamento` armazena apenas a **data** no formato `dd/MM/yyyy`.
> - Esta API **não utiliza DTOs**. Os dados são manipulados diretamente nos modelos.

---

## Estrutura do Projeto

```
filmes-api/
├── src/main/java/com/example/filmesapi/
│   ├── FilmesApiApplication.java      # Ponto de entrada (≈ Program.cs)
│   ├── config/
│   │   ├── JacksonConfig.java         # Formatação de datas JSON
│   │   └── SwaggerConfig.java         # Configuração do Swagger
│   ├── controller/
│   │   └── FilmeController.java       # Endpoints REST (≈ FilmesController.cs)
│   ├── model/
│   │   └── Filme.java                 # Entidade JPA (≈ Model + DbSet)
│   ├── repository/
│   │   └── FilmeRepository.java       # Interface JPA (≈ DbContext)
│   └── service/
│       └── FilmeService.java          # Lógica de negócio
├── src/main/resources/
│   └── application.properties         # Configurações (≈ appsettings.json)
└── pom.xml                            # Dependências Maven (≈ .csproj + NuGet)
```

---

## Comparativo de conceitos .NET → Java

| Conceito .NET                         | Equivalente Java/Spring                  |
|---------------------------------------|------------------------------------------|
| `Program.cs`                          | `FilmesApiApplication.java`              |
| `appsettings.json`                    | `application.properties`                |
| `DbContext`                           | `JpaRepository`                          |
| `[ApiController]` + `[Route]`         | `@RestController` + `@RequestMapping`    |
| `IActionResult` / `ActionResult<T>`   | `ResponseEntity<T>`                      |
| `[HttpGet]`, `[HttpPost]`...          | `@GetMapping`, `@PostMapping`...         |
| `[FromBody]`                          | `@RequestBody`                           |
| `[FromRoute]`                         | `@PathVariable`                          |
| `dotnet ef migrations add`            | `spring.jpa.hibernate.ddl-auto=update`   |
| `dotnet ef database update`           | Automático na inicialização              |
| `Swashbuckle` / Swagger               | `springdoc-openapi` / Swagger UI         |
| `NotFound()` / `Ok()` / `NoContent()` | `ResponseEntity.notFound()` / `.ok()`    |
| `DateOnly`                            | `LocalDate`                              |
| `DateTime`                            | `LocalDateTime`                          |
| `[Required]`                          | `@NotBlank` / `@NotNull`                 |
| `[JsonIgnore]`                        | `@JsonIgnore`                            |
