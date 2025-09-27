package com.nt.comp;

import java.util.Arrays;
import java.util.Random;

public final class FlipCart {
	
	private ICourier courier = null;
	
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
