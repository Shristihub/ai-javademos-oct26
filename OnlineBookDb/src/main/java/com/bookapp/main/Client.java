package com.bookapp.main;

import com.bookapp.exception.BookNotFoundException;
import com.bookapp.model.Book;
import com.bookapp.service.BookServiceImpl;
import com.bookapp.service.IBookService;
import com.bookapp.util.ConnectionUtil;

public class Client {

	public static void main(String[] args) {
		//call openConnection from ConnectionUtil to create a book table
		//ConnectionUtil.openConnection();
		// create a ref of IBookSeervice
		
		IBookService bookService = new BookServiceImpl();
		//create a book object
/*		Book book = new Book("Placebo", "Joe Dispenzer", 760, "Selfhelp");
		
		//call addBook method
		bookService.addBook(book);
		Book book1 = new Book("Miracle Morning", "Anna ", 340, "Selfhelp");
		bookService.addBook(book1);
		
		Book book2 = new Book("JSP", "Kathy ", 660, "Tech");
		bookService.addBook(book2);
		
		Book book3 = new Book("Kubernetes", "Jo Henry", 1240, "Tech");
		bookService.addBook(book3);
	*/
		
		System.out.println("Get All books");
		bookService.getAll().forEach(System.out::println);
		System.out.println();
		System.out.println("Get by Id");
		try {
			Book book = bookService.getById(2);
			System.out.println(book);
		}catch(BookNotFoundException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println();
		System.out.println("Get by Author contains");
		try {
			bookService.getByAuthorContains("Jo").forEach(System.out::println);
		}catch(BookNotFoundException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println();
		System.out.println("Get by Price Less than contains");
		try {
			bookService.getByPriceLessThan(1000).forEach(System.out::println);
		}catch(BookNotFoundException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println();
		System.out.println("Get All Titles by category");
		try {
			bookService.getByCategory("Tech").forEach(System.out::println);
		}catch(BookNotFoundException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println();
		System.out.println("Get by Author contains and category");
		try {
			bookService.getByAuthorContainsAndCategory("Jo","Tech").forEach(System.out::println);
		}catch(BookNotFoundException e) {
			System.out.println(e.getMessage());
		}
		System.out.println();
		
		
		System.out.println();
		System.out.println("Update Book");
		bookService.updateBook(1, 980);
		
		
		
		
		
		
	}
}
