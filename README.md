# Livraria MVP — CRUD com Spring Boot, Thymeleaf, JdbcTemplate e H2

Projeto completo baseado na Apostila do Projeto MVP (IFTM — Prof. Edson Angoti Júnior).

## Como executar
1. Extraia o ZIP e abra a pasta `livraria/` no **VS Code** (com *Extension Pack for Java* e *Spring Boot Extension Pack*) ou no **IntelliJ IDEA**.
2. Execute a classe `br.edu.iftm.livraria.LivrariaApplication` pela IDE (ou rode `mvn spring-boot:run` se tiver o Maven instalado).
3. Acesse:
   - Aplicação: http://localhost:8080
   - Console H2: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:livrariadb`, User: `sa`, Password em branco).
