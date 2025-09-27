package com.nt.factory;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.nt.sbeans.GMBat;
import com.nt.sbeans.ICricketBat;
import com.nt.sbeans.MRFBat;
import com.nt.sbeans.SSBat;

@Component("batBean")
public class CricketBatFactoryBean implements FactoryBean<ICricketBat> {

	@Value("${crkt.bat}")
	private String batValue;
	
	
	
	@Override
	public ICricketBat getObject() throws Exception {
		if(batValue.equals("ssBat"))
			return new SSBat();
		if(batValue.equals("gmBat"))
			return new GMBat();
		if(batValue.equals("mrfBat"))
			return new MRFBat();
		else
			throw new IllegalArgumentException("Illegal Bat type"+ batValue);
	}

	@Override
	public Class<?> getObjectType() {
		// TODO Auto-generated method stub
		return ICricketBat.class;
	}

}
