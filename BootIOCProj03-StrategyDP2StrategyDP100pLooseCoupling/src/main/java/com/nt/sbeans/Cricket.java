package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("crkt")
public class Cricket {
	
	@Autowired	
	@Qualifier("batValue")
	private ICricketBat iBat;
	
	@Autowired
	@Qualifier("ballValue")
	private ICricketBall iBall;
	
	
	
	public Cricket() {
		System.out.println("Cricket.Cricket()");
	}



	public String batting(String name) {
		System.out.println("Cricket.batting()");
		int score = iBat.scoreRun();
		return name + "Batname score is " +score; 
	}

	
	public String bowling(String name) {
		System.out.println("Cricket.bowling()");
		String bowlstr = iBall.bowling();
		return name + "bowling score is " +bowlstr; 
	} 

}
