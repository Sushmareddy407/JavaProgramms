package com.Memorymanagement;

public class TestMemory {

	public static void main(String[] args) {
		
		//Stack area full cheyadaniki use code
//		TestMemory t=new TestMemory();
//		t.add(1);
//
//	}
//	public void add(int i) {
//		add(i);
		
		
		//heap area full cheyadaniki use code
		int size=10;
		for(int i=0;i<Integer.MAX_VALUE;i++) {
			int arr[] = new int[size];
			size*=2;
			System.out.println(size);
					
		
}
	

}
}