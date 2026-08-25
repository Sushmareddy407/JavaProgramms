package com.thiskeyword;

public class ThisPractice {
int age =40;
	public static void main(String[] args) {
		ThisPractice t=new ThisPractice();
		t.setAge(30);
		System.out.println(t.getAge());
		
		ThisPractice t1=new ThisPractice();
		t1.setAge(34);
		System.out.println(t1.getAge());
		ThisPractice t2=new ThisPractice();
		t2.setAge(67);
		System.out.println(t2.getAge());
		ThisPractice t3=new ThisPractice();
		t3.setAge(90);
		System.out.println(t3.getAge());
		ThisPractice t4=new ThisPractice();
		t4.setAge(35);
		System.out.println(t4.getAge());
		
		
		
		
	

	}
/*
 * this is a keyword
 * to access the instance variables..this is used
 */
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		//new ThisPractice().age = age;
		this.age=age;
	}
	
	//blocks..edi instance variable ni print chestundhi..oka object create aina prati sari edi execute avthundhi
//	{
//		System.out.println(this.age);
//	}
	
	
	
	

	public ThisPractice() {
		System.out.println(this.age);
	}
	
	//t.getAge 40 ni print chestundhi...becoz..new ThisPractice().age=age anedi anonymous object kabbati..adi destroy aipoi..heap space lo unna
	//instance variable ni print chestundhi
	//ala kakunda undali nate  this.age=age evvali appudu setAge lo unnadi print avthundhi
	//this keyword only non static methods lo call cheyali,constructors,interfaces,abstarct methods
	
	//manma enni objects create chesina dani references anni print avthai
	
	
	//interfaces lo kuda this use cheyachi..but not for instance variables...inteface ni implements chese class yokka detils ni print cheydaniki 
	//use chestam
	
}
