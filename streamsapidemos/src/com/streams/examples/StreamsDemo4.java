package com.streams.examples;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class StreamsDemo4 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Raju","Jack","Kumaran","Rakesh","John","Raja","Anu");
		
		Consumer<String> con = System.out::println;
		con.accept("hello");
	
		// using lambda
		names.stream()
	      .map(str->str.toUpperCase())
	      .forEach(str->System.out.println(str.toUpperCase()));
	     System.out.println();
		
		names.stream()
		    .map(String::toUpperCase)
		    .forEach(System.out::println); 
		
		System.out.println();
		// length of every name
		names.stream()
		     .map(str->str.length())
		     .forEach(System.out::println); 
		
		
		System.out.println();
		// sum of length of all names
		int sum = names.stream()
		     .mapToInt(str->str.length())
		     .sum();
		System.out.println(sum);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
