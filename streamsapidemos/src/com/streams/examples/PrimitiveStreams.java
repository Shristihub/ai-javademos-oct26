package com.streams.examples;

import java.util.Arrays;
import java.util.stream.LongStream;

public class PrimitiveStreams {
	
	public static void main(String[] args) {
		// create a primitive array
		int[] nums = new int[] {1,2,3,4,5,6,7,8,9,10};
		// get the sum
		int sum = Arrays.stream(nums).sum();
		System.out.println(sum);
		System.out.println();
		
		// get the even numbers 
		Arrays.stream(nums)
		      .filter(num->num%2==0)
		      .forEach(System.out::println);
		
		// get the even numbers in a range between 1000-1020
		LongStream.rangeClosed(1000, 1020)
					.filter(num->num%2==0)
					.forEach(System.out::println);
	
		
		
	}

}
