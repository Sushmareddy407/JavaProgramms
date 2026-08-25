package com.ternaryoperator;

public class TernaryPractice {

	public static void main(String[] args) {
		int i=10;
		int j=20;
		if(i>j)
			System.out.println("max is"+ i);
		else
			System.out.println(j);
		
		
		
		int max;
		max=(i>j)?i:j;
		System.out.println(max);
		
		
		System.out.println((i>j)?i:j);
		
		System.out.println((i%2==0)?"even":"odd");
		
		
		
		
		System.out.println((i==0)?"zero":((i>0)?"Positive":"negative"));
	}
/*
 * it is conditional operator To replace the simple if else  statements...java 1.0
 * condition?expression1:expression2
 * ternary ante..composed of three parts
 * 
 * ternary lo blocks ni use cheyalemu
 * and ternary lo em aina retuen chese laga undali..void undakudadu
 */
}
