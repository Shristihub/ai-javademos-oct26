package com.prep.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertPrepDemo {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/javadb";
		String username="root";
		String password="root";
		String sql = "insert into student values(?,?,?)";	
		try(Connection connection = DriverManager.getConnection(url,username,password);
			PreparedStatement statement = connection.prepareStatement(sql);
			Scanner sc = new Scanner(System.in);){
		for (int i = 0; i < 5; i++) {
			System.out.println("Enter name");
			String name = sc.next();
			System.out.println("Enter id");
			int studId = sc.nextInt();
			System.out.println("Enter city");
			String city = sc.next();
			// assign values for placeholders
			statement.setString(1, name);
			statement.setInt(2, studId);
			statement.setString(3, city);
			statement.execute();  //Just call execute
		}	
		}catch(Exception e) {
			
		}
	}

}
