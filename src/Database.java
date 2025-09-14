import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    // PostgreSQL bağlantısı (host/port/db adını, istifadəçi/parolu öz sisteminizə uyğunlaşdırın)
    private static final String URL = "jdbc:postgresql://localhost:5432/appdb";
    private static final String USER = "app_user";
    private static final String PASS = "strong_password";

    static {
        try {
            // Driver-in classpath-da olduğuna əmin olmaq üçün (fail-fast)
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("PostgreSQL JDBC driver tapılmadı. 'org.postgresql:postgresql' əlavə edin.", e);
        }
    }

    // Tətbiq startında table yaratmaq üçün
    public static void init() {
        try (Connection conn = getConnection();
             Statement st = conn.createStatement()) {

            st.execute("""
                CREATE TABLE IF NOT EXISTS users (
                    id BIGSERIAL PRIMARY KEY,
                    name VARCHAR(255) NOT NULL,
                    email VARCHAR(255) NOT NULL UNIQUE
                )
                """);
        } catch (SQLException e) {
            throw new RuntimeException("DB init failed: " + e.getMessage(), e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}