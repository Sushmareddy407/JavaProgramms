package com.localvariables;

public class LocalVariableLifetime {
/*
 * Create a class LocalVariableLifetime.

Requirements
Create a method named display().
Inside the method:
Declare a local variable count = 1.
Increment count by 1.
Print count.
In the main() method:
Create an object.
Call display() three times.
 */
	
	void dispaly() {
		int count=1;
		count++;
		System.out.println(count);
	}
	public static void main(String[] args) {
		LocalVariableLifetime l=new LocalVariableLifetime();
		l.dispaly();
		l.dispaly();
		l.dispaly();
		

	}

}
