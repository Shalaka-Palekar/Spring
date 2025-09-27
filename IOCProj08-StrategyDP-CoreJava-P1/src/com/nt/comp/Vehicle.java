package com.nt.comp;

import java.util.Arrays;
import java.util.Random;

public final class Vehicle {
	
	private IEngine engine = null;
	
	public Vehicle() {
		System.out.println("Vehicle.Vehicle() -0-param constructor");
	}

	public void setEngine(IEngine engine) {
		
		System.out.println("Vehicle.setEngine()");
		
		this.engine = engine;
	}
	
	public String journey(String start, String End) {
		
			
		String msg = engine.start();
		
		return "Journey from "+start+" to "+End+ " has been started with "+ msg;
				
	}

}
