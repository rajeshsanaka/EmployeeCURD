package com.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	static final String url="jdbc:mysql://localhost:3306/student";
	static final String username="root";
	static final String pass="Rajesh@1729";
	
	public static Connection getConnection()throws SQLException {
		return DriverManager.getConnection(url,username,pass);
		
	}

}
