package com.loopingstatements;

import java.util.Scanner;

public class WhilePractice {

	public static void main(String[] args) {
		int i=0;
		while(i<10) {
			System.out.println(i);
			i++;
			
		}

//print 1 to 100 
//		int i=1;
//		while (i<=100) {
//			System.out.println(i);
//			i++;
//		}
//		
		// print even no b/w 200 and 500
//		int j=200;
//		while (j<=500) {
//			if(j%2==0)
//				System.out.println(j);
//			j++;
//		}

		// print the no which are divisible by 7 in the range of 150 to 200
//		int j=150;
//		while (j<=200) {
//			if(j%7==0)
//				System.out.println(j);
//			j++;
//		}

		// print the sum of even no b/w 40 to 80
//		int j = 40;
//		int sum = 0;
//		while (j <= 80) {
//			if (j % 2 == 0) {
//				sum = sum + j;
//				System.out.println(j);
//
//			}
//			j++;
//
//		}
//		System.out.println(sum);
//		

		// print the odd b/w 200 to 25
//		int i=200;
//		while (i>=25) {
//			if(i%2!=0)
//			System.out.println(i);
//			i--;
//		}

		// Sum of digits of a number..12345
//		int num=12345;
//		int sum=0;
//		while (num>0) {
//			sum=sum+num%10;
//			num/=10;
//		}
//		System.out.println(sum);

		// Reverse a number 123456

//		int num=123456;
//		int rev=0;
//		while(num>0) {
//			rev=rev*10+num%10;
//			num/=10;
//		}
//		System.out.println(rev);

		// Check if a number is palindrome
//		int num=121;
//		int original =num;
//		int rev=0;
//		while(num>0) {
//			rev=rev*10+num%10;
//			num/=10;
//			
//		}
//		System.out.println(rev);
//		if(rev==original) {
//			System.out.println("Palindrome");
//		}else {
//			System.out.println("not a palindrome");
//		}

		// count the no of didgits in a number 12345=5
//		int num=12345;
//		int count=0;
//		while(num>0) {
//			count++;num/=10;
//			
//			
//		}
//		System.out.println(count);

		// check the no is armstrong or not 153..
//		int num=153;
//		int sum=0;
//		int originalNum=num;
//		while(num>0) {
//			sum=sum+((num%10)*(num%10)*(num%10));
//			num/=10;
//		}
//		System.out.println(sum);
//		if(sum==originalNum) {
//		System.out.println("armstrong");
//		}else {
//			System.out.println("not");
//		}

		// Find factorial of a number 6=6*5*4*3*2*1
//		int num=4;
//		int fact=1;
//		while(num>0) {
//			fact=fact*num;
//			num--;
//			
//		}
//		System.out.println(fact);

		// Print Fibonacci series (first 10 numbers)
		// 0, 1, 1, 2, 3, 5, 8, 13, ...
//		int num = 10;
//		int a = 0;
//		int b = 1;
//		// int c=a+b;
//		while (num > 0) {
//			System.out.print(a + " ");
//			int c = a + b;
//			a = b;
//			b = c;
//
//			num--;
//		}

		// Take input until user enters 0, then print sum
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter thr number");
//		int num=sc.nextInt();
//		int sum=0;
//		while(num!=0) {
//			sum=sum+num;
//			num=sc.nextInt();
//		}
//System.out.println(sum);

//Multiplication Table using while loop
//		int num=5;
//		int i=1;
//		while(i<=10) {
//			System.out.println(num+"*"+ i+" "+ "="+ (num*i));
//			i++;
//		}

		// print the prime no b/w 50 to 150
//		int a=50;
//		int b=150;
//		 while (a <= b) {
//	            int i = 2;
//	            while (i < a) {
//	                if (a % i == 0) {
//	                    break; // not a prime
//	                }
//	                i++;
//	            }
//
//	            if (i == a) { // loop completed → it's prime
//	                System.out.println(a);
//	            }
//
//	            a++; // go to next number
//	        }

		// check the no is prime or not
//int a=4;
//
//	int i=2;
//	while(i<a) {
//		if(a%i==0) {
//			break;
//		}
//		i++;
//	}
//	if(i==a) {
//		System.out.println("Prime");
//	}else {
//		System.out.println("not");
//	}

//		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter first number: ");
//		int a = sc.nextInt();
//		System.out.print("Enter second number: ");
//		int b = sc.nextInt();
//
//		while (b != 0) {
//			int temp = b;
//			b = a % b;
//			a = temp;
//		}
//
//		System.out.println("GCD is: " + a);
//gcd of 2 no
//		int a=24;
//		int b=34;
//		while(a!=b) {
//			if(a>b) {
//				a=a-b;
//			}else {
//				b=b-a;
//			}
//			
//		}
//		System.out.println(a);
		
		
		
		
		//calculator program
		
		
//		--- Calculator Menu ---
//		1. Addition
//		2. Subtraction
//		3. Multiplication
//		4. Division
//		5. modulo
//		6. Exit
//		Enter your choice: 1
//		Enter first number: 25
//		Enter second number: 15
//		Result: 40.0
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("-----Calculator Menu---");
//		System.out.println("1.Addition");
//		System.out.println("2.Subtraction");
//		System.out.println("3.Multiplication");
//		System.out.println("4.Division");
//		System.out.println("5.Exit");
//		
//		System.out.println("Enter your choice");
//		int a=sc.nextInt();
//		
//		if(a>5) {
//			System.out.println("Invalid");
//		}
//		System.out.println("Enter first number");
//		int b=sc.nextInt();
//		System.out.println("Enter Second number");
//		int c= sc.nextInt();
//		
//		switch(a) {
//		case 1:
//			int result=b+c;
//			System.out.println(result);
//			break;
//			
//		case 2:
//			int result1=b-c;
//			System.out.println(result1);
//			break;
//			
//		case 3:
//			int result2=b*c;
//			System.out.println(result2);
//			break;
//			
//		case 4:
//			if(c!=0) {
//			int result3=b%c;
//			System.out.println(result3);
//			}else {
//				System.out.println("cant divide by zero");
//			}
//			break;
//			
//		case 5:
//			if(c!=0) {
//			int result4=b/c;
//			System.out.println(result4);
//			}else {
//				System.out.println("Cant divide by zero");
//			}
//			break;
//			
//			
//			default:{
//				System.out.println("invalid");
//				break;
//			}
//		}
//		sc.close();	
		
//		Enter username: admin
//		Enter password: 123
//		Invalid credentials. Try again.
		
//		String username = "admin";
//		String password ="123";
//		int attempts=0;
//		
//		Scanner sc = new Scanner(System.in);
//		while(attempts<3) {
//		System.out.println("Enter username");
//		String user=sc.next();
//		
//		System.out.println("enter password");
//		String pass=sc.next();
//		
//		if((user.equals(username)) && (pass.equals(password))) {
//			System.out.println("login successful");
//		}else {
//			System.out.println("Invalid credential.Try again");
//			attempts++;
//		}
//		
//		}
//		if(attempts==3)
//		{
//			System.out.println("Too many attempts..account locked");
//		}
//		
//		sc.close();
		
		
		
		
		
		
		
		
//		Find largest digit in a number
//  int a=23697;
//  int max=0;
//  while(a!=0) {
//	int digit =a%10;
//	  if(digit>max) {
//		  max=digit;
//	  }
//	  a/=10;
//
//  }
//  System.out.println(max);
  
		//Find LCM of two numbers
		
		
		//Display all factors of a number
		//12....2.4.6.12
		
//		int n=12;
//		int i=1;
//		while(i<=n) {
//			if(n%i==0) {
//				System.out.println(i);
//			}
//			i++;
//		}
		
		//– Check Perfect Number using while loop
  //6  ...1,2,3..1+2+3=6 perfect
		
//		int n=78;
//		int Original=n;
//		int i=1;
//		int sum=0;
//		while(i<n) {
//			if(n%i==0) {
//				//System.out.println(i);
//				sum=sum+i;
//				//System.out.println(sum);
//			}
//			i++;
//		}
//		if(Original==sum) {
//			System.out.println("perfect");
//		}else {
//			System.out.println("not");
//		}
		
}
}