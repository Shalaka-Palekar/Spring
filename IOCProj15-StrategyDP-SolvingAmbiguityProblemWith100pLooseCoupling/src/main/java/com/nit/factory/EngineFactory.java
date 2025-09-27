package com.nit.factory;


import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.nit.sbeans.DieselEngine;
import com.nit.sbeans.ElectricEngine;
import com.nit.sbeans.IEngine;
import com.nit.sbeans.PetrolEngine;


@Component("engineFactory")
public class EngineFactory implements FactoryBean<IEngine> {
	
	@Value("${engine.Type}")
	private String engineType;

	@Override
	public IEngine getObject() throws Exception {

		if(engineType.equals("diesel")) 
			return new DieselEngine();
		else if(engineType.equals("petrol"))
			return new PetrolEngine();
		else if(engineType.equals("electric"))
			return new ElectricEngine();
		else
		 	  throw new IllegalArgumentException("Invalid Engine Type");
	}

	@Override
	public Class<?> getObjectType() {
		// TODO Auto-generated method stub
		return IEngine.class;
	}

}
