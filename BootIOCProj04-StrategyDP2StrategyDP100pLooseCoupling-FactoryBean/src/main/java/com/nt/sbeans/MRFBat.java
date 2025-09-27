package com.nt.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("mrfBat")
public final class MRFBat implements ICricketBat {

	
	
	public MRFBat() {
		System.out.println("MRFBat.MRFBat()");
	}

	@Override
	public int scoreRun() {
		System.out.println("MRFBat.scoreRun()");
		return new Random().nextInt(250);
	}

}
