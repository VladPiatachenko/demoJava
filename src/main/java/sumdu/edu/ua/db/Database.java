package sumdu.edu.ua.db;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.Properties;

public class Database {

    public static Connection getConnection()
            throws SQLException, IOException {

        Properties properties = new Properties();

        try (InputStream input = Database.class
                .getResourceAsStream("/db.properties")) {

            if (input == null) {
                throw new IOException("db.properties not found");
            }

            properties.load(input);
        }

        return DriverManager.getConnection(
                properties.getProperty("db.url"),
                properties.getProperty("db.user"),
                properties.getProperty("db.password")
        );
    }

    public static void init(Connection connection)
            throws SQLException, IOException {

        try (InputStream input = Database.class
                .getResourceAsStream("/schema.sql")) {

            if (input == null) {
                throw new IOException("schema.sql not found");
            }

            String sql = new String(
                    input.readAllBytes(),
                    StandardCharsets.UTF_8
            );

            try (Statement st = connection.createStatement()) {
                st.executeUpdate(sql);
            }
        }
    }
}