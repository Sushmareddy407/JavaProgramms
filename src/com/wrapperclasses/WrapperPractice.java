package com.wrapperclasses;

import java.util.ArrayList;

public class WrapperPractice {

	public static void main(String[] args) {
		 int i=30;
		WrapperPractice wp = new WrapperPractice();
		Integer i1 = new Integer(50);//boxing
		System.out.println(i1);
		//or
		Integer i2 = new Integer(i);//boxing

		System.out.println(i2);
		
		
		Integer i3=i;
		System.out.println(i3);//autoboxing
		
		
		Integer i4 = new Integer(i);
		int i5=i4.intValue();
		System.out.println(i5);//unboxing
		
		
		Integer i6 = new Integer(i);
		int i7=i6;
		System.out.println(i7);//Auto-unboxing
		
		
		
		
		ArrayList<Integer> al = new ArrayList<>();
		
		al.add(60);//auto boxing
		
		al.add(new Integer(60));//boxing
		
		int age=al.get(0);//unboxing
		
		
		String s="15";
		//i need to convert feom string to int
		
//		int ages =s;
//		int ages = (int)s;  cant convert
		//so we have used integer.vlaueof
		
		int age1=Integer.valueOf(s);
		
		System.out.println(age1);
		
		int age2=Integer.parseInt(s); //same as above
		System.out.println(age2);
	
		//but why valuof and parseint
		//valueof return Integer type
		//parseint return int
		Integer age3=Integer.valueOf(s);
		
		
		
	}
/*
 * the type of values stored in a variable is datatype
 * primitive datatypes
 * byte
 * short
 * int
 * long
 * float
 * double
 * char
 * boolean
 * 
 * 
 * java ia object oriented programming language....everything should be in objects
 * but becoz of this primitive datatypes java ia not 100% programming langugae
 * becoz for this primitive datatypes we can't create object
 * 
 * then java  enduku primitive datatypes ni use chestundhi
 * becoz to increase the performance..data store cheyadaniki malli object create chesi cheste ..performance taggipothundhi
 * anduke java 100% object oriented kaka poina parledu..ani ee datatypes ni use chesi data ni store chestundhi
 * 
 * 
 * collection framework lo ee datatypes ni use cheyalemu..
 * anduke wrapper classes vachai
 * 
 * The class which will wrapp the primitive datatypes
 * Byte
 * Short
 * Integer
 * Long
 * Float
 * Double
 * Character
 * Boolean
 * in wrpper classes there is no default or parameterless constructor
 * becoz these are used for storing data..
 * empty constructor ni use cheste data ni ela store chesta
 * anduke object ni create chesetappude data ninpass cheyali
 * 
 */
}
