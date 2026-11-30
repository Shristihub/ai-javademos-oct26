package com.prep.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class InsertDemo {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/javadb";
		String username="root";
		String password="root";
			
		try(Connection connection = DriverManager.getConnection(url,username,password);
			Statement statement = connection.createStatement();
			Scanner sc = new Scanner(System.in);){
		for (int i = 0; i < 5; i++) {
			System.out.println("Enter name");
			String name = sc.next();
			System.out.println("Enter id");
			int empId = sc.nextInt();
			System.out.println("Enter city");
			String city = sc.next();
//			String sql = "insert into employee values('Priya',1,'Goa')";
			String sql =  "insert into employee values('"+name + "',"+empId+",'"+city+"')";
			statement.execute(sql);
		}	
		}catch(Exception e) {
			
		}
	}

}
