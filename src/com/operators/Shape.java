package com.operators;

public class Shape {
	//instance of operator
	public void printShapeType(Shape s){
		if(s instanceof Circle) {
			System.out.println("Its a circle");
		}else if(s instanceof Rectangle) {
			System.out.println("Its a rectangle");
		}else if(s instanceof Triangle) {
			System.out.println("its a triangle");
		}else {
			System.out.println("unknown shape");
		}
	}

	public static void main(String[] args) {
		Shape s1 = new Circle();
		s1.printShapeType(s1);
		
		Shape s2 = new Rectangle();
		s2.printShapeType(s2);
		Shape s3 = new Triangle();
		s3.printShapeType(s3);
		
		

	}

}


class Circle extends Shape{
	
}

class Rectangle extends Shape{
	
}

class Triangle extends Shape{
	
}