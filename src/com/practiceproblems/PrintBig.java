package com.practiceproblems;

import java.util.Scanner;

public class PrintBig {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter first number");
//		int a= sc.nextInt();
//		System.out.println("Enter second number");
//		int b= sc.nextInt();
//		
//		if(a>b) {
//			System.out.println("The Biggest Number is " + a);
//			
//		}else {
//			System.out.println("The Biggest Number is " + b);
//		}
		
//		System.out.println("Enter Age");
//		int age= sc .nextInt();
//		
//		if(age<18) {
//			System.out.println("Minor");
//			
//		}else if(age>=60) {
//			System.out.println("Senior Citizen");
//		}else  {
//			System.out.println("Adlut");
//		}

		
		System.out.println("Enter first Number");
		int a= sc.nextInt();
		
		System.out.println("Enter second Number");
		int b= sc.nextInt();
		
		System.out.println("Enter target  operation");
		String op = sc.next();
		
		switch(op) {
		case "+":
			int c=a+b;
			System.out.println(c);
			break;
		
		case "-":
			int c1=a-b;
			System.out.println(c1);
			break;
			
		case "*":
			int c2=a*b;
			System.out.println(c2);
			break;
		case "/":
			int c3=a/b;
			System.out.println(c3);
			break;
			
		case "%":
			int c4=a%b;
			System.out.println(c4);
			break;
			
			default:System.out.println("Entered operation is wrong");
			break;
				
		}
		
		}

}
