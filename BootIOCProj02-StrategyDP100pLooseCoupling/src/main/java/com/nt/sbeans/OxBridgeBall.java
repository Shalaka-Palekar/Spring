package com.nt.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("obBall")
public final class OxBridgeBall implements ICricketBall {
	
	

	public OxBridgeBall() {
		System.out.println("OxBridgeBall.OxBridgeBall()");
	}

	@Override
	public String bowling() {
		System.out.println("OxBridgeBall.bowling()");
		return new Random().nextInt(11)+"-"+new Random().nextInt(5)+"-"+ new Random().nextInt(11);
	}

}
