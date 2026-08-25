package com.objectsinjava;

public class OjectsPractice {
	
	int a=10;
	String name="Arjun";
	
	void display() {
		System.out.println(name + " "+a);
	}
	
	int b;
	String subject;
	
	public OjectsPractice(int b,String subject) {
		//this();
		this.b=b;
		this.subject=subject;
		
	}
	
	int c;
	String address;
	public OjectsPractice() {
		c=498;
		address="jsdgaf";
	}
	int x;
	String abc;
	public OjectsPractice(String abc,int x) {
		this(3456,"sdfajn");
		this.abc=abc;
		this.x=x;
				
		
	}
	public static void main(String[] args) {
		OjectsPractice op = new OjectsPractice(40, "JAVA");
		OjectsPractice op1 = new OjectsPractice("ahjadsv", 124);
		OjectsPractice op2 = new OjectsPractice();
		System.out.println(op.a);
		System.out.println((op.name));
		op.display();
		System.out.println(op.b);
		System.out.println(op.subject);
		
		System.out.println(op2.c + " "+op2.address); 
		System.out.println(op1.abc + " "+op1.x);
		
		
	}

}
