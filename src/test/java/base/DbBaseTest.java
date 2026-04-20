package base;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testcontainers.containers.PostgreSQLContainer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DbBaseTest {

    private static final Logger log = LoggerFactory.getLogger(DbBaseTest.class);

    // Объявляем контейнер как статическое поле
    protected static final PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15")
            .withReuse(true); // withReuse(true): переиспользовать контейнер между запусками тестов

    protected Connection connection;

    // Статический блок: запускается один раз при загрузке класса
    static {
        postgres.start();
        log.info("PostgreSQL контейнер запущен: {}", postgres.getJdbcUrl());
    }

    @BeforeAll
    public static void setUpContainer() {
        // Дополнительная логика перед всеми тестами, если нужна
        // Контейнер уже запущен в static блоке выше
    }

    @AfterAll
    public static void stopContainer() {
        if (postgres != null && postgres.isRunning()) {
            // Если используешь withReuse(true), stop() может не убивать контейнер полностью,
            // а просто помечать его как остановленный для reuse.
            // Для чистоты можно оставить, но с reuse это опционально.
            postgres.stop();
        }
    }

    @BeforeEach
    public void setUp() throws SQLException {
        // Получаем новое соединение для каждого теста
        connection = DriverManager.getConnection(
                postgres.getJdbcUrl(),
                postgres.getUsername(),
                postgres.getPassword()
        );
        connection.setAutoCommit(false); // Отключаем автокоммит, чтобы делать rollback после теста
        createTable(); // Создаем таблицу перед каждым тестом
    }

    @AfterEach
    public void tearDown() throws SQLException {
        if (connection != null) {
            connection.rollback(); // Откатываем все изменения, сделанные в тесте
            connection.close();    // Закрываем соединение
        }
    }

    protected void executeSql(String sql) throws SQLException {
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        }
    }

    private void createTable() throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS users (
                id SERIAL PRIMARY KEY,
                email VARCHAR(255) NOT NULL UNIQUE,
                password VARCHAR(255),
                first_name VARCHAR(100),
                last_name VARCHAR(100),
                phone VARCHAR(20),
                active BOOLEAN DEFAULT TRUE,
                created_at TIMESTAMP,
                updated_at TIMESTAMP
            )
        """;
        executeSql(sql);
    }
}