package com.staticvariables;

public class Laptop {
/*
 * Create a Laptop class.

Variables:

model (instance)
brand (static)

Requirements:

Create 2 laptop objects.
Set:
brand = "Dell"
m1.model = "Inspiron"
m2.model = "Vostro"
Print both objects.
Now change the brand to "HP" using the class name.
Print both objects again.
Questions:
First output enti?
Second output enti?
Enduku rendu objects lo brand change ayyindi, model change avvaledu?
 */
	String model;
	static String brand;
	void display() {
		System.out.println(model + " "+ brand);
	}
	
	public static void main(String[] args) {
		Laptop l1= new Laptop();
		Laptop l2= new Laptop();
		
		l1.brand="Del";
		l1.model="Inspiron";
		 l2.brand="Del";
		 l2.model="Vostro";
		 
		 l1.display();
		 l2.display();
		 
		 Laptop.brand="HP";
		 
		 l1.display();
		 l2.display();
		 
	}

}
