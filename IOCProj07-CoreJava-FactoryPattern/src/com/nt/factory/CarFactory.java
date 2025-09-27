package com.nt.factory;

import com.nt.comp.BudgetCar;
import com.nt.comp.ICar;
import com.nt.comp.MUVCar;
import com.nt.comp.SportCar;

public class CarFactory {

	public CarFactory() {
		// TODO Auto-generated constructor stub
		System.out.println("CarFactory.CarFactory()");
	}
	
	public static ICar getInstance(String type) {
		ICar icar = null;
		if(type.equalsIgnoreCase("MUV"))
			icar = new MUVCar();
		else if(type.equalsIgnoreCase("Maruti"))
			icar = new BudgetCar();
		if(type.equalsIgnoreCase("Bucati"))
			icar = new SportCar();
		else
			new IllegalArgumentException("Invalid Car Type");
		
		return icar ;
		
	}

}
