package com.bookapp.service;

import java.util.List;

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
		
		return null;
	}

	@Override
	public List<Book> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Book> getByAuthorContains(String author) throws BookNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Book> getByCategory(String category) throws BookNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Book> getByPriceLessThan(double price) throws BookNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Book> getByAuthorContainsAndCategory(String author, String category) throws BookNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	

}
