package com.varaiables;

public class ClassVarPractice {
	static int i=10;
	static int j;	
	
	
//	ClassVarPractice(){
//		this.j=29;
//	}
	
	ClassVarPractice(int j){
		this.j=j;
	}
	
	static int k;

	public static void main(String[] args) {
	
		ClassVarPractice c= new ClassVarPractice(70);
		System.out.println(i);
		c.show();
		
		System.out.println(k);
		System.out.println(j);
	}
	
	public void show() {
		//ClassVarPractice.i=30;
		System.out.println(i);
	}
/*
 * class variables also called as static variables
 * static variables are shared among the class.means oka static variable ni change cheste adi ekkada enni methods lo unna change avthundhi
 * 
 * 
 */
}
