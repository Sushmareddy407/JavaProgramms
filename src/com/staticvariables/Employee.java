package com.staticvariables;

public class Employee {
/*
 * Create an Employee class.

Variables:

name (instance)
company (static)

Requirements:

Create 2 employee objects.
Assign company only once using the class name.
Print both employee details using a display() method.

 */
	
	String name;
	static String company;
	
	void display() {
		System.out.println(name +" "+ company);
	}
	public static void main(String[] args) {
		Employee e1=new Employee();
		Employee e2 = new Employee();
		
		e1.name="Sush";
		e2.name="shiv";
		
		Employee.company="ABC";
		
		e1.display();
		e2.display();
		

	}

}
