package com.instancevariables;

public class TV {
/*
 * Create a class TV.
Instance Variables
boolean isOn = false;
int volume = 10;
Methods
turnOn();          // isOn = true
turnOff();         // isOn = false
increaseVolume();  // volume = volume + 5
decreaseVolume();  // volume = volume - 5
displayStatus();   // Print TV status and volume
 */
	
	boolean isOn=false;
	int volume=10;
	
	void turnOn() {
		isOn=true;
	}
	
	void turnOff() {
		isOn=false;
	}
	
	void increaseVolume() {
		volume=volume+5;
	}
	
	void decreaseVolume() {
		volume=volume-5;
	}
	
	void displayStatus() {
		if(isOn==true) {
			System.out.println("TV is On");
		}else {
			System.out.println("TV is OFF");
		}
		
		System.out.println(volume);
	}
	public static void main(String[] args) {
		TV t=new TV();
	    t.displayStatus();

	    t.turnOn();
	    t.increaseVolume();
	    t.displayStatus();

	    t.decreaseVolume();
	    t.displayStatus();

	    t.turnOff();
	    t.displayStatus();

	}

}
