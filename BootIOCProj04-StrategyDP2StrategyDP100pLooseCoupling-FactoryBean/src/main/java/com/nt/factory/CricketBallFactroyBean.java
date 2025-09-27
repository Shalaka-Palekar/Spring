package com.nt.factory;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.nt.sbeans.DukeBall;

import com.nt.sbeans.ICricketBall;

import com.nt.sbeans.OxBridgeBall;
import com.nt.sbeans.SSBall;


@Component("ballBean")
public class CricketBallFactroyBean implements FactoryBean<ICricketBall> {

	@Value("${crkt.ball}")
	private String ballValue;
	
	@Override
	public ICricketBall getObject() throws Exception {
		if(ballValue.equals("ssBall"))
			return new SSBall();
		if(ballValue.equals("dukeBall"))
			return new DukeBall();
		if(ballValue.equals("obBall"))
			return new OxBridgeBall();
		else
			throw new IllegalArgumentException("Illegal Ball type"+ballValue);
	}

	@Override
	public Class<?> getObjectType() {
		// TODO Auto-generated method stub
		return ICricketBall.class;
	}

}
