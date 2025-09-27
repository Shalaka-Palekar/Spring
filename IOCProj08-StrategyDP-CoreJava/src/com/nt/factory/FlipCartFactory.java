package com.nt.factory;

import com.nt.comp.BlueDart;
import com.nt.comp.DTDC;
import com.nt.comp.FlipCart;
import com.nt.comp.ICourier;

public class FlipCartFactory {
	
	
	public static FlipCart getInstance(String courierType) {
		
		System.out.println("FlipCartFactory.getInstance()");

		ICourier courier =  null;
		
		if(courierType.equalsIgnoreCase("dtdc")){
			courier = new DTDC();
			
		}else if(courierType.equalsIgnoreCase("bluedart")){
			courier = new BlueDart();
		}else {
			new IllegalArgumentException("Invalid courier type");
		}
		
		FlipCart fpkt = new FlipCart();
		fpkt.setCourier(courier);
		
		return fpkt;
	} 

}
