package com.nt.comp;


public final class PetrolEngine implements IEngine {
	
	

	public PetrolEngine() {
		System.out.println("PetrolEngine.PetrolEngine()- 0 Param Constructor");
	}

	@Override
	public String start() {
		// TODO Auto-generated method stub
		System.out.println("PetrolEngine.start()");
		return "Petrol Engine started....";
	}

}
