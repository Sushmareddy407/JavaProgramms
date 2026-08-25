package com.staticvariables;

public class Book {
/*
 * Create a Book class.

Variables:

bookName (instance)
libraryName (static)

Requirements:

Create 3 Book objects.
Set libraryName = "Central Library" using the class name.
Give each book a different name.
Print all books.
Change libraryName to "City Library".
Print all books again.

After writing the code, answer these questions:

How many copies of libraryName exist in memory?---one copy
How many copies of bookName exist in memory?--3 copy
Which memory area stores static variables? stack
Which memory area stores objects? heap
 */
	
	String bookName;
	static String libraryName;
	
	void display() {
		System.out.println(bookName + " "+libraryName);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book b1 =new Book();
		
		Book b2 =new Book();
		Book b3 =new Book();
		
		Book.libraryName="Central Library" ;
		
		b1.bookName="abc";
		b2.bookName="cdf";
		b3.bookName="efg";
		
		b1.display();
		b2.display();
		b3.display();
		Book.libraryName="City Library" ;
		b1.display();
		b2.display();
		b3.display();
		

	}

}
