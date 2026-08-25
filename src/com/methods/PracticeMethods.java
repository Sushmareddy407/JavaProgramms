package com.methods;

public class PracticeMethods {
	int a=10;
	int b=30;

	public static void main(String[] args) {

System.out.println(Math.sqrt(25));//predefined methods
PracticeMethods pm =new PracticeMethods();

pm.show();//userdefined methods
pm.display(10, 30);

int x=pm.getValue();
System.out.println(x);
System.out.println(pm.checkBalance());
System.out.println(pm.add(23, 38));

if(pm.validateLogin("Admin","Password")) {
	System.out.println("Login Success");
}
//pm.recursionPract();
System.out.println(pm.fact(6));


	}
	public void show() {
		System.out.println("abc");
		
	}
	public void display(int a,int b) {
		System.out.println(a+b);
	}
	public int getValue() {
		return 100;
	}
	public int checkBalance() {
		return 5000;
	}
	public int add(int c,int d) {
		return c+d;
	}
	
	boolean validateLogin(String Username,String Password) {
		if(Username.equals("Admin") && Password.equals("Password")) {
			return true;
		}else {
			return false;
		}
		
		
	}
	public void recursionPract() {
		System.out.println("recursion practice..self method");
		recursionPract();
		}
	
	public int fact(int n) {
		if (n==1)
			return 1;
		return n*fact(n-1);
	}

}

/*
 * methods ..
 * 1.no parameters ..no return
 * 2.parameters no return
 * 3.No parameters ..return ...ATM machine lo use chestam..
 * 4.parameters return
*/
