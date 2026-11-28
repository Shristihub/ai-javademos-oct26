package com.inter.examples;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

class MyCon implements Consumer<String>{

	@Override
	public void accept(String t) {
		System.out.println(t.toUpperCase());
	}
	
}
public class FunDemo {

	public static void main(String[] args) {
		//pre java 8
		Consumer<String> ref1 = new MyCon();
		ref1.accept("hello");
		
		//java 8
		//implementation
		Consumer<String> ref = str->System.out.println(str.toUpperCase());
		ref.accept("priya"); //calling part
		
//		implementation	
       Supplier<String> sup =	()->"Have a great day"; //returns value
       String result = sup.get();   
	   System.out.println(result);
	
	
	   // consumer with integer and print the square of the number
	   Consumer<Integer> con = num-> System.out.println(num*num);
	   con.accept(10);
	   
	   //supplier with double value and return it 
	   Supplier<Double> sup1 = () -> 100.0;
	   System.out.println(sup1.get());
	   

	  Function<String,Integer> fun1 = str-> str.length();
	  int res = fun1.apply("hello welcome");
	  System.out.println(res);
	  
	  // Have a great day ===> GREAT DAY 
	  Function<String,String> fun2 = str-> {
		String sub =  str.substring(7);
	    return sub.toUpperCase();
	  };
	  System.out.println(fun2.apply("Have a great day"));
	}
}
	