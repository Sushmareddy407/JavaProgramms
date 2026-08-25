package com.staticvariables;

public class Mobile {
/*
 * Create a Mobile class.

Variables:

model (instance)
brand (static)

Requirements:

Create 3 Mobile objects.
Assign different model values to each object.
Assign brand only once using the class name.
Create a display() method.
Print all 3 mobiles.
 */
	
	String model;
	static String brand;
	
	void display() {
		System.out.println(model+ " "+ brand );
	}
	public static void main(String[] args) {
		Mobile m1=new Mobile();
		Mobile m2=new Mobile();
		Mobile m3=new Mobile();
		
		Mobile.brand="Apple";
		
		m1.model="fhjhgf";
		m2.model="hgf";
		m3.model="jfdx";
		
		m1.display();
		m2.display();
		m3.display();
		
	}

}
