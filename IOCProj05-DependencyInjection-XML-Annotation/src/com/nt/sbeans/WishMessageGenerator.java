package com.nt.sbeans;

import java.time.*;
import java.lang.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;




@Component("wmg")
public class WishMessageGenerator {

//	@Autowired
	private LocalTime time;
//	
//	@Autowired
	private LocalDate date;
//	
	private int age;
	private String name;
	private String Lastname;
	private String lastname;
	
	public WishMessageGenerator() {
		// TODO Auto-generated constructor stub
		System.out.println("WishMessageGenerator.0-param WishMessageGenerator()");
	}
	
	@Autowired
	public WishMessageGenerator(LocalTime time,LocalDate date, int age, String name ) {
		// TODO Auto-generated constructor stub
		System.out.println("WishMessageGenerator.)-4 param WishMessageGenerator()");
		this.time= time;
		this.date= date;
		this.age= age;
		this.name= name;
	}
	
	public void setLastnamek(String Lastname) {
		
		System.out.println("WishMessageGenerator.setLastname()");
		this.Lastname= Lastname;
	}
	
	public void setlastname(String lastname) {
		
		System.out.println("WishMessageGenerator.setlastname()");
		this.lastname= lastname;
	}
	
	public String showWishMessage(String name){
		System.out.println("WishMessageGenerator.showWishMessage() time:"+time+ " date:"+date+" age:"+age+" name:"+name+ " Lastname:"+Lastname + " lastname:"+lastname );
		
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
