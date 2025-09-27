package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;
import com.nt.sbeans.FlipCart;

public class StrategyDPTest {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		
		FlipCart fkpt = ctx.getBean("fkpt", FlipCart.class);
		String msg = fkpt.shopping(new String[] {"pant, shirt"}, new Double[] {100.00, 333.00});
		System.out.println("StrategyDPTest.main() "+ msg);
	}

}
