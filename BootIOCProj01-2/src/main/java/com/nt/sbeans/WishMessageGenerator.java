package com.nt.sbeans;

import java.time.*;
import java.lang.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component("wmg")
public class WishMessageGenerator {


	private LocalTime time;
	
	@Autowired
	public void setTime(LocalTime time) {
		this.time = time;
	}
	
	
//	@Autowired
//	@Qualifier("ldate4")
//	public void putDate(LocalDate date) {
//		this.date = date;
//	}
//
//
//	@Autowired
//	@Qualifier("ldate3")
//	public void setDate(LocalDate date) {
//		this.date = date;
//	}
	
	

	@Autowired
	private LocalDate date;
//	

	
	public WishMessageGenerator() {
		// TODO Auto-generated constructor stub
		System.out.println("WishMessageGenerator.0-param WishMessageGenerator()");
	}
	
	@Autowired
	public WishMessageGenerator(LocalTime time, @Qualifier("ldate2")LocalDate date ) {
		// TODO Auto-generated constructor stub
		System.out.println("WishMessageGenerator.)-4 param WishMessageGenerator()");
		this.time= time;
		this.date= date;

	}
	
	
	public String showWishMessage(String name){
		System.out.println("WishMessageGenerator.showWishMessage() time:"+time+ " date:"+date );
		
		int hour = time.getHour();
		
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
