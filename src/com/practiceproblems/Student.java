package com.practiceproblems;

import java.util.Scanner;

public class Student {
 int rollNumber;
 String name;
 int marks;
 
 Student(String name,int rollNumber,int marks){
	 this.name=name;
	 this.rollNumber=rollNumber;
	 this.marks=marks;
 }

public void calculateGrade() {
	if(marks>=90) {
		System.out.println("A");
	}else if(marks>=75 && marks<=89) {
		System.out.println("B");
	}else if(marks>=50 && marks<=74) {
		System.out.println("C");
	}else {
		System.out.println("fail");
	}
		
}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student name");
       String name=sc.next();
        
        System.out.println("Enter Student rollNumber");
      int  rollNumber=sc.nextInt();
        
        System.out.println("Enter Student Marks");
       int marks=sc.nextInt();
        
        Student s=new Student(name, rollNumber, marks);
        s.calculateGrade();

	}

}
