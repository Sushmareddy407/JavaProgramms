package com.varaiables;

public class LocalPractice {

	public static void main(String[] args) {

		int i = 20;
		String name = "nirvik";
		
//		int k;
//		System.out.println(k);//it is throwing error..in local variables the values must be initilaized..instance and class lo ala kadu ..intilize cheyakundaaunte 
		//default values vastai
		
		System.out.println(i);
		System.out.println(name);
		LocalPractice l = new LocalPractice();
		l.show2();
		LocalPractice.show1();
	
	}
	
	public static void show1() {
		int i=39;
		String name ="sadz";
		System.out.println(i);
		System.out.println(name);
	}
	
	
	public  void show2() {
		 int i=35;
		String name ="lakshi";
		System.out.println(i);
		System.out.println(name);
	}
	/*local  variables
	 * Within the methods..create chestam
	 * static keyword local lo pettamu
	 * 
	 * 
	 * parametrs and local variables are same ..local varaibles ki initialize chestam...but parametrs ni malli chetam
	 * 
	 */
}
