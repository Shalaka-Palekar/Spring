package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;

import com.nt.sbeans.Cricket;

@SpringBootApplication
public class BootIocProj04StrategyDpApplication {

	public static void main(String[] args) {
		
		try(ConfigurableApplicationContext ctx = SpringApplication.run(BootIocProj04StrategyDpApplication.class, args);){
			
			    Cricket crtkObj=  ctx.getBean("crkt",Cricket.class);
			    
			    crtkObj.batting("Rohit");
			    crtkObj.bowling("Anil");
			    
			    
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
