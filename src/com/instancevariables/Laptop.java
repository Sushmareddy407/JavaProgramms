package com.instancevariables;

public class Laptop {
/*
 * Create two laptop objects.

Variables

brand
ram
price

Change the price of one laptop.

Print both laptops.

Observe that the other object's price doesn't change.
 */
	
	String brand;
	int ram;
	int price;
	
	void display() {
		System.out.println(brand +" "+ram +" "+price);
	}
	
	void changePrice(int priceChange) {
		price=priceChange;
	}
	
	public static void main(String[] args) {
		Laptop l1=new Laptop();
		Laptop l2 =new Laptop();
		l1.brand="lenovo";
		l1.ram=140;
		l1.price=234567;
		
		l2.brand="HP";
		l2.ram=444;
		l2.price=34568675;
		
		l1.changePrice(987654323);
		
		l1.display();
		l2.display();
		
		

	}

}
