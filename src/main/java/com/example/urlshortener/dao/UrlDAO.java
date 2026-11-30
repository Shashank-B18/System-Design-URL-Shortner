package com.example.urlshortener.dao;

import com.example.urlshortener.util.DBConnection;

import java.sql.*;

public class UrlDAO {

    public long insertUrl(String longUrl) throws SQLException {

        String sql =
                "INSERT INTO urls (short_code, long_url) VALUES (?, ?)";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     connection.prepareStatement(
                             sql,
                             Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, "TEMP");
            ps.setString(2, longUrl);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }

        throw new SQLException("Unable to generate ID");
    }

    public void updateShortCode(
            long id,
            String shortCode) throws SQLException {

        String sql =
                "UPDATE urls SET short_code = ? WHERE id = ?";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setString(1, shortCode);
            ps.setLong(2, id);

            ps.executeUpdate();
        }
    }

    public String getLongUrl(
            String shortCode) throws SQLException {

        String sql =
                "SELECT long_url FROM urls WHERE short_code = ?";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setString(1, shortCode);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("long_url");
                }
            }
        }

        return null;
    }

    // Check whether this long URL already has a short code
    public String getShortCode(
            String longUrl) throws SQLException {

        String sql =
                "SELECT short_code FROM urls WHERE long_url = ?";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setString(1, longUrl);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("short_code");
                }
            }
        }

        return null;
    }
}