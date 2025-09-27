package com.nt.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("dukeBall")
public final class DukeBall implements ICricketBall {
	
	

	public DukeBall() {
		System.out.println("DukeBall.DukeBall()");
	}

	@Override
	public String bowling() {
		System.out.println("DukeBall.bowling()");
		return new Random().nextInt(11)+"-"+new Random().nextInt(5)+"-"+ new Random().nextInt(11);
	}

}
