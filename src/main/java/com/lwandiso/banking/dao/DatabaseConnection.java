package com.lwandiso.banking.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Centralises JDBC connection creation so the rest of the app never
 * hardcodes connection details in more than one place.
 *
 * Connects to a Supabase-hosted PostgreSQL database. Get the exact
 * connection string from your Supabase project: Settings -> Database
 * -> Connection string -> JDBC. Never commit real credentials — set
 * these as environment variables instead, see README for setup.
 */
public final class DatabaseConnection {

    private static final String URL = System.getenv().getOrDefault(
        "BANKING_DB_URL", "jdbc:postgresql://<your-project-ref>.supabase.co:5432/postgres");
    private static final String USER = System.getenv().getOrDefault(
        "BANKING_DB_USER", "postgres");
    private static final String PASSWORD = System.getenv().getOrDefault(
        "BANKING_DB_PASSWORD", "");

    private DatabaseConnection() {
        // utility class — no instances
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
