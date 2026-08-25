package com.staticvariables;

public class Student {
/*
 * 1. Student

Create a Student class.

Variables:

name (instance)
college (static)

Create 2 student objects and print their details.
 */
	
	String name;
	static String college;
	
	public static void main(String[] args) {
		Student s1 =new Student();
		Student s2=new Student();
		s1.name="hgf";
		
		s2.name="hgfkjhg";
	
		Student.college="ABC";
		
		Student.college="CDE";
		System.out.println(s1.name);
System.out.println(s1.college);
System.out.println(s2.name);
System.out.println(s2.college);
	}

}
