package com.streams.examples;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo2 {

	public static void main(String[] args) {
		//create a list of integer values - convert to stream -> get the even numbers
		List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
		//convert to stream
		List<Integer> even =  nums.stream()
		    .filter(num->num%2==0) // get even numbers
		    .map(num->num*num)  // get square
		    //convert back to the list
		    .collect(Collectors.toList());
		
		even.forEach(num-> System.out.println(num));
		
	}
}
