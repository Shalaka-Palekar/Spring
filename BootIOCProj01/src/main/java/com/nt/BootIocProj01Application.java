package com.nt;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.sbeans.SeasonFinder;


@SpringBootApplication
public class BootIocProj01Application {

	
	@Bean("lDate")
	public LocalDate createDate() {
		return LocalDate.now();
	}
	
	public static void main(String[] args) {
		try(ConfigurableApplicationContext ctx = SpringApplication.run(BootIocProj01Application.class, args)){
			
			SeasonFinder sfobj= ctx.getBean("sf",SeasonFinder.class);
			System.out.println("BootIocProj01Application.main()"+sfobj.getSeason());
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}

}
