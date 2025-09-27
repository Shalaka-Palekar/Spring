package com.nt.sbeans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("DTDC")
@Lazy(true)
public final class DTDC implements ICourier {
	
	

	public DTDC() {
		System.out.println("DTDC.DTDC()- 0 Param Constructor");
	}

	@Override
	public String deliver(int oid) {
		// TODO Auto-generated method stub
		System.out.println("DTDC.deliver()");
		return oid+ "order id has been delivered successfully using DTDC service";
	}

}
