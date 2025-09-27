package com.nt.sbeans;

import java.time.*;
import java.lang.*;

public class WishMessageGenerator {

	private LocalTime time1;
	
	public WishMessageGenerator() {
		// TODO Auto-generated constructor stub
		System.out.println("WishMessageGenerator.)-param WishMessageGenerator()");
	}
	
	public void setTime(LocalTime time2) {
		
		System.out.println("WishMessageGenerator.setTime()");
		this.time1= time2;
	}
	
	public String showWishMessage(String name){
		System.out.println("WishMessageGenerator.showWishMessage()");
		
		int hour = time1.getHour();
		
		if(hour < 12)
			return "Good Morning" + name;
		else if(hour < 16) 
			return "Good Afternoon" + name;
		else if(hour < 20) 
			return "Good Evening" + name;
		else 
			return "Good Night" + name;
		
	}
	
}
