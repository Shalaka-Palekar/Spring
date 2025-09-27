package com.nt.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("ssBat")
public final class SSBat implements ICricketBat {

	
	
	public SSBat() {
		System.out.println("SSBat.SSBat()");
	}

	@Override
	public int scoreRun() {
		System.out.println("SSBat.scoreRun()");
		return new Random().nextInt(250);
	}

}
