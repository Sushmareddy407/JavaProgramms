package com.instancevariables;

public class Employee {
	int id;
	String name;
	double salary;
	/*
	 * Employee ID : 101
Employee Name : Arjun
Salary : 50000.0

Employee ID : 102
Employee Name : Sushma
Salary : 65000.0
	 */
	

	
	void display() {
		System.out.println("Employee ID: " + id );
		System.out.println("Employee Name: " + name );
		System.out.println("salary: " + salary );
	}

	public static void main(String[] args) {
		Employee e1 =new Employee();
		Employee e2 =new Employee();
		e1.id=734;
		e2.id=57;
		 e1.name="adsfhdg";
		 e2.name="sfnbv";
		 e1.salary=54657.0;
		 e2.salary=45668;
		e1.display();
		e2.display();
		
	
		 
		

	}

}
