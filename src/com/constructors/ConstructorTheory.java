package com.constructors;

public class ConstructorTheory {

	int i;
	String name;
	
	public ConstructorTheory() {
		 i=90;
		 name="sush";
	}
	
	public ConstructorTheory(int a,String b) {
		i=a;
		name=b;
	}
	public static void main(String[] args) {
	
		ConstructorTheory ct1 = new ConstructorTheory();

		ConstructorTheory ct = new ConstructorTheory(78,"fhjgg");
	     System.out.println(ct.i);
	     System.out.println(ct.name);//ippudu defaulut values vastunnai varaibles ki ala kakunda manam ame aina values ni pampali ante constructr use chestam
	     
		
			
		
	}

}
/*
 * What is constructor:
 * Constructor is a block of code like method but it is called while creating object
 * method is called after creating object
 * object enduku create chestam..class ki memory allocate cheyadaniki object create chestam means class lopala unna methods and 
   varaibales ki values assign cheyali ante object create chetsam
   Suppose 3 students create cheyyali:

Student s1 = new Student(101, "Sushma");
Student s2 = new Student(102, "Ravi");
Student s3 = new Student(103, "Priya");

Constructor valla object create chestunnappude different values pampinchachu.
 * 
 */