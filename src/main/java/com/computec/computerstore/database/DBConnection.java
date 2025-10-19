package com.computec.computerstore.database;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Singleton class for managing the database connection.
 * Loads connection properties from "db.properties" and provides a single Connection instance.
 */
public final class DBConnection {

    private static final DBConnection INSTANCE = new DBConnection();
    private Connection conn;

    private DBConnection() {
        try (InputStream input = DBConnection.class
                .getClassLoader()
                .getResourceAsStream("db.properties")
                ) {
            if (input == null) {
                throw new RuntimeException("db.properties file not found in classpath");
            }

            Properties props = new Properties();
            props.load(input);

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            conn = DriverManager.getConnection(url, user, password);

        } catch (SQLException e) {
            throw new RuntimeException("Error connecting to MySQL", e);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load DB configuration", e);
        }
    }
    
    /**
     * Returns the singleton database connection.
     * @return the Connection object
     */
    public static Connection get() {
        return INSTANCE.conn;
    }
}
