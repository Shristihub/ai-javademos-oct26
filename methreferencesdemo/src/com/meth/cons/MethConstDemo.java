package com.meth.cons;

interface ShapeFactory {
	Shape getShape();
}

public class MethConstDemo {

	public static void main(String[] args) {
		// implement ShapeFactory
		ShapeFactory factory = ()-> {
			return new Shape(10);
		};
		//call the method of factory
		Shape shape = factory.getShape();
		
		// call the method of shape class
		shape.area(1);
		
		// refer to a default constructor
		ShapeFactory factory1 = Shape::new; // this is implementation
		//call the method of factory
		Shape shape1 =  factory1.getShape();
		shape1.area(100);
		
		
		
		
		
	}
}
