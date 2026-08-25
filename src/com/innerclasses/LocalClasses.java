package com.innerclasses;

public class LocalClasses {
private int id=200;

public void show() {
	System.out.println("shhow method is called");
}
	public static void main(String[] args) {
	int salary =50000;
	
	 class A{
		public void add() {
			System.out.println("adding");
		}
		
		
	}
	
	A a = new A();
	a.add();
	
	
	
	
	
	
//	abstract class A{
//		public void add() {
//			System.out.println("adding");
//		}
//	}
//final class A2{
//		
//	}
//	
//	
//class A1{
//		
//	}
//class A11{
//	
//}

}
	//constructor
	public LocalClasses() {
	System.out.println("constructor lo local class");
	
	class A1 {
		
	}
	}
	
	
	{
		class D{
			
		}
	}
	
	static {
		class T{
			
		}
	}
	/*
	 * int salary anedi local variable..aa method lopala scope
	 * alne class A kuda create cheste adi local class
	 * endukante  ..class ni restrict cheyadaniki
	 * inthaku mundu manam access modifiers ni use chesi restrict chesam
	 * 
	 * we can create no of local classes
	 *public,private,static,protected pettakudadu..only abstarct and final locall classes unati
	 *
	 *manam local classes ni oka constructor lo kuda call cheyachu
	 *non static block lo call cheyachu
	 *static block lo call cheyachu
	 *local class lo static methods unadavu
	 */

}


