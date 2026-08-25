package com.constructors;

public class Constructor1 {

	int age;
	String name;
	
	static int Number;
	 
	
	
	
	Constructor1(){
		this(10,"sush",100);
	}
	
	public Constructor1(int age, String name,int Number) {
		this.age=age;//this keyword is representing the currnet object,to aviod confusion
		this.name=name;
		this.Number=Number;
	}
	//Constructor overloading means oke class lo different constructors undadam
	//this() constructor chaining..first line lo undali..oke class lo unna constructor ni calll cheyadanki
	//super() different class lo unna constructor ni call kosam
	//constructor public,private,protected
	//overriding ledu,inherit ledu
	//private constructor ..single ton
	//static,instance,constructor
	//static block only one time
	

	public static void main(String[] args) {
		
		Constructor1 c1=new Constructor1();
		System.out.println(c1.age);
		System.out.println(c1.name);
		System.out.println(Constructor1.Number);
		
		
	}

}
