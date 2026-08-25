package com.constructors;

public class ConstructorPractice {
 int i;
 String name;


ConstructorPractice(){
	this(20,"sushma");
}

ConstructorPractice(int i,String name){
	this.i=i;
	this.name=name;
}

	public static void main(String[] args) {
		ConstructorPractice c= new ConstructorPractice();
		
		System.out.println(c.i);
		System.out.println(c.name);
//		
//		System.out.println(c.i);

	}
	
//	public ConstructorPractice() {
//		System.out.println("this is no argument constructor.created by user");
//	}
	
	
//	public ConstructorPractice(int a) {
//		System.out.println(a);
//	}
//	
//	public ConstructorPractice() {
//		i=60;
//		//System.out.println(i);
//	}
//	
	//only public,private,protected constructors untai
	
//	private ConstructorPractice() {
//		System.out.println("hi");
//	}
/*
 * these are called when object is created
 * object is created for memory allocation for class to access any elemnt in class
 * 
 * there is a default constructor
 * default constructors are always public..ante java create chesedi
 */
}
