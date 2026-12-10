package com.zigwheels.database;

import com.zigwheels.config.ConfigurationReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Reusable JDBC Utility for authorized/local mock MySQL database validation.
 * Reads connection settings from system properties or config.properties without hardcoding secrets.
 */
public final class DatabaseUtility {

    private static final Logger LOGGER = LogManager.getLogger(DatabaseUtility.class);

    private DatabaseUtility() {
    }

    public static Connection getConnection() throws SQLException {
        String url = ConfigurationReader.getOrDefault("db.url", "jdbc:mysql://localhost:3306/zigwheels_qa_mock");
        String user = ConfigurationReader.getOrDefault("db.username", "qa_user");
        String password = ConfigurationReader.getOrDefault("db.password", "");
        DriverManager.setLoginTimeout(5);
        LOGGER.info("Opening JDBC connection to {}", url);
        return DriverManager.getConnection(url, user, password);
    }

    public static boolean isDatabaseReachable() {
        try (Connection conn = getConnection()) {
            return conn != null && conn.isValid(3);
        } catch (SQLException e) {
            LOGGER.warn("Mock database unreachable ({}): {}", e.getSQLState(), e.getMessage());
            return false;
        }
    }

    public static List<Map<String, Object>> executeQuery(String sql, Object... params) throws SQLException {
        List<Map<String, Object>> rows = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }

            try (ResultSet rs = stmt.executeQuery()) {
                ResultSetMetaData meta = rs.getMetaData();
                int colCount = meta.getColumnCount();
                while (rs.next()) {
                    Map<String, Object> row = new LinkedHashMap<>();
                    for (int c = 1; c <= colCount; c++) {
                        row.put(meta.getColumnLabel(c), rs.getObject(c));
                    }
                    rows.add(row);
                }
            }
        }
        return rows;
    }

    public static long queryForCount(String sql, Object... params) throws SQLException {
        List<Map<String, Object>> rows = executeQuery(sql, params);
        if (rows.isEmpty() || rows.get(0).isEmpty()) {
            return 0L;
        }
        Object firstVal = rows.get(0).values().iterator().next();
        return firstVal instanceof Number num ? num.longValue() : Long.parseLong(String.valueOf(firstVal));
    }
}
