package com.bookapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.bookapp.exception.BookNotFoundException;
import com.bookapp.model.Book;
import com.bookapp.util.BookDetails;

public class BookServiceImpl implements IBookService{

	@Override
	public List<Book> getAll() {
		List<Book> books =  BookDetails.showBooks();
		return books;
	}

	@Override
	public List<Book> getByAuthorContains(String author) throws BookNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Book> getByCategory(String category) throws BookNotFoundException {
		List<Book> books =  BookDetails.showBooks();
		//create a temporary list
		List<Book> booksByCategory = new ArrayList<Book>();
		for (Book book : books) {
			// if the book category is the equal to the category add to the temp list 
			if(book.getCategory().equals(category))
			//add to the temp list
				booksByCategory.add(book);
		}
		if(booksByCategory.isEmpty()) {
			throw new BookNotFoundException("book with this category not found");
		}
		return booksByCategory;
	}

	@Override
	public List<Book> getByPriceLessThan(double price) throws BookNotFoundException {
		List<Book> books =  BookDetails.showBooks();
		List<Book> booksByPrice = books.stream()
				.filter(book->book.getPrice()<price)
		        .collect(Collectors.toList());
		if(booksByPrice.isEmpty()) {
			throw new BookNotFoundException("book with this lesser price not found");
		}
		return booksByPrice;
	}

	@Override
	public List<Book> getByDatePublished(int year) throws BookNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Book> getByAuthorContainsAndCategory(String author, String category) throws BookNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Book getById(int bookId) throws BookNotFoundException {
		List<Book> books =  BookDetails.showBooks();
		Book nbook = books.stream()
				    .filter(book->book.getBookId()==bookId)
				    .findFirst()
				    .orElseThrow(()-> new BookNotFoundException("inavlie ID"));
		return nbook;
	}

}
