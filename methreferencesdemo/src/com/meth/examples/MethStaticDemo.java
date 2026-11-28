package com.meth.examples;

public class MethStaticDemo {

	public static void main(String[] args) {
		// lambda implementation
		ICalculator ref = (x,y)->System.out.println("Sum of numbers "+(x+y));
		ref.calculate(10, 20);
		
		
		// using Method reference 
		//refer to static method of another class - use ::
		
		ICalculator ref1 = Processor::sum;
		System.out.println("Run the code");
		ref1.calculate(10, 20); // after calling goes to Processor class
		
		
		//refer to a non-static method
		UserDetails details =  new UserDetails();
		IGreeter greetref = details::sayHello;
		//call the method
		System.out.println(greetref.greetUser("Priya"));
		
		IGreeter greetref1 = new UserDetails()::sayHello;
		//call the method
		System.out.println(greetref1.greetUser("Priya"));
		
		
		
	}
}
