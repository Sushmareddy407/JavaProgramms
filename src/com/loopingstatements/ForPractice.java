package com.loopingstatements;

import java.util.Scanner;

public class ForPractice {

	public static void main(String[] args) {
//		//print the helloworld 5 times
//		for(int i=1;i<=5;i++) {
//			System.out.println("Helloworld");
//		}

//		//: Calculating Sum from 1 to 20
//		int sum=0;
//		for(int i=1;i<=20;i++) {
//			sum=sum+i;
//			
//		}
//		System.out.println(sum);

		// Palindrome Number
//		int n=121;
//		int Original=n;
//		int rev=0;
//		for(int i=1;i<=121;i++) {
//			int digit=n%10;
//			rev=rev*10+digit;
//			n/=10;
//		}
//		System.out.println(rev);
//		if(rev==Original) {
//			System.out.println("palindrome");
//		}else {
//			System.out.println("not");
//		}

//		
//		//print 1 to 100
//		for(int i=1;i<=100;i++) {
//			System.out.println(i);
//		}

		// print even no b/w 200 and 500
//		for(int i=200;i<=500;i++) {
//			if(i%2==0)
//				System.out.println(i);
//		}

		// print the no which are divisible by 7 in the range of 150 to 200
//		for(int i=150;i<=200;i++) {
//			if(i%7==0)
//				System.out.println(i);
//		}

		// print the sum of even no b/w 40 to 80
//		int sum=0;
//		for(int i=40;i<=80;i++) {
//			if(i%2==0)
//				sum=sum+i;
//				
//		}
//		System.out.println(sum);

		// print the odd b/w 200 to 25
//		for(int i=200;i>=25;i--) {
//			System.out.println(i);
//		}

		// Sum of digits of a number..12345
//		int sum = 0;
//		for (int i = 12345; i != 0; i /= 10) {
//			int n = i % 10;
//			sum = sum + n;
//		}
//		System.out.println(sum);
//
//		// Reverse a number 123456
//		int rev = 0;
//
//		for (int i = 123456; i != 0; i /= 10) {
//			rev = rev * 10 + i % 10;
//
//		}
//		System.out.println(rev);

		// Check if a number is palindrome
//		int rev = 0;
//
//int n=121;
//		for ( int i=n ; i != 0; i /= 10) {
//			rev = rev * 10 + i % 10;
//
//		}
//		System.out.println(rev);
//		if(rev==n) {
//			System.out.println("palindrome");
//		}else {
//			System.out.println("not");
//		}

		// count the no of didgits in a number 12345=5
//		int count=0;
//		for(int i=12345;i!=0;i/=10) {
//			count++;
//		}
//		System.out.println(count);

		// check the no is armstrong or not 153..
//		int sum=0;
//		int n=153;
//		for(int i=n;i!=0;i/=10) {
//		sum=sum+(i%10)*(i%10)*(i%10);
//		}
//		System.out.println(sum);
//		if(sum==n) {
//			System.out.println("armstrong");
//		}else {
//			System.out.println("not");
//		}

		// Find factorial of a number 6=6*5*4*3*2*1
//		int fact=1;
//		for(int i=4;i!=0;i--) {
//			fact=fact*i;
//		}
//		System.out.println(fact);

		// Print Fibonacci series (first 10 numbers)
//		int a=0;
//		int b=1;
//		for(int i=1;i<=10;i++) {
//			System.out.print(a+" ");
//			int c=a+b;
//			a=b;
//			b=c;
//		}

		// Take input until user enters 0, then print sum
//		Scanner sc = new Scanner(System.in);
//		int sum=0;
//		System.out.println("Enter the number");
//		int a;
//		
//		for( a=sc.nextInt();a!=0;a=sc.nextInt()) {
//			sum=sum+a;
//			
//		}
//		System.out.println(sum);

		// Multiplication Table using for loop
//		int n=8;
//		for(int i=1;i<=10;i++) {
//			System.out.println(n+" *" + i + "="+(n*i));
//		}

		// print the prime no b/w 50 to 150
//		
//		for(int i=50;i<=150;i++) {
//			int a=2;
//			while(a<i) {
//				if(i%a==0) {
//					break;
//				}
//				a++;
//			}
//			if(i==a) {
//				System.out.println(i);
//			}
//		}

		// check the no is prime or not

//	int n=4;
//	int i;
//	for( i=2;i<n;i++) {
//		if(n%i==0) {
//			break;
//		}
//	}
//			if(i==n) {
//				System.out.println("Prime");
//			}else {
//				System.out.println("not");
//			
//			
//		}
//		
//		int i;
//		int n=2;
//		for(i=600;i<689;i++) {
//			while(n<i) {
//			if(i%n==0) {
//				break;
//			}
//			n++;
//		}
//		
//		if(i==n) {
//			System.out.println(i);
//		}}

		// gcd of 2 numbers
		//12,24
		
//		int a;
//		int b = 24;
//		for( a=12;b!=a;) {
//			if(a>b) {
//				a=a-b;
//			}else {
//				b=b-a;
//			
//			}
//		
//		}
//		System.out.println(a);

//		// largest ggdigit in number 569347;
//
//		int n;
//		int max = 0;
//		for (n = 587; n != 0; n /= 10) {
//			int l = n % 10;
//			if (l > max) {
//				max = l;
//			}
//
//		}
//		System.out.println(max);

		// – Check Perfect Number using while loop
		// 6 ...1,2,3..1+2+3=6 perfect
//		int n=28;
//		int sum=0;
//		for(int a=1;a<n;a++) {
//			if(n%a==0) {
//				sum=sum+a;
//			}
//			//System.out.println(sum);
//		}
//		System.out.println(sum);
		
		
		//Display all factors of a number
		//12....2.4.6.12
		
//		int a=12;
//		for(int i=1;i<=12;i++) {
//			if(a%i==0) {
//				System.out.println(i);
//			}
//		}
		
//		//strong number..145=1!+4!+5!=145
//		
//	
//		int n = 145;
//        int original = n;
//        int sum = 0;
//
//        for (int temp = n; temp != 0; temp /= 10) {
//            int d = temp % 10;
//            int fact = 1;
//
//            // Calculate factorial of digit
//            for (int i = 1; i <= d; i++) {
//                fact *= i;
//            }
//
//            sum += fact;
//        }
//
//        System.out.println("Sum of factorials: " + sum);
//
//        if (sum == original) {
//            System.out.println(original + " is a Strong Number.");
//        } else {
//            System.out.println(original + " is NOT a Strong Number.");
//        }
        
        
        
        
		 int a = 1;
	        int b = 10000;

	        for (int temp = a; temp <= b; temp++) {
	            int n = temp;
	            int sum = 0;

	            while (n != 0) {
	                int d = n % 10;
	                int fact = 1;

	                for (int i = 1; i <= d; i++) {
	                    fact *= i;
	                }

	                sum += fact;
	                n /= 10;
	            }

	            if (sum == temp) {
	                System.out.println(temp + " is a Strong Number");
	            }
	        }
	    

    }
}

