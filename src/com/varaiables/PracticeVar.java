package com.varaiables;

public class PracticeVar {
	int b;
	int x=10;
	
	static int g=246;
	public static void main(String[] args) {
		//local variables
		int a=10;
		//static int r=8;//static pettalm
		System.out.println(a);
		PracticeVar pv = new PracticeVar();
		
		System.out.println(pv.b);
		System.out.println(pv.x);
		pv.show();
		System.out.println(g);
	}
	
	public void show()
	{
		PracticeVar pv = new PracticeVar();
		System.out.println(pv.x);
		System.out.println(g);
		
	}

	
}
