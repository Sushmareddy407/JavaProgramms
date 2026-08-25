package com.datatypes;

public class DatatypesPractice {

	public static void main(String[] args) {
		System.out.println(Byte.SIZE/8);
		System.out.println(Character.SIZE/8);//boolean ki avasaram ledu only true or false
		
		System.out.println(Byte.MAX_VALUE);
		System.out.println(Byte.MIN_VALUE);
		//wrapper classes immutable..
		Integer x=10;
		
		long l=976327972165547l;
		float f1=l;
		System.out.println(f1);
		
		System.out.println(System.identityHashCode(x));
		x=20;
		System.out.println(System.identityHashCode(x));
		
		Integer a=100;
		Integer b=100;
		
		int p=10;
		byte s=(byte)p;//Explicit,unboxing,narrowing
		
		byte d=40;
		int f=d;//implicit,autoboxing,widening
		//java interger cache use chestundhi..,eans -128 to 127 varaku unna vi aithe  same object ki point avthai
		
//		a ----\
//	       --> [100]
//	b ----/
//		
//		Suppose mutable ayite:
//
//			a.value = 200;
//
//			Appudu:
//
//			a --> [200]
//			b --> [200]

		
		Integer a1 = 128;
		Integer b1 = 128;
		//Ineter cache..unadau..different objects craete avtahi 2 ..
		System.out.println(a1==b1);
		
		char ch='A';
		System.out.println(ch);
		
		char cf='B';
		int h=cf;
		System.out.println(h);
		
		char cd='C';
		System.out.println("" +cd);
		
		char cv='D';
		char cx='E';
		System.out.println('D'+'E'+"AB");
		
		System.out.println('A'+'B');
		System.out.println("A"+'B');
		System.out.println('A'+"B");
		System.out.println('A'+'B');
		
	}
/*
 * the type of values is defined by datatypes
 * 
 * 1. What are the differences between primitive and non-primitive data types?
 * primitive data types ..stack lo untai and evi fixed in size 
 * 
 * non primitive ..heap lo store avthai and deni references stack lo store avthai
 * 
 * 2. Why is String not considered a primitive data type in Java?
 * string is considered as class in java.lang pacakage ..anduke objects create chestam..anduke adi non primitive
 * datatyupe..it is considered as literal
 * 
 * 3. What is the default value of each primitive data type in Java?
 * 
 * instance varaibles and static varaibles  ki default values compiler assign chestundhi
 * but local varaibles ki assign cheyadu..manam initialize cheyali
 * 
 * 4. What is autoboxing and unboxing in Java?com.typeconverions pacakge lo chudau
 * 
 * 5. Why is float less precise than double?


float uses 32-bit (single precision)
double uses 64-bit (double precision)

So, double can store more digits with better precision.
For scientific or financial apps → prefer double.

Telugu: float కి 7 digits precision ఉంటే, double కి 15 digits వరకూ precision ఉంటుంది

6.Can we store null in primitive types?
no..in non primitives lone null ni store chestam


7.What’s the difference between == and .equals() for data types?
== for primitive types
int a=10;
int b=10;
a==b; true

== for non primitive data types
String s1 = new String("java");
String s2 = new String("java");
s1==s2 ; false  edi objects ni compare chestundhi
s1.equals(s2); true    edi content ni compare chestundhi

String s1 = "hello";
String s2 = "hello";

System.out.println(s1 == s2);         // true ✅
System.out.println(s1.equals(s2));    // true ✅

Is Java a strongly typed or loosely typed language?
java is strongly typed language..becoz we have to declare varbale type

Can a char be assigned to an int and vice versa?

Yes. char → int is implicit (because char is 16-bit unsigned)
int → char requires explicit casting


What is type casting? How is it done?

Widening (implicit): byte → short → int → long → float → double

Narrowing (explicit): double → float → long → int → short → byte
Example:


Why is String not a primitive data type?

Because it’s a class (object). It offers many methods, immutability, and is reference-based.


What is autoboxing and unboxing?

🔸 Autoboxing: Converting primitive → wrapper object
🔸 Unboxing: Wrapper → primitive


What is the difference between primitive and reference types in memory?

Primitive types → stored in stack

Reference types → object in heap, reference in stack


Is int[] a primitive or reference type?

It's a reference type (array is an object in Java)




Why are wrapper classes immutable?
Integer a=10
a=20

ippudu ..ame avthundhi
memory lo a=10 undi
malli a=20 create avthundhi




For caching, thread safety, and data consistency (as discussed earlier)




Java is strongly typed — all variables must be declared with a type before use.

Is int[] a primitive or reference type?

It's a reference type (array is an object in Java)




 * 
 */
}
