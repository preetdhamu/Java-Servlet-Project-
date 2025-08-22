package com.preet.basic.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
	private static final String url = "jdbc:mysql://@localhost:3306/sqltraining";
	private static final String user = "root";
	private static final String pass = "Mind@1234";
	private static final String driverName = "com.mysql.cj.jdbc.Driver";
	
	
	static {
		try {
			Class.forName(driverName);
			
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("MySql Driver Not Found" , e);
		}
	}
	
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url , user , pass);
	}

}
