package com.varaiables;

public class InstancePractice {
	int id = 407;// instance variable.....to access instance varaibles we need to create object
					// for the class
String name;
//we can initialize this string variable by using constructor

public InstancePractice() {
	this.name="Sushma";
}
	
//instance variables allocated in heap area.
	int k;
	
	public static void main(String[] args) {
		
		InstancePractice v = new InstancePractice();
		System.out.println(v.id);
		
		System.out.println(v.k);
		
		System.out.println(v.name);
		v.varShow();
		
	}
	
	
	public void varShow() {
		System.out.println(name);
	}
	


	/*
	 * variables are used to store the data .4 types of variables
	 *  1.Instance --non static----class lopala but methods ki out
	 *  2.class--static 
	 * 3.local
	 * 4.parameters
	 */

}
