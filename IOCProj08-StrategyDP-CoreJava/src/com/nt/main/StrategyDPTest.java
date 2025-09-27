package com.nt.main;

import com.nt.comp.FlipCart;
import com.nt.factory.FlipCartFactory;

public class StrategyDPTest {
	
	public static void main (String args[]) {
		FlipCart fpkt = FlipCartFactory.getInstance("bluedart");
		String msg =fpkt.shopping(new String[] {"pant, shirt"}, new Double[] {100.00, 333.00});
		System.out.println("StrategyDPTest.main()" + msg);
		
		
		
		
	}

}
