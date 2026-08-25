package com.methods;

public class MethodsPractice {
int currentBalance=500;
	public static void main(String[] args) {
		MethodsPractice m = new MethodsPractice();
		m.greetCustomer();
		System.out.println(MethodsPractice.sayHello());
		m.deposit(400);
		
		m.withdrawel(300);
		System.out.println(m.checkBalance());
	}

	public void greetCustomer() {
		System.out.println("Hi");
	}
	
	
	public static  String sayHello() {
		return "Hello";
	}
	
	public  void deposit(int amount) {
		currentBalance=currentBalance+amount;
		System.out.println(currentBalance);
	}
	
	public void withdrawel(int amount) {
		currentBalance=currentBalance-amount;
		System.out.println(currentBalance);
	}
	
	public  int checkBalance() {
		return currentBalance;
	}
	/*
	 * methods are block of code
	 * code reusability,maintability..
	 */
}