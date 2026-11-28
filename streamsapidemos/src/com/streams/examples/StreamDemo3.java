package com.streams.examples;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.inter.examples1.Book;

public class StreamDemo3 {

	public static void main(String[] args) {
	  List<Book> books = 	Arrays.asList(
				new Book("Java",1,"Kathy",890,"tech"),
				new Book("Angular",2,"Joe Ben",760,"tech"),
				new Book("Placebo",3,"Joe",1230,"spiritual"),
				new Book("Master Mind",4,"Ann Joe",1890,"selfhelp"),
				new Book("Master Yoga ",5,"BKS",790,"selfhelp"),
				new Book("Spring",6,"Rod Joe",590,"tech")	
				);
	  
	  // filter the book that has price>1000 and print
	  List<Book> booksByPrice =  books.stream()
			  			.filter(book->book.getPrice()<1000)
			  			.collect(Collectors.toList());
	  booksByPrice.forEach(book->System.out.println(book));
	  
	  System.out.println();
	       books.stream()
	  			.filter(book->book.getPrice()<1000)
	  			.map(book->book.getTitle())
	  			.sorted()
	  			.forEach(str->System.out.println(str));
	  
	  
	  
	}
}
