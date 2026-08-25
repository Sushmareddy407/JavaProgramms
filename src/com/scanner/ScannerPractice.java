package com.scanner;

import java.util.Scanner;

public class ScannerPractice {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Age");
		int age=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name");
		String Name=sc.nextLine();//nextline unnappudu... sc.nextLine pettali
		
		System.out.println(age);
		System.out.println(Name);
		
		//scanner anedi oka predefined class in util package
		//sc=object reference variable
		//new keyword used to create object
		//system.in anedi input sstream..input in tesukovadaniki use chestundhi
		//nextInt and nextLine unnappudu madhyalo sc.nextLIne ani pettali
		
		
		
		//System.out.println("Hello");
		/*
		 * 
		 * System is final class in java.lang
		 * provide access to system related like input,output and time
		 * out is object in system class type printstream
		 * println is method in printstream class
		 * hellois meg
		 * 
		 */
		
	}

}
