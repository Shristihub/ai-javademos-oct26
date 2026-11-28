package com.inter.examples1;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class BookFunDemo {

	public static void main(String[] args) {
		// i/p is book - prints title
		Consumer<Book> bookcon = book-> System.out.println(book.getTitle());
		//call the method
		bookcon.accept(new Book("Java in Action", 1, "Kathy", 1000, "tech"));
		
		//no i/p return book object
		Supplier<Book> sup = ()-> new Book("Spring", 2, "Kathy", 1000, "tech");
		//call
		System.out.println(sup.get());
		
//		i/p is Book object o/p is double
		Function<Book,Double> fun1 = (book)->book.getPrice();
		double price =  fun1.apply(new Book("Java in Action", 1, "Kathy", 1000, "tech"));
		System.out.println(price);
		
		Predicate<String> pred = str->str.length()>5;
		System.out.println(pred.test("Goated"));
		
		// check if the book tutle is Java if yes return true
		Predicate<Book> pred1 = book -> book.getTitle().equals("Spring");
		System.out.println(pred1.test(new Book("Spring", 2, "Kathy", 100, "Tech")));
		
		
	}
}









