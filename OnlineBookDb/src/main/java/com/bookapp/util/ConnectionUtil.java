package com.bookapp.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConnectionUtil {

	static Connection connection;

	public static Connection openConnection() {
		String url = "jdbc:mysql://localhost:3306/javadb";
		String username = "root";
		String password = "root";
//		String sqlquery = """
//				create table book(title varchar(20),
//				           bookId int primary key auto_increment,
//				           author varchar(20),
//				           price float,
//				           category varchar(20))
//				  """;
//		PreparedStatement statement = null;
		try {
			connection = DriverManager.getConnection(url, username, password);
//			statement = connection.prepareStatement(sqlquery);
//			boolean status = statement.execute();
//			System.out.println("Table created " + !status);
		} catch (SQLException e) {
			System.out.println(e.getMessage());
//		} finally {
//			try {
//				if (statement != null)
//					statement.close();
//			} catch (SQLException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
		}
		return connection;

	}

	public static void closeConnection() {
		try {
			if (connection != null)
				connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
