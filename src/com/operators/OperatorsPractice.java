package com.operators;

public class OperatorsPractice {

	public static void main(String[] args) {
		//unary
		int i=2;
		int j=4;
		
//		System.out.println(++i);
//		System.out.println(i);
//		System.out.println(i++);
//		System.out.println(i);
		
		int k=i++ + ++i + i-- - --i;
		System.out.println(k);
				
int a=10;
int b=3;

String c="20";
String d="30";

//convert string to int
int a1=Integer.parseInt(c);
int a2=Integer.parseInt(d);
System.out.println(a1);
System.out.println(a2);

//String str1 = "abc";
//int num = Integer.parseInt(str1);
//System.out.println(num);
//this will give error becoz it has abc not numbers to convert integer to string..

int b1=Integer.valueOf(c);
int b2=Integer.valueOf(d);
System.out.println(b1);
System.out.println(b2);

//convert int to string
String c1=String.valueOf(a);
String c2=String.valueOf(b);

System.out.println(c1);
System.out.println(c2);
//Integer.toString()
//Using string concatenation (+ "")
int number = 123;
String str = number + "";

System.out.println(str);



//ternary
int p=20;
int q=30;
int r=40;

int result=(p>q)
        ?(p>r?p:r)
        :(q>r?q:r);	
System.out.println(result);


//bitwise
int l=3;//0011
int m=5;//0101

System.out.println(l&m); //returns 1 if both are 1
System.out.println(l|m);//returns 1 if any is 1
System.out.println(l^m);//returns 1 if both are not true
System.out.println(~l);
System.out.println(l<<1);//0011..1011

//5 << 1 ⇒ 5 * 2 = 10
//5 << 2 ⇒ 5 * 2 * 2 = 20

//🧠 Think like this:
//20 >> 1 ⇒ 20 / 2 = 10
//20 >> 2 ⇒ 20 / 4 = 5
	}
/*
 * To perform any operation is called operation
 * 
 * Arithematic(+,-,/,*,%)
 * Relational(<,>,==,!=,<=,>=)
 * unary(++,--)
 * conditional
 * assignment(+=,-=,*=,/=,%=,..
 * logical (&&,||,!)
 * &&..true if both true
 * ||..true if one is true
 * !..true if false
 * 
 * ternary operator
 * 
 * 🧠 Java Data Type Conversion Cheat Sheet
From → To	Method or Example
int → String	String.valueOf(num)
Integer.toString(num)
num + ""
String → int	Integer.parseInt(str)
String → double	Double.parseDouble(str)
String → float	Float.parseFloat(str)
String → long	Long.parseLong(str)
String → boolean	Boolean.parseBoolean(str)
double → String	String.valueOf(d)
float → String	String.valueOf(f)
long → String	String.valueOf(l)
boolean → String	String.valueOf(bool)


❌ Integer.valueOf(String str) — Wait! It’s different!
This also takes a String, but returns an Integer object, not a primitive int.

java
Copy
Edit
String str = "123";
Integer obj = Integer.valueOf(str); // returns Integer object
int num = obj.intValue();           // you can get int from it
So:

parseInt() → returns primitive int

valueOf() → returns Integer object



bitwise operators
----------------
&,|,^,<<,>>,



instance of operator
----------------

class Shape {}
class Circle extends Shape {}
class Rectangle extends Shape {}
class Triangle extends Shape {}
🎯 Your Task:
Create a method called printShapeType(Shape s)

Inside the method, use instanceof to check:

If s is a Circle, print "It's a Circle"

If s is a Rectangle, print "It's a Rectangle"

If s is a Triangle, print "It's a Triangle"

Else, print "Unknown Shape"

In main(), create 3 objects — new Circle(), new Rectangle(), new Triangle()

Call printShapeType() for each of them.
 */
	
	
	/*
	 * 🧠 2. Simple Mnemonic – "PUAMRSBLA"
Try this memory trick:

Parentheses,
Unary (++ -- !),
Arithmetic (* / % + -),
Move (<< >>),
Relational (< > == !=),
Special Bitwise (& ^ |),
Boolean (&& ||),
Logic (?:),
Assignment (=, +=)


asscociativity...
all left to right
except unary,ternary,assignment

	 */
	
}
