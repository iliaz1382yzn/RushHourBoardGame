package org.game.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Handles the local H2 database: connection and table preparation,
 * and starts the H2 web console on port 8082.
 */
public class DbHelper {
    private static final String URL = "jdbc:h2:./rushhour_data;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    /**
     * Returns a new connection to the local H2 database.
     */
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Creates the GAME_SNAPSHOTS table if needed and starts the H2 web console.
     */
    public static void prepare() {
        String ddl = """
                CREATE TABLE IF NOT EXISTS GAME_SNAPSHOTS (
                    SNAP_ID   INT PRIMARY KEY AUTO_INCREMENT,
                    SNAP_NAME VARCHAR(60) UNIQUE NOT NULL,
                    SNAP_DATA VARCHAR(1200) NOT NULL
                );
                """;

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(ddl);
        } catch (SQLException e) {
            System.err.println("DB prepare failed: " + e.getMessage());
        }

        try {
            org.h2.tools.Server web = org.h2.tools.Server.createWebServer(
                    "-web", "-webPort", "8082");
            web.start();
            System.out.println("H2 console started at: http://localhost:8082");
        } catch (SQLException e) {
            System.out.println("H2 web console not started: " + e.getMessage());
        }
    }
}