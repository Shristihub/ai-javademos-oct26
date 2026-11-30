package com.prep.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ResultPrepDemo {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/javadb";
		String username="root";
		String password="root";
		String sql = "select * from employee";	
		try(Connection connection = DriverManager.getConnection(url,username,password);
			PreparedStatement statement = connection.prepareStatement(sql);
			ResultSet rs = statement.executeQuery();){
			//create a List
			List<Employee> employees = new ArrayList<>();
			
			// iterate thru the resultset
			while(rs.next()) {
				String employeeName =  rs.getString("empName");
				int empId = rs.getInt("empId");
				String city =rs.getString("city");
				//create an employee object using the column data
				Employee employee = new Employee(employeeName, empId, city);
				//add to the arrayList
				employees.add(employee);
			}
			//nprint the list
			employees.forEach(System.out::println);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
