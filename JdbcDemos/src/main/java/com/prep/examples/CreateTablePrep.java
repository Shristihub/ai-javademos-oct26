package com.prep.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CreateTablePrep {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/javadb";
		String username="root";
		String password="root";
		// create the sql query		
		String sqlquery = 
				""" 
				create table student(studentName varchar(20), 
				                       studId int primary key, 
				                        city varchar(20))
			   """;
		
		try(Connection connection =  DriverManager.getConnection(url,username,password);
		  PreparedStatement statement = connection.prepareStatement(sqlquery);){
		
		// directly call execute method
		boolean status = statement.execute();	
		System.out.println("Table created "+!status);	
			
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		
		
		
		
		
		
		
	}

}
