package com.library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "12345";
    
    private static Connection conn = null;
    public static Connection getConnection() throws SQLException {
    	if(conn==null || conn.isClosed()) {
    		try {
    			return conn=DriverManager.getConnection(URL, USER, PASSWORD);
    		} catch (SQLException e) {
    			System.out.println("Error connecting to database: " + e.getMessage());
  
    		}
    	}
    	return conn;
    }
}
