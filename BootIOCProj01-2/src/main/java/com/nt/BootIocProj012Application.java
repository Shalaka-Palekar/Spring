package com.nt;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.sbeans.WishMessageGenerator;

@SpringBootApplication
public class BootIocProj012Application {
	
	@Bean("ltime")
	public LocalTime createTime() {
		return LocalTime.now();
	} 

	@Bean("ldate2")
	public LocalDate createDate() {
		return LocalDate.now();
	} 
	
	public static void main(String[] args) {
	 try(ConfigurableApplicationContext ctx = SpringApplication.run(BootIocProj012Application.class, args)){
		 
		 WishMessageGenerator wmgObj= ctx.getBean("wmg",WishMessageGenerator.class);
		 wmgObj.showWishMessage("Raja");
		 
	 }catch(Exception ex) {
		 ex.printStackTrace();
	 }
	}

}
