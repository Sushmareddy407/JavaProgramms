package com.objects;

public class Objectpractice {
	
	int id;
	String name;
	
	int age;
	
	public Objectpractice() {
		id=90;
		name="sush";
		age=67;
	}
	
	public void show() {
		System.out.println("Ammu");
		System.out.println(age);
	}
	
	

	public static void main(String[] args) {
		
		Objectpractice op= new Objectpractice();
		System.out.println(op.name);
		System.out.println(op.id);
		
		Objectpractice op1= new Objectpractice();
		System.out.println(op1.name);
		System.out.println(op1.id);
	
		op.show();
		op1.show();
	}

}
/*
👉 Class anedi just blueprint/design. Aa class ni actual ga use cheyadaniki object create chestam.

Example:

Class = Student ane design
Object = actual Student



Class lo:
variables + methods define chestam

Object create chesaka:
aa variables ki values assign cheyyachu
aa methods ni call cheyyachu

new keyword tho object create chestam. Prathi object ki instance variables separate ga untayi, kabatti prathi object different values store chesukovachu.

⚠️ Kani methods ki prathi object separate copy undadu ani gurthupettuko.

Instance variables ki prathi object separate copy untundi.
Methods ki prathi object separate copy undadu. Methods common ga untayi.

Example:

s1 object → id = 101, name = Sushma
s2 object → id = 102, name = Ravi

            ↓ both can use

        study() method

So:

Variables → separate for each object
Methods   → common/shared

Example:
*/