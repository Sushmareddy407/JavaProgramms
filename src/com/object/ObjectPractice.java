package com.object;

public class ObjectPractice {
int i,j;

public ObjectPractice() {
	i=10;
	j=20;
}

public ObjectPractice(int i ,int j) {
	this.i=i;
	this.j=j;
	
	}
/**
 * This class is used for retuning the i and j
 * 
 */
public int Test() {
	return i+j;
}

public static void main(String[] args) {
		ObjectPractice op = new ObjectPractice();
		ObjectPractice op1 = new ObjectPractice(12,40);
		ObjectPractice op2 = new ObjectPractice(45,34);
		
		System.out.println(op.Test());
		System.out.println(op1.Test());
		System.out.println(op2.Test());
		
	}
/*
 * Object is instance of class
 * class ki memory allocate cheyali ante aa class ki object create cheyali
 * 
 * we can create n nof objects for the same class
 * 
 * all the objects are individual
 * 
 * oka class instance ni vere class lo kuda access cheyachu..adi public aithe ekkadina
 * 
 * op and op1 objects diffrent
 * 
 * 
 * 
 */
}
