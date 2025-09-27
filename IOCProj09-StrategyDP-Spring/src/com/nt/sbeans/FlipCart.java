package com.nt.sbeans;

import java.util.Arrays;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("fkpt")
public final class FlipCart {
	
	@Autowired
	@Qualifier("DTDC")
	private ICourier courier;
	
	public FlipCart() {
		System.out.println("FlipCart.FlipCart() -0-param constructor");
	}

	public void setCourier(ICourier courier) {
		
		System.out.println("FlipCart.setCourier()");
		
		this.courier = courier;
	}
	
	public String shopping(String[] items, Double[] prices) {
		
		double billAmount =0.0;
		for(double price : prices) {
			billAmount += price;
		}
		
		int i = new Random().nextInt(1000);
		
		String msg = courier.deliver(i);
		
		return Arrays.toString(items) + " itmes having billamount " +billAmount + ": "+msg;
				
	}

}
