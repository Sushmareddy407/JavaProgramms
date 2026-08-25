package com.conditionalstatements;

import java.util.Scanner;

public class SwitchPractice {

	public static void main(String[] args) {
	//even or odd
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number");
//		int a = sc.nextInt();
//		
//		int rem =a%2;
//		
//		switch(rem){
//		case 0:
//		System.out.println("Even");
//		break;
//		
//		case 1:
//			System.out.println("odd");
//			break;
//		}
		
		//operator
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter first number");
//		int a =sc.nextInt();
//		System.out.println("Enter Second number");
//		int b=sc.nextInt();
//		
//		System.out.println("Enter target operation");
//		String op=sc.next();
//		
//		switch(op) {
//		case "+":
//			int result=a+b;
//			System.out.println("output" +" "+result);
//			break;
//		case "-":
//			int result1=a-b;
//			System.out.println("output" +" "+result1);
//			break;
//		case "*":
//			int result2=a*b;
//			System.out.println("output" +" "+result2);
//			break;
//		case "/":
//			int result3=a/b;
//			System.out.println("output" +" "+result3);
//			break;
//		case "%":
//			int result4=a%b;
//			System.out.println("output" +" "+ result4);
//			break;
//		}
		
		
		
		
		//3 program
		
		System.out.println("Enter the dayname");
		String a =sc.next();
		
		switch(a) {
		case "Monday":
		case "Tuesday":
		case "Wednesday":
		case "Thrusday":
		case "Friday":
			System.out.println("Uff, its a weekday");
			break;
			
		case "Saturday":
		case "Sunday":
			System.out.println("ya..its weekend");
		}
		
		sc.close();

	}
//we are indirectly performing == operation
	//swicth ki outcomes unlimited
}
