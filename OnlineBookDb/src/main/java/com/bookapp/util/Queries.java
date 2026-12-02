package com.bookapp.util;

public class Queries {

	//create queries as public static final variables
	public static final String INSERTQUERY = 
			"insert into book(title,author,price,category) values(?,?,?,?)";
	public static final String UPDATEQUERY =  "UPDATE BOOK SET PRICE=? WHERE BOOKID=?";
	public static final String DELETEQUERY =  "DELETE FROM BOOK  WHERE BOOKID=?";
	
	public static final String GETALLQUERY = "SELECT * FROM BOOK";
	public static final String GETBYIDQUERY = "SELECT * FROM BOOK WHERE BOOKID=?";
	public static final String GETBYCATEGORYQUERY = "SELECT * FROM BOOK WHERE category=?";
	public static final String GETBYLESSPRICEQUERY = "SELECT * FROM BOOK WHERE price<=?";
	public static final String GETBYAUTHORCONTAINSQUERY = "SELECT * FROM BOOK WHERE AUTHOR  like ?";
	public static final String GETBYAUTHORANDCATQUERY = "SELECT * FROM BOOK WHERE AUTHOR  LIKE ? AND CATEGORY=?";
	
}
