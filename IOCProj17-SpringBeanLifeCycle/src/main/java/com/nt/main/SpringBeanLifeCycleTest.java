package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;
import com.nt.sbeans.CheckVoterEligibility;

public class SpringBeanLifeCycleTest {

	public static void main(String[] args) {

		try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);){
			
			CheckVoterEligibility cveObj= ctx.getBean("cev", CheckVoterEligibility.class);
			cveObj.voterEligibility();
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}

}
