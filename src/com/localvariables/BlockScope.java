package com.localvariables;

public class BlockScope {
/*
 * Question 2: Block Scope

Create a class BlockScope.

Requirements
Inside the main() method, write an if block.
Inside the if block:
Declare a local variable x = 100.
Print x.
After the if block ends, try to print x again.
 */
	
	public static void main(String[] args) {
		if(true) {
			int x=100;
			System.out.println(x);
		}
		//System.out.println(x);
		

	}

}
