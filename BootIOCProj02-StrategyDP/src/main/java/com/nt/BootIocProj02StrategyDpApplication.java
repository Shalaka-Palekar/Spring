package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.sbeans.Cricket;

@SpringBootApplication
public class BootIocProj02StrategyDpApplication {

	public static void main(String[] args) {
		
		try(ConfigurableApplicationContext ctx = SpringApplication.run(BootIocProj02StrategyDpApplication.class, args);){
			
			    Cricket crtkObj=  ctx.getBean("crkt",Cricket.class);
			    
			    crtkObj.batting("Rohit");
			    crtkObj.bowling("Anil");
			    
			    
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
