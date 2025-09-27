package com.nit.sbeans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("diesel")
@Primary
public class DieselEngine implements IEngine {

	@Override
	public void startEngine() {
		System.out.println("DieselEngine.startEngine()");
	}

	@Override
	public void stopEngine() {
		System.out.println("DieselEngine.stopEngine()");
		
	}

	public DieselEngine() {
		System.out.println("DieselEngine.DieselEngine()-  0 Param Constructor");
	}
	


}
