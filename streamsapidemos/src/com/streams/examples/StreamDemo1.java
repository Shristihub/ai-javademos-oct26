package com.streams.examples;

import java.util.Arrays;
import java.util.List;

public class StreamDemo1 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Raju","Jack","Kumaran","Rakesh","John","Raja","Anu");
		//convert to streams
		//filter
		names.stream()
		      .filter(str->str.startsWith("R"))
		      .forEach(str->System.out.println(str.toUpperCase()));
		System.out.println();
		
		//sorted, skip and limit
		names.stream()
		     .filter(str->str.contains("a"))
		     .sorted()
		     .skip(3)
		     .forEach(str->System.out.println(str));
		
		//map
		names.stream()
		     .map(str->str.length())
		     .forEach(num->System.out.println(num));
		
		
		
		
		
		
		
	}
}
