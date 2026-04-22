# JUnit5-PostgreSQL-Docker-GitHubActions

## Описание

Учебный проект для демонстрации **тестирования базы данных** с использованием **JUnit 5**, **Testcontainers** и **PostgreSQL**.

Проект демонстрирует:
- ✅ Поднятие реальной PostgreSQL в Docker через Testcontainers
- ✅ CRUD операции с пользователями (JDBC)
- ✅ Транзакционный подход (rollback после каждого теста)
- ✅ Интеграцию с GitHub Actions и Allure отчетом

## Технологии

| Технология | Назначение |
|------------|------------|
| Java 17 | Язык программирования |
| JUnit 5 | Фреймворк для тестирования |
| Testcontainers | Запуск PostgreSQL в Docker |
| PostgreSQL | Реляционная база данных |
| JDBC | Взаимодействие с БД |
| Maven | Сборка проекта |
| GitHub Actions | CI/CD |
| Allure | Отчеты о тестировании |

## Запуск тестов локально

```bash
mvn clean test

---

## Структура проекта

```text
src/
├── main/java/com/example/
│   ├── models/User.java
│   └── repository/
│       ├── UserRepository.java
│       └── UserRepositoryImpl.java
└── test/java/
    ├── base/DbBaseTest.java
    └── repository/UserRepositoryTest.java