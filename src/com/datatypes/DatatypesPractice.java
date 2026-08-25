package com.datatypes;

public class DatatypesPractice {
/*
 * Create a class DataTypesPractice.

Inside main():

1. Declare these variables
byte b = 100;
short s = 200;
int i = 300;
long l = 400L;
float f = 50.5f;
double d = 60.75;
char ch = 'A';
boolean flag = true;
2. Print
Value
Datatype
Size (in bytes)

Example:

Byte Value : 100
Size : 1 byte

Short Value : 200
Size : 2 bytes

...
3. Widening Conversion

Convert

byte → int
int → double
char → int
float → double

Print the results.

4. Narrowing Conversion

Convert

double → int
long → short
int → byte

Print the results.

5. Data Loss

Show all three types.

Fractional Loss
double price = 99.99;

Convert to int.

Range Loss
int num = 130;

Convert to byte.

Precision Loss
long salary = 12345678912345L;

Convert to float.

6. Type Promotion

Write these expressions and print the results.

System.out.println(b + s);
System.out.println(i + l);
System.out.println(f + d);
System.out.println(ch + 10);
7. Compound Assignment
byte x = 10;

x += 5;

Print x.

8. Unary Operators
byte y = 127;

y++;

System.out.println(y);

Also

int a = 5;

System.out.println(a++);
System.out.println(++a);
9. Literals

Declare

int n1 = 100;
long n2 = 100L;
float n3 = 10.5f;
double n4 = 10.5;
char c = 'Z';

Print all.

10. Character

Print

System.out.println((int)'A');
System.out.println((char)66);
System.out.println('\u0043');
System.out.println("Java\nCore");
System.out.println("A\tB");
 */
	public static void main(String[] args) {
		byte b=100;
		char c='A';
		short s=250;
		int i=3456;
		long l=8765432L;
		float f=9.987654f;
		double d=98765.987654d;
		
		System.out.println(b);
		System.out.println(Byte.MAX_VALUE);
		System.out.println(Byte.MIN_VALUE);
		System.out.println(Byte.SIZE/8);
		
		System.out.println(c);
		System.out.println(Character.MAX_VALUE);
		System.out.println(Character.MIN_VALUE);
		System.out.println(Character.SIZE/8);
		
		System.out.println(s);
		System.out.println(Short.MAX_VALUE);
		System.out.println(Short.MIN_VALUE);
		System.out.println(Short.SIZE/8);
		
		System.out.println(i);
		System.out.println(Integer.MAX_VALUE);
		System.out.println(Integer.MIN_VALUE);
		System.out.println(Integer.SIZE/8);
		
		System.out.println(l);
		System.out.println(Long.MAX_VALUE);
		System.out.println(Long.MIN_VALUE);
		System.out.println(Long.SIZE/8);
		
		System.out.println(f);
		System.out.println(Float.MAX_VALUE);
		System.out.println(Float.MIN_VALUE);
		System.out.println(Float.SIZE/8);
		
		System.out.println(d);
		System.out.println(Double.MAX_VALUE);
		System.out.println(Double.MIN_VALUE);
		System.out.println(Double.SIZE/8);
		
		//Widening or Implicit or Automatic conversion
		
		//byte-->short-->int-->long-->float->double
		//char-->int-->long-->float-->double
		
		byte b1=17;
		short s1 =b1;
		System.out.println(s1);
		
		byte b2=25;
		int i2=b2;
		System.out.println(i2);
		
		byte b3=56;
		long l2=b3;
		System.out.println(l2);
		
		byte b4=67;
		float f2=b4;
		System.out.println(f2);
		
		byte b5=89;
		double d2=b5;
		System.out.println(d2);
		
		short s3=769;
		int i3=s3;
		System.out.println(i3);
		
		short s4=7699;
		long l3=s4;
		System.out.println(l3);
		
		short s5=7696;
		float f3=s5;
		System.out.println(f3);
		
		short s6=7689;
		double d3=s6;
		System.out.println(d3);
		
		
		int i4=6789;
		long l4=i4;
		System.out.println(l4);
		
		int i5=87654;
		float f4=i5;
		System.out.println(f4);
		
		int i6=987654;
		double d4=i6;
		System.out.println(d4);
		
		long l5=8765498767777778964l;
		float f5=l5;
		System.out.println(f5);
		
		long l6=8765456987676475356l;
		double d5=l6;
		System.out.println(d5);
		
		
		float f6=789854774547.987f;
		double d6=f6;
		System.out.println(d6);
		
		/*
		 * Fractional Loss
double price = 99.99;

Convert to int.
		 */
		
		double price =99.99;
		int result=(int)price;
		System.out.println(result);
		
		/*
		 * 
Range Loss
int num = 130;

Convert to byte.
		 */
		
	int num=130;
	byte range=(byte)num;
	System.out.println(range);
	
		
		/*
		 * Precision Loss
long salary = 12345678912345L;

Convert to float.
		 */
	long salary = 12345678912345L;
	float precisinloss=salary;
	System.out.println(precisinloss);
	
	System.out.println(b + s);
	System.out.println(i + l);
	System.out.println(f + d);
	System.out.println(c + 10);
	/*
	 * byte x = 10;

x += 5;

Print x.
	 */
	
	byte x=10;
	x+=5;
	System.out.println(x);
	
	byte y = 127;

	y++;

	System.out.println(y);



	int a = 5;

	System.out.println(a++);
	System.out.println(++a);
	
	int n1 = 100;
	long n2 = 100L;
	float n3 = 10.5f;
	double n4 = 10.5;
	char ch = 'Z';
	
	System.out.println(n1);
	System.out.println(n2);
	System.out.println(n3);
	System.out.println(n4);
	System.out.println(ch);
	
	System.out.println((int)'A');
	System.out.println((char)66);
	System.out.println('\u0043');
	System.out.println("Java\nCore");
	System.out.println("A\tB");
	
	
	
	short a1=450;
	short b11=875;

	System.out.println(a1+b11);

	}

}
