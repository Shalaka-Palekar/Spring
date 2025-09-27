package com.nt.sbeans;

import java.time.LocalDate;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("cev")
public class CheckVoterEligibility {
	
	@Value("${voter.name}")
	private String vname;
	
	@Value("${voter.age}")
	private Integer vage;
	
	@Value("${voter.address}")
	private String vaddress;
	
	private LocalDate date;
	
	@PostConstruct
	public void init() {
		System.out.println("CheckVoterEligibility.init()");
		date = LocalDate.now();
		
		if(vage < 0 || vage >130) {
			System.out.println("Please enter valid age");
			throw new IllegalArgumentException("Please enter valid age");
		}
	}
	
	public void voterEligibility() {
		System.out.println("CheckVoterEligibility.voterEligibility()");
		System.out.println(vname + "Voter is of age " +vage+ " address " +vaddress+ " at date " +date );
	}
	
	@PreDestroy
	public void destroy() {
		System.out.println("CheckVoterEligibility.destroy()");
	}

}
