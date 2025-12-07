package com.LibraryManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
	private static final String DB_URL="jdbc:mysql://localhost:3306/library";
	private static final String User="root";
	private static final String Pass="1234";
	
	public static Connection getConnection() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(DB_URL,User,Pass);
		}catch(ClassNotFoundException e) {
			throw new SQLException("Driver not found "+e);
		}
		
	}
}
