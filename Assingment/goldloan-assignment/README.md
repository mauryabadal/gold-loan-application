# Assignment GoldLoan

This is a Spring Boot REST API for a Gold Loan application (Assignment).
- Package: com.assignment.goldloan
- DB: H2 (in-memory)
- Auth: Basic HTTP with two demo users (admin/user)
- Swagger UI: /swagger-ui.html

## Run
1. Java 17 and Maven installed.
2. mvn clean package
3. mvn spring-boot:run

Swagger: http://localhost:8080/swagger-ui.html
H2 Console: http://localhost:8080/h2-console (jdbc:h2:mem:goldloandb, user=sa)

## Git
Initialize and push:
```bash
git init
git add .
git commit -m "Initial commit - Assignment GoldLoan"
# create repo on GitHub and add remote, then:
git remote add origin <URL>
git branch -M main
git push -u origin main
```
