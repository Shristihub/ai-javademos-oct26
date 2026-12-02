package com.bookapp.service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import com.bookapp.dao.BookDaoImpl;
import com.bookapp.dao.IBookDao;
import com.bookapp.exception.BookNotFoundException;
import com.bookapp.model.Book;

public class BookServiceImpl implements IBookService{
	
	//create a ref of IBookDao =an object of BookDao
	private IBookDao bookDao =  new BookDaoImpl();

	@Override
	public void addBook(Book book) {
		//call the add method of BookDao and pass the book object
		bookDao.addBook(book);
		
	}

	@Override
	public void updateBook(int bookId, double price) {
		//call the add method of BookDao and pass the bookIa dnd price
		bookDao.updateBook(bookId, price);
	}

	@Override
	public void deleteById(int bookId) {
		//call the add method of BookDao and pass the bookId
		bookDao.deleteById(bookId);
	}

	@Override
	public Book getById(int bookId) throws BookNotFoundException {
//		Optional<Book> bookopt =  bookDao.findById(bookId);
//		if(bookopt.isPresent()) {
//			Book book = bookopt.get();
//			return book;
//		}
//		throw new BookNotFoundException("invalid id"));
//		
		Book book =  bookDao.findById(bookId)
		       .orElseThrow(()-> new BookNotFoundException("invalid id"));
		return book;
	}

	@Override
	public List<Book> getAll() {
		List<Book> books = bookDao.findAll();
		//sort the books by title and return it
		return books.stream()
//		     .sorted((b1,b2)->b1.getTitle().compareTo(b2.getTitle()))
             .sorted(Comparator.comparing(Book::getTitle))
			 .toList();
	}

	@Override
	public List<Book> getByAuthorContains(String author) throws BookNotFoundException {
		List<Book> books = bookDao.findByAuthorContains(author);
		if(books.isEmpty())
			throw new BookNotFoundException("Book with this author name not found");
		//sort the books by title and return it
		return books.stream()
             .sorted(Comparator.comparing(Book::getTitle))
			 .toList();
	}

	@Override
	public List<String> getByCategory(String category) throws BookNotFoundException {
		List<Book> books = bookDao.findByCategory(category);
		if(books.isEmpty())
			throw new BookNotFoundException("Book with this category not found");
		//get the book titles , sort and return it
		return books.stream()
               .map(book-> book.getTitle())
               .sorted()
			   .toList();
	}

	@Override
	public List<Book> getByPriceLessThan(double price) throws BookNotFoundException {
		List<Book> books = bookDao.findByPriceLessThan(price);
		if(books.isEmpty())
			throw new BookNotFoundException("Book with this lesser price not available");
		//sort the books by price and return it
		return books.stream()
             .sorted(Comparator.comparing(Book::getPrice))
			 .toList();
	}

	@Override
	public List<Book> getByAuthorContainsAndCategory(String author, String category) throws BookNotFoundException {
		List<Book> books = bookDao.findByAuthorContainsAndCategory(author, category);
		if(books.isEmpty())
			throw new BookNotFoundException("Book with this author name and category not found");
		//sort the books by title and return it
		return books.stream()
             .sorted(Comparator.comparing(Book::getTitle))
			 .toList();
	}

	

}
