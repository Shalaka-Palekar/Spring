package com.nt.config;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.nt.sbeans")
public class AppConfig {
	
	@Bean
	public LocalTime createTime() {
		return LocalTime.now();
	}
	
	@Primary
	@Bean("ldate1")
	public LocalDate createDate() {
		return LocalDate.now();
	}
	
	
	@Bean("ldate2")
	public LocalDate createDate2() {
		return LocalDate.of(2020,10,02);
	}
	
	
	
	@Bean("ldate3")
	public LocalDate createDate3() {
		return LocalDate.of(2021,10,03);
	}
	
	
	
	@Bean("ldate4")
	public LocalDate createDate4() {
		return LocalDate.of(2022,10,04);
	}
	@Bean
	public String createString() {
		return "Shalaka";
	}
	
	@Bean
	public int createInt() {
		return 42;
	}

}
