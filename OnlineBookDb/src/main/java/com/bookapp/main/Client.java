package com.bookapp.main;

import com.bookapp.model.Book;
import com.bookapp.service.BookServiceImpl;
import com.bookapp.service.IBookService;
import com.bookapp.util.ConnectionUtil;

public class Client {

	public static void main(String[] args) {
		//call openConnection from ConnectionUtil to create a book table
		ConnectionUtil.openConnection();
		
		//create a book object
		Book book = new Book("Java in Action", "Kathy", 800, "Tech");
		// create a ref of IBookSeervice
		IBookService bookService = new BookServiceImpl();
		//call addBook method
//		bookService.addBook(book);
	
		
	}
}
