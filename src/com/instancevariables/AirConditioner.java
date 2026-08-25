package com.instancevariables;

public class AirConditioner {
/*
 * Create a class AirConditioner.

Instance Variables
boolean isOn = false;
int temperature = 24;
Methods
turnOn();             // isOn = true
turnOff();            // isOn = false
increaseTemperature(); // temperature = temperature + 1
decreaseTemperature(); // temperature = temperature - 1
displayStatus();      // Print AC status and temperature
In main()
Display the initial status.
Turn the AC ON.
Decrease the temperature twice.
Display the status.
Increase the temperature once.
Display the status.
Turn the AC OFF.
Display the status.
 */
	boolean isOn=false;
	int temperature=24;
	void turnOn() {
		isOn=true;
	}
	void turnOff() {
		isOn=false;
	}
	
	void increaseTemperature() {
		temperature=temperature+1;
	}
	void decreaseTemperature() {
		temperature=temperature-1;
	}
	void displayStatus() {
		if(isOn==true) {
			System.out.println("AC ON");
		}else {
			System.out.println("AC OFF");
		}
		System.out.println(temperature);
	}
	
	public static void main(String[] args) {
		AirConditioner ac =new AirConditioner();
		ac.displayStatus();
		ac.turnOn();
		ac.decreaseTemperature();
		ac.decreaseTemperature();
		ac.displayStatus();
		ac.increaseTemperature();
		ac.displayStatus();
		ac.turnOff();
		ac.displayStatus();
		

	}

}
