package com.streams.examples;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalDemo {

	public static void main(String[] args) {
		List<String> names = 
				Arrays.asList("Raju","Jack","Kumaran","Rakesh","John","Raja","Anu");
		
		Optional<String>  optstr = names.stream()
								.filter(str->str.startsWith("K"))
								.findFirst();
		System.out.println(optstr);
		
		//check the optional before printing it
		if(optstr.isPresent())
		   System.out.println(optstr.get());
		
		optstr.ifPresent(System.out::println);
		
		System.out.println();
		// substitute value 
		// if value is present return it else return a substitute value
		String str1 = names.stream()
				.filter(str->str.startsWith("K"))
				.findFirst()
				.orElse(getData());
		System.out.println(str1);
		
		
		// substitute value 
		// if value is present return it else return a substitute value
		str1 = names.stream()
		 		.filter(str->str.startsWith("K"))
				.findFirst()
				.orElseGet(()->getData());
				System.out.println(str1);
		
		
		
		
		System.out.println();
		// throw exception 
		// if value is present return it else return a substitute value
		str1 = names.stream()
						.filter(str->str.startsWith("J"))
						.findFirst()
						.orElseThrow(()-> new RuntimeException("no value present"));						
		System.out.println(str1);
		
	}
	
	
	static String getData() {
		System.out.println("processing....");
		return "no value present";
	}
	
	
}
