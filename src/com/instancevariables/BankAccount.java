package com.instancevariables;

public class BankAccount {
/*
 * Create a class BankAccount.

Instance Variable
double balance = 5000;
Methods
deposit()      // Add 1000 to balance
withdraw()     // Subtract 2000 from balance
display()      // Print current balance
 */
	
	double balance=5000;
	
	void deposit() {
		balance=balance+1000;
		
	}
	
	void withdraw() {
		balance=balance-2000;
	
	}
	
	void display() {
		System.out.println(balance);
	}
	public static void main(String[] args) {
		BankAccount b=new BankAccount();
		  b.display();
		    b.deposit();
		    b.display();
		    b.withdraw();
		    b.display();
		
	}

}
