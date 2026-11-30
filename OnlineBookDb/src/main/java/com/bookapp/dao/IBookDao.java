package com.bookapp.dao;

import java.util.List;

import com.bookapp.exception.BookNotFoundException;
import com.bookapp.model.Book;

public interface IBookDao {

	// by admin
		void addBook(Book book);
		void updateBook(int bookId, double price);
		void deleteById(int bookId);
		Book findById(int bookId) throws BookNotFoundException;

		// user
		List<Book> findAll();
		List<Book> findByAuthorContains(String author)throws BookNotFoundException;
		List<Book> findByCategory(String category) throws BookNotFoundException;
		List<Book> findByPriceLessThan(double price) throws BookNotFoundException;
		List<Book> findByAuthorContainsAndCategory(String author, String category) throws BookNotFoundException;
		
}
