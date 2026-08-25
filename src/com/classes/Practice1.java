package com.classes;

public class Practice1 {
	//class ki memebers variables and methods kada..vatini ela access cheyala chuddam
	//variables to store the data
	//methods to perform actions
	
	//class ki memory allocate avvadu..object create chesaka avthundhi
	//ee kinda unnavi instance variables..vatini direct ga access cheyalemu..obj create cheyali
	//ee variables object ki sambandinchi
	int id=10;
	String name ="sushma";

	
	public void display() {
		System.out.println(id + " "+ name);
		
		
	}

	public static void main(String[] args) {
		Practice1 p1 =new Practice1();
		
		System.out.println(p1.id);
		System.out.println(p1.name);
		p1.display();

	}

}
