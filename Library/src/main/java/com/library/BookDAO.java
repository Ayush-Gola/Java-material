package com.library;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public void insertBook(int id, String title, String author, boolean available) {
        String query = "INSERT INTO books (id, title, author, available) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);
            pstmt.setString(2, title);
            pstmt.setString(3, author);
            pstmt.setBoolean(4, available);
            pstmt.executeUpdate();
            System.out.println("Inserted: " + title);

        } catch (SQLException e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    public void updateAvailability(int id, boolean available) {
        String query = "UPDATE books SET available = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setBoolean(1, available);
            pstmt.setInt(2, id);
            int rows = pstmt.executeUpdate();
            System.out.println("Updated rows: " + rows);

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    public List<String> getAvailableBooks() {
        List<String> books = new ArrayList<>();
        String query = "SELECT * FROM books WHERE available = true";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String book = "Book ID: " + rs.getInt("id") +
                              ", Title: " + rs.getString("title") +
                              ", Author: " + rs.getString("author");
                books.add(book);
            }

        } catch (SQLException e) {
            System.out.println("Fetch Error: " + e.getMessage());
        }
        return books;
    }
}
