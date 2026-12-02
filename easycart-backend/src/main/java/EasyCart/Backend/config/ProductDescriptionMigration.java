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
public class ProductDescriptionMigration {
    private static final int DESCRIPTION_MAX_LENGTH = 2000;

    @Bean
    @Order(0)
    ApplicationRunner expandProductDescription(DataSource dataSource) {
        return args -> {
            try (Connection connection = dataSource.getConnection()) {
                int currentLength = getDescriptionColumnLength(connection);
                if (currentLength > 0 && currentLength < DESCRIPTION_MAX_LENGTH) {
                    try (var statement = connection.createStatement()) {
                        statement.executeUpdate("ALTER TABLE products MODIFY COLUMN description VARCHAR(2000) NULL");
                    }
                }
            }
        };
    }

    private int getDescriptionColumnLength(Connection connection) throws SQLException {
        try (ResultSet columns = connection.getMetaData().getColumns(connection.getCatalog(), null, "products", "description")) {
            if (columns.next()) return columns.getInt("COLUMN_SIZE");
        }
        try (ResultSet columns = connection.getMetaData().getColumns(connection.getCatalog(), null, "PRODUCTS", "DESCRIPTION")) {
            return columns.next() ? columns.getInt("COLUMN_SIZE") : 0;
        }
    }
}
