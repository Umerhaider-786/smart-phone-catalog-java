package com.umer.spring;

//Implementation of Products interface
public class SmartPhones implements Products {
	
    @Override
    public void printMessage() {
    	// Prints message specific to SmartPhones
        System.out.println("SmartPhones catalog: Latest smartphones available!");
    }
}