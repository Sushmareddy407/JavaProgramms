package com.arrays;


class Student{
int age;
String name;
int marks;
}
//Git practice
public class ArrayObjects {
	
	

	public static void main(String[] args) {
	Student students[]=new Student[3];//here array is creating  references..Student object references store avthai.
     students[0]=new Student();
     students[1]=new Student();
     students[2]=new Student();
     
     students[0].name="Lakshi";
     students[0].age=3;
     students[0].marks=100;
     
     students[1].name="Arjun";
     students[1].age=2;
     students[1].marks=90;
     
     students[2].name="Shiv";
     students[2].age=30;
     students[2].marks=99;
     
     for(int i=0;i<students.length;i++) {
    	 System.out.println(students[i].name+" "+students[i].age+" "+students[i].marks);
     }
     
	}

}
