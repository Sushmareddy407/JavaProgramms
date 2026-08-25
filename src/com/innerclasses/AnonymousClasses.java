package com.innerclasses;

public class AnonymousClasses {
	private int id=200;

	public void show() {
		System.out.println("shhow method is called");
	}
	public static void main(String[] args) {
		int salary =50000;
		
		
		
		
//		Class2 c = new Class2();
//c.print();


//anonymous inner class
Class1 c1=new Class1() {
	public void print() {
		System.out.println("updated print");
	}
};

c1.show();
c1.print();





Class1 c2=new Class1() {
	public void print() {
		System.out.println("updated print");
	}
};

c2.show();
c2.print();

//ela 2 times anonymous classes ni print cheste..backend dani names same ga untai..anduke java daniki numberig echindhi
//outerclass.$class
//outerclass1.$class


AbstartcAnonymous aa=new AbstartcAnonymous() {

	@Override
	public void print() {
		
		
	}
	
};

aa.show();
aa.print();//naku vaddu anduke ame print cheyle



//interface tho
StudentAnonymous s1 = new StudentAnonymous() {

	@Override
	public void attend() {
		System.out.println("attended");
		
	}

	@Override
	public int getMarks() {
		
		return 890;
	}
	
};
s1.attend();
System.out.println(s1.getMarks());


	}

}








class Class1{
	public void show() {
		System.out.println("Show method");
	}
	
	public void print() {
		System.out.println("print method");
	}
	
}



class Class2 extends Class1{
	@Override
	public void print() {
		System.out.println("updated print");
	}
}

//class1 ane class undi..ee class ni mana class ni anni daggara use chestunnam..kani oka daggara naku ee print method implemenetation nachaledu
//appudu danni ovverride cheyadaniki malli class create chesyali
//ela class2 ni malli create cheyakunda oka anonymous class ni create cheyali..becoz edi one time use kada
