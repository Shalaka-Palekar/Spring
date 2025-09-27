package com.nt.main;


import com.nt.comp.Vehicle;

import com.nt.factory.VehicleFactory;

public class StrategyDPTest {
	
	public static void main (String args[]) {
		Vehicle vehicle = VehicleFactory.getInstance("Electric");
		String msg =vehicle.journey("Mumbai", "Goa");
		System.out.println("StrategyDPTest.main()" + msg);
		
		
		
		
	}

}
