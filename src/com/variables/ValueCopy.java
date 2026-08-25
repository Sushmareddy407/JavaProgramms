package com.variables;

public class ValueCopy {

	public static void main(String[] args) {
		int a=10;
		int b=a;
		a=20;//a value change chesina b change kaledu, why means b ki value copy avthundhi reference kaadu
		System.out.println(a);
       System.out.println(b);
	}

}
