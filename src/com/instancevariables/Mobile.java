package com.instancevariables;

public class Mobile {
/*
 * String company;
String model;
double price;
 */
	
	String company;
	String model;
	double price;
	
	void display() {
		System.out.println(company + " "+ model + " "+ price);
	}
	public static void main(String[] args) {
		Mobile m1=new Mobile();
		Mobile m2=new Mobile();
		Mobile m3=new Mobile();
		
		m1.company="jhfg";
		m2.company="tdrxc";
		m3.company="jhgfdx";
		
		m1.model="hmnfgt";
		m2.model="ytrdch";
		m3.model="jhgfvgrfcvg";
		
		m1.price=6543;
		m2.price=8765432;
		m3.price=98765432;
		
		m1.display();
		m2.display();
		m3.display();
		
		

	}

}
