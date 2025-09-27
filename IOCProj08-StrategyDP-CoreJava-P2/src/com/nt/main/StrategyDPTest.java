package com.nt.main;

import com.nt.comp.Student;
import com.nt.factory.StrudentFactory;

public class StrategyDPTest {
	
	public static void main (String args[]) {
		Student  st = StrudentFactory.getInstance("Java");
		String msg =st.preparation();
		System.out.println("StrategyDPTest.main()" + msg);
		
		
		
		
	}

}
