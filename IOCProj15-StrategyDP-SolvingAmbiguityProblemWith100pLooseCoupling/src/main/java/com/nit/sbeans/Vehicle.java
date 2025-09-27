package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
public class Vehicle {
	
	@Autowired
	@Qualifier("engineFactory")
	IEngine engine;

	public void journey(String start, String end) {
		
		System.out.println("journey.start" +start ); 
		engine.startEngine();
		System.out.println("journey.goining on"); 
		
		engine.stopEngine();
		System.out.println("journey.end" +end ); 
		
	}

	public Vehicle() {
		System.out.println("Vehicle.Vehicle()- 0 param constructor");
	}
}
