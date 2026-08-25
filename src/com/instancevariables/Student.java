package com.instancevariables;

public class Student {
	int id;
	String name;
	
  public void display() {
	  System.out.println(id + " "+ name);
  }
	
	/*
	 * 1. Student Details


	Create a class Student with instance variables:

	int id
	String name

	Create two objects and print their details.
		 */
	
	public static void main(String[] args) {
	
		Student s1 = new Student();
		Student s2= new Student();
		s1.id=45;
		s2.id=67;
		s1.name="sush";
		s2.name="Arjun";
		s1.display();
		s2.display();

	}

}
