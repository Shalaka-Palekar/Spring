package com.nt.comp;

public class ElectricEngine implements IEngine{
	
	

	public ElectricEngine() {
		System.out.println("ElectricEngine.ElectricEngine()- 0 Param Constructor");
	}

	@Override
	public String start() {
		// TODO Auto-generated method stub
		System.out.println("ElectricEngine.start()");
		return "Electric Engine started....";
	}

}
