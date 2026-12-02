package com.bookapp.dao;

import java.util.List;
import java.util.Optional;

import com.bookapp.model.Book;

public interface IBookDao {

	// by admin
		void addBook(Book book);
		void updateBook(int bookId, double price);
		void deleteById(int bookId);
		Optional<Book> findById(int bookId) ;

		// user
		List<Book> findAll();
		List<Book> findByAuthorContains(String author);
		List<Book> findByCategory(String category) ;
		List<Book> findByPriceLessThan(double price) ;
		List<Book> findByAuthorContainsAndCategory(String author, String category) ;
		
}
