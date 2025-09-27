package com.nt.factory;



import com.nt.comp.DiselEngine;
import com.nt.comp.ElectricEngine;
import com.nt.comp.IEngine;
import com.nt.comp.PetrolEngine;
import com.nt.comp.Vehicle;

public class VehicleFactory {
	
	
	public static Vehicle getInstance(String engineType) {
		
		System.out.println("VehicleFactory.getInstance()");

		IEngine engine =  null;
		
		if(engineType.equalsIgnoreCase("Disel")){
			engine = new DiselEngine();
			
		}else if(engineType.equalsIgnoreCase("Electric")){
			engine = new ElectricEngine();
		}else if(engineType.equalsIgnoreCase("Petrol")){
			engine = new PetrolEngine();
		}else {
			new IllegalArgumentException("Invalid engine type");
		}
		
		Vehicle vehicle = new Vehicle();
		vehicle.setEngine(engine);
		
		return vehicle;
	} 

}
