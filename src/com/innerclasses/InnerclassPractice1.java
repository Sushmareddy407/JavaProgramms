package com.innerclasses;

public class InnerclassPractice1 {
private int id =101;
	public static void main(String[] args) {
	System.out.println("class1");

//	InnerclassVariable iv= new InnerclassVariable();
	InnerclassPractice1 ic=new InnerclassPractice1();
	//InnerclassVariable iv= ic.new InnerclassVariable();//or
	InnerclassVariable iv1=new InnerclassPractice1().new InnerclassVariable();
	iv1.show();
	Testclass tc4= new InnerclassPractice1().new Testclass();
	tc4.getID();
	
	InnerclassPractice5 ic5=ic.new InnerclassPractice5();
	ic5.getEmployee();
	System.out.println(ic5.getEmployee());
	ic5.getName();
	
	InnerclassPractice6 ic6=ic.new InnerclassPractice6();
	ic6.getName();
	
	//static class lki object create cheyadam
	InnerclassPractice7 ic7= new InnerclassPractice1.InnerclassPractice7();
	ic7.getExtends();
	}
	
	
	public class InnerclassVariable extends Student{
		private int id =102;
		public void show() {
			int id =103;
			System.out.println(id);//it will check method lopala unna varaibles ni print chestundhi...103
			System.out.println(this.id);//inner class lo unna variable ni print chestunddhi
			System.out.println(InnerclassPractice1.this.id);//outer class lo unna variables ni print chestundhi
			
			System.out.println(getMarks());
			
		}
		//ekkada marks ni override cheyachu...called method overriding
		@Override
		public int getMarks() {
			return 6666;
		}
		
		
	
	}
	
	
//	
	public class Testclass extends Student2{
	

		@Override
		public void getID() {
			System.out.println("id given");
			
		}
	}
	public  class InnerclassPractice5 implements Employee{

		@Override
		public int getEmployee() {
			//System.out.println("emplemts");
			return 34;
		}

		@Override
		public void getName() {
			System.out.println("sushma");
		}
		
	}
	
	public  class InnerclassPractice6 extends InnerclassPractice5{

	public void getExtends() {
		getName();
	}
		
	}
	
	
	
	public static class InnerclassPractice7 {

	public void getExtends() {
		System.out.println("extends");
	}
		
	}
	
	
	
//	
//private abstract class InnerclassPractice6{
//	
//	}
//
//protected final class InnerclassPractice7{
//	
//}
	

	//protected Static class InnerclassPractice7{
	//	
	//}




}





 class InnerclassPractice2 {

//	public static void main(String[] args) {
//		System.out.println("class2");
//	}

}


 class InnerclassPractice3 {

//	public static void main(String[] args) {
//		System.out.println("class3");
//	}

}


 class InnerclassPractice4 {

//	public static void main(String[] args) {
//		System.out.println("class4");
//	}

}


/*
 * can we have more than one class in java file:yes
 * can we have more than one public class file in java file:no
 * how many clas files generated when multiple classes are present in java file:enni classes unte anni class files vastai
 * can we main method in all the classes present in root level of java file:yes
 * If a java file contains more than one file at root level then they considered as inner classes: no
 * 
 * Innerclass:inside class another class.
 * types of innerclass:1.non static innerclasses 2.static innerclasses(1,2 are nested classes) 3.local classes 4.anonymous classes
 * 
 * why inner classes introduced...we can access private members in inner classes
 * i have class and i dont want to access anybody my class ..we can use inner classes
 * can we have more than one inner class inside class: yes...names should be unique
 * 
 * how can we recongnize any generated class file as outer class oe inner class:open eclipse workspace in that we can observe..outerclass$innerclass.class 
 * 
 * inner class ki accessbility modifier set cheyakunte by deafulu adi default
 * can we create public,private,protected innerclass:yes
 * can we create static/final/abstarct inner classes:yes
 * can we have main inside innerclass:no
 * how to access the outer class variable when they are duplicated in inner class:this.is or classname.this.id
 * can an innerclass extend any non abstar t class:yes..see student class
 * can an innerclass extend abstarct class: yes..see student2
 * can innerclass implement interface: yes..see employee
 * can we extend innerclass in another inner class: yes
 * can we call  inner class outside outser class:
 * 
 * 
 * 
 * 
 */
