package com.interface2.functionalinterface;
import java.lang.FunctionalInterface;

@FunctionalInterface

public interface Car {
/*
 * functional interface ante...oka interface lo max only one abstarct method undali
 * adi java 8 lo techaru ...endukante..lambda expressions and streams ni implement cheydaniki
 * but we can add n no of non abstarct methods
 * 
 * 
 * in built ga mana project lo functional interfaces unnai
 * project..jre system library..rt.jar..java.util.function lo unnai
 */
	
	public void drive();
	
	default void print() {
		
	}
	
static void printmethod() {
		
	}


}

