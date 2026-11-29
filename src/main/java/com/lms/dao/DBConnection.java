package com.lms.dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Opens database connections.
 *
 * Settings are NOT written in the code. They are read, in this order, from:
 *   1. environment variables  DB_URL, DB_USER, DB_PASSWORD
 *   2. a file named db.properties on the classpath (keys: db.url, db.user, db.password)
 *   3. defaults for a local MySQL (no password)
 *
 * Copy db.properties.example to db.properties and fill in your values.
 * db.properties is listed in .gitignore, so it never reaches GitHub.
 */
public class DBConnection {

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        Properties props = new Properties();
        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        URL = pick("DB_URL", props, "db.url", "jdbc:mysql://localhost:3306/loan_management");
        USER = pick("DB_USER", props, "db.user", "root");
        PASSWORD = pick("DB_PASSWORD", props, "db.password", "");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // load driver once
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private static String pick(String envName, Properties props, String key, String defaultValue) {
        String value = System.getenv(envName);
        if (value != null && !value.isEmpty()) {
            return value;
        }
        value = props.getProperty(key);
        return (value != null && !value.isEmpty()) ? value : defaultValue;
    }

    /** Get a new database connection. */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
