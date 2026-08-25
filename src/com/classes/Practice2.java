package com.classes;

public class Practice2 {
	int id;
	String name;
	
	public void display() {
		System.out.println(id + " "+ name);
	}

	public static void main(String[] args) {
		Practice2 p2 = new Practice2();
		p2.id=10;
		p2.name="Arjun";
		
		System.out.println(p2.id);
		System.out.println(p2.name);
		p2.display();
		
		Practice2 p3 = new Practice2();
		p3.id=30;
		System.out.println(p3.id);
		
		//oka class ki multiple objects create cheyachu
		

	}

}
