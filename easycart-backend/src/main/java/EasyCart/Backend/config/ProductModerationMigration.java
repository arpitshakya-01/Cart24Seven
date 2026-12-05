package EasyCart.Backend.config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

@Configuration
public class ProductModerationMigration {
    @Bean
    @Order(0)
    ApplicationRunner productModerationColumns(DataSource dataSource) {
        return args -> {
            try (Connection connection = dataSource.getConnection()) {
                if (!hasColumn(connection, "moderation_status")) {
                    try (var statement = connection.createStatement()) {
                        statement.executeUpdate("ALTER TABLE products ADD COLUMN moderation_status VARCHAR(24) NOT NULL DEFAULT 'PENDING'");
                        statement.executeUpdate("UPDATE products SET moderation_status='APPROVED' WHERE hsn_verified=b'1'");
                    }
                }
                if (!hasColumn(connection, "deleted_by_admin")) {
                    try (var statement = connection.createStatement()) {
                        statement.executeUpdate("ALTER TABLE products ADD COLUMN deleted_by_admin BIT(1) NOT NULL DEFAULT b'0'");
                    }
                }
                if (!hasColumn(connection, "deleted")) {
                    try (var statement = connection.createStatement()) {
                        statement.executeUpdate("ALTER TABLE products ADD COLUMN deleted BIT(1) NOT NULL DEFAULT b'0'");
                        statement.executeUpdate("UPDATE products SET deleted=b'1' WHERE deleted_by_admin=b'1'");
                    }
                }
            }
        };
    }

    private boolean hasColumn(Connection connection, String column) throws SQLException {
        try (ResultSet columns = connection.getMetaData().getColumns(connection.getCatalog(), null, "products", column)) {
            if (columns.next()) return true;
        }
        try (ResultSet columns = connection.getMetaData().getColumns(connection.getCatalog(), null, "PRODUCTS", column)) {
            return columns.next();
        }
    }
}
