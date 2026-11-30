package com.prep.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTableDemo {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/javadb";
		String username="root";
		String password="root";
		// create the sql query		
		String sqlquery = 
				""" 
				create table employee(empName varchar(20), 
				                       empId int primary key, 
				                        city varchar(20))
			   """;
		
		//create  a connection
		Connection connection = null;
		Statement statement = null;
		try {
			//create  a connection
			connection =  DriverManager.getConnection(url,username,password);
			// get a Statement object
			statement = connection.createStatement();
			// execute the query
			boolean status = statement.execute(sqlquery);
			System.out.println(!status+"table created");
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
			 if(statement!=null)
				statement.close();
			 if(connection!=null)
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
		}
		
	}
}
