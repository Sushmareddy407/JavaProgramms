package com.instancevariables;

public class Car {
/*
 * 
 * Next Challenge (Program 3 – Car)

Create a class Car with these instance variables:

String brand;
String color;
int price;

Create a display() method to print all details.

In main():

Create 3 Car objects.
Assign different values to each object.
Call display() for all three objects.

Try it on your own and send me the code. I'll review it just like this one.
 */
	
	String brand;
	String colour;
	int price;
	
	void display() {
		System.out.println(brand + " "+ colour + " "+ price);
	}
	
	public static void main(String[] args) {
		Car c1=new Car();
		Car c2=new Car();
		Car c3=new Car();
		c1.brand="BMW";
		c1.colour="red";
		c1.price=76534459;
		
		c2.brand="jhgf";
		c2.colour="green";
		c2.price=987654;
		
		c1.display();
		c2.display();
		c3.display();
				
		

	}

}
