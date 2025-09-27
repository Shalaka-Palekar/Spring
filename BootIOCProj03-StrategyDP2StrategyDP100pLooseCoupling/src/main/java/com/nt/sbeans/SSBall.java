package com.nt.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("ssBall")
public final class SSBall implements ICricketBall {
	
	

	public SSBall() {
		System.out.println("SSBall.SSBall()");
	}

	@Override
	public String bowling() {
		System.out.println("SSBall.bowling()");
		return new Random().nextInt(11)+"-"+new Random().nextInt(5)+"-"+ new Random().nextInt(11);
	}

}
