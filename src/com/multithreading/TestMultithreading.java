package com.multithreading;

public class TestMultithreading {

	public static void main(String[] args) throws Exception {
		
		Brickdiary bd = new Brickdiary();
	
		Runnable r1=()->{
			for(int i=0;i<10000;i+=50) {
				bd.incrementBrickCount();
			}
		};
		
		
		
		Runnable r2=()->{
			for(int i=0;i<15000;i+=50) {
				bd.incrementBrickCount();
			}
		};
		
		
		
		Runnable r3=()->{
			for(int i=0;i<5000;i+=50) {
				bd.incrementBrickCount();
			}
		};
		
		Thread t1=new Thread(r1);
		t1.start();
		Thread t2=new Thread(r2);
		t2.start();
		Thread t3=new Thread(r3);
		t3.start();

		
		t1.join();
		t2.join();
		t3.join();
		
		System.out.println(bd.brickcount);
		System.out.println(bd.brickcount2);
	}

}


class Brickdiary{
	int brickcount=0;
	
	int brickcount2=0;
	public  void incrementBrickCount() {
		synchronized(this) {
		brickcount+=50;
		}
		brickcount2+=50;
	}
}