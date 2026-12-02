package com.bookapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.bookapp.model.Book;
import com.bookapp.util.ConnectionUtil;
import com.bookapp.util.Queries;

public class BookDaoImpl implements IBookDao {

	@Override
	public void addBook(Book book) {
		Connection connection = null;
		PreparedStatement statement = null;
		try {
			// get the connection
			connection = ConnectionUtil.openConnection();
			// create the preparedStatement
			statement = connection.prepareStatement(Queries.INSERTQUERY);
			// set values
			statement.setString(1, book.getTitle());
			statement.setString(2, book.getAuthor());
			statement.setDouble(3, book.getPrice());
			statement.setString(4, book.getCategory());
			// call execute
			boolean status = statement.execute();
			if (!status)
				System.out.println("row inserted");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		} finally {
			try {
				if (statement != null)
					statement.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			// call the method of connectionUtil
			ConnectionUtil.closeConnection();
		}
	}

	@Override
	public void updateBook(int bookId, double price) {
		try (Connection connection = ConnectionUtil.openConnection();
				PreparedStatement statement = connection.prepareStatement(Queries.UPDATEQUERY);) {
			// set value
			statement.setDouble(1, price);
			statement.setInt(2, bookId);
			int row = statement.executeUpdate();
			System.out.println(row + " row updated");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void deleteById(int bookId) {
		try (Connection connection = ConnectionUtil.openConnection();
				PreparedStatement statement = connection.prepareStatement(Queries.DELETEQUERY);) {
			// set value
			statement.setInt(1, bookId);
			int row = statement.executeUpdate();
			System.out.println(row + " row deleted");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

	}

	@Override
	public Optional<Book> findById(int bookId) {
		try (Connection connection = ConnectionUtil.openConnection();
				PreparedStatement statement = connection.prepareStatement(Queries.GETBYIDQUERY);) {
			statement.setInt(1, bookId);
			try (ResultSet rs = statement.executeQuery();) {
				// iterate and set values
				while (rs.next()) {
					// create a book object
					Book book = new Book();
					// set values from the columns
					book.setTitle(rs.getString("title"));
					book.setBookId(rs.getInt("bookId"));
					book.setPrice(rs.getDouble("price"));
					book.setAuthor(rs.getString("author"));
					book.setCategory(rs.getString(5));
					return Optional.of(book);
				}
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return Optional.empty();
	}

	@Override
	public List<Book> findAll() {
		// create an ArrayList
		List<Book> books = new ArrayList<>();
		try (Connection connection = ConnectionUtil.openConnection();
				PreparedStatement statement = connection.prepareStatement(Queries.GETALLQUERY);
				ResultSet rs = statement.executeQuery();) {
			// iterate and set values
			while (rs.next()) {
				// create a book object
				Book book = new Book();
				// set values from the columns
				book.setTitle(rs.getString("title"));
				book.setBookId(rs.getInt("bookId"));
				book.setPrice(rs.getDouble("price"));
				book.setAuthor(rs.getString("author"));
				book.setCategory(rs.getString(5));
				// add the book object to the list
				books.add(book);
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return books;
	}

	@Override
	public List<Book> findByAuthorContains(String authorName) {
		// create an ArrayList
		List<Book> books = new ArrayList<>();
		try (Connection connection = ConnectionUtil.openConnection();
				PreparedStatement statement = connection.prepareStatement(Queries.GETBYAUTHORCONTAINSQUERY);) {
			statement.setString(1, "%" + authorName + "%");

			try (ResultSet rs = statement.executeQuery();) {
				// iterate and set values
				while (rs.next()) {
					// create a book object
					Book book = new Book();
					// set values from the columns
					book.setTitle(rs.getString("title"));
					book.setBookId(rs.getInt("bookId"));
					book.setPrice(rs.getDouble("price"));
					book.setAuthor(rs.getString("author"));
					book.setCategory(rs.getString(5));
					// add the book object to the list
					books.add(book);
				}
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return books;
	}

	@Override
	public List<Book> findByCategory(String category) {
		// create an ArrayList
		List<Book> books = new ArrayList<>();
		try (Connection connection = ConnectionUtil.openConnection();
				PreparedStatement statement = connection.prepareStatement(Queries.GETBYCATEGORYQUERY);) {
			statement.setString(1, category);

			try (ResultSet rs = statement.executeQuery();) {
				// iterate and set values
				while (rs.next()) {
					// create a book object
					Book book = new Book();
					// set values from the columns
					book.setTitle(rs.getString("title"));
					book.setBookId(rs.getInt("bookId"));
					book.setPrice(rs.getDouble("price"));
					book.setAuthor(rs.getString("author"));
					book.setCategory(rs.getString(5));
					// add the book object to the list
					books.add(book);
				}
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return books;
	}

	@Override
	public List<Book> findByPriceLessThan(double price) {
		// create an ArrayList
		List<Book> books = new ArrayList<>();
		try (Connection connection = ConnectionUtil.openConnection();
				PreparedStatement statement = connection.prepareStatement(Queries.GETBYLESSPRICEQUERY);) {
			statement.setDouble(1, price);

			try (ResultSet rs = statement.executeQuery();) {
				// iterate and set values
				while (rs.next()) {
					// create a book object
					Book book = new Book();
					// set values from the columns
					book.setTitle(rs.getString("title"));
					book.setBookId(rs.getInt("bookId"));
					book.setPrice(rs.getDouble("price"));
					book.setAuthor(rs.getString("author"));
					book.setCategory(rs.getString(5));
					// add the book object to the list
					books.add(book);
				}
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return books;
	}

	@Override
	public List<Book> findByAuthorContainsAndCategory(String author, String category) {
		// create an ArrayList
		List<Book> books = new ArrayList<>();
		try (Connection connection = ConnectionUtil.openConnection();
				PreparedStatement statement = connection.prepareStatement(Queries.GETBYAUTHORANDCATQUERY);) {
			statement.setString(1, "%" + author + "%");
			statement.setString(2, category);
			try (ResultSet rs = statement.executeQuery();) {
				books = mapRow(rs);
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return books;
	}

	private List<Book> mapRow(ResultSet rs) {
		List<Book> books = new ArrayList<>();
		try {
			while (rs.next()) {
				// create a book object
				Book book = new Book();
				// set values from the columns
				book.setTitle(rs.getString("title"));
				book.setBookId(rs.getInt("bookId"));
				book.setPrice(rs.getDouble("price"));
				book.setAuthor(rs.getString("author"));
				book.setCategory(rs.getString(5));
				// add the book object to the list
				books.add(book);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return books;
	}
}
