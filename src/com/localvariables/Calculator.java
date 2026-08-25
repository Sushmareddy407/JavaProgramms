package com.localvariables;

public class Calculator {
/*
 * Question 1: Basic Local Variables + Arithmetic

Create a class Calculator.

Inside a method calculate():

Declare two local variables a = 20 and b = 10.
Print:
Sum
Difference
Product
Quotient
Remainder

Concepts Covered:

✅ Local variables
✅ Initialization
✅ Arithmetic operators
✅ Method scope
 */
	void calculate() {
		int a=20;
		int b=10;
		
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
	}
	public static void main(String[] args) {
	Calculator c= new Calculator();
	c.calculate();
	

	}

}
