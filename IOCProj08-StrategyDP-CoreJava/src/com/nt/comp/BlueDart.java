package com.nt.comp;


public final class BlueDart implements ICourier {
	
	

	public BlueDart() {
		System.out.println("BlueDart.BlueDart()- 0 Param Constructor");
	}

	@Override
	public String deliver(int oid) {
		// TODO Auto-generated method stub
		System.out.println("BlueDart.deliver()");
		return oid+ "order id has been delivered successfully using BlueDart service";
	}

}
