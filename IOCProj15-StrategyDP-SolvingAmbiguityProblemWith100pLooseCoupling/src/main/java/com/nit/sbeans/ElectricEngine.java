package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("electric")
public class ElectricEngine implements IEngine {

	@Override
	public void startEngine() {
		System.out.println("ElectricEngine.startEngine()");
	}

	@Override
	public void stopEngine() {
		System.out.println("ElectricEngine.stopEngine()");
		
	}

	public ElectricEngine() {
		System.out.println("ElectricEngine.ElectricEngine()-  0 Param Constructor");
	}
	


}




