package com.instancevariables;

public class Book {
	/*
	 * String title;
String author;
int pages;

Create three books and print all information.
	 */
	
	String title;
	String author;
	int pages;
void display() {
	System.out.println(title +" "+ author+" "+ pages);
}
	public static void main(String[] args) {
		Book b1=new Book();
		Book b2=new Book();
		Book b3=new Book();
		
		b1.title="Lord adventure";
		b1.author="Sushma";
		b1.pages=1000;
		
		b2.author="arjun";
		b2.pages=65432;
		b2.title="kjfhdfcv";
		
		b3.author="Lakshi";
		b3.pages=876543;
		b3.title="amma";
		
		b1.display();
		b2.display();
		b3.display();
		
		
	}

}
