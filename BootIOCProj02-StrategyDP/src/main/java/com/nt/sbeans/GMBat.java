package com.nt.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("gmBat")
public final class GMBat implements ICricketBat {

	
	
	public GMBat() {
		System.out.println("GMBat.GMBat()");
	}

	@Override
	public int scoreRun() {
		System.out.println("GMBat .scoreRun()");
		return new Random().nextInt(250);
	}

}
