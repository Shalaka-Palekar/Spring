package com.nt.comp;


public final class DiselEngine implements IEngine {
	
	

	public DiselEngine() {
		System.out.println("DiselEngine.DiselEngine()- 0 Param Constructor");
	}

	@Override
	public String start() {
		// TODO Auto-generated method stub
		System.out.println("DiselEngine.start()");
		return "Disel Engine started....";
	}

}
