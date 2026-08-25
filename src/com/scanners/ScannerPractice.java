package com.scanners;

import java.util.Scanner;

public class ScannerPractice {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		byte b =sc.nextByte();
		Boolean bo =sc.nextBoolean();
		float f=sc.nextFloat();
		double d = sc.nextDouble();
		short s = sc.nextShort();
		String c=sc.next();
		String cs=sc.nextLine();
		//ee inputs order lo evvakunte inputmismatchexception vastundhi
		
		
		System.out.println("Enter a number");
		System.out.println("Enter a number "+ a);
		System.out.println(b);
		System.out.println(bo);
		System.out.println(f);
		System.out.println(d);
		System.out.println(s);
		System.out.println(c);
		System.out.println(cs);
	}

}
