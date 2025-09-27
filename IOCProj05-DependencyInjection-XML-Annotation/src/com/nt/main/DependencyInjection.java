package com.nt.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nt.sbeans.WishMessageGenerator;

public class DependencyInjection {



	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try(ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/nt/config/applicationContext.xml");){
		
//		Object obj = ctx.getBean("wmg");
//		System.out.println("DependencyInjection.main():wmg"+ obj.hashCode());		
//		WishMessageGenerator wmg = (WishMessageGenerator)obj;
			
		WishMessageGenerator wmg= ctx.getBean("wmg", WishMessageGenerator.class);
		
		String message = wmg.showWishMessage("Shalaka"); 
		
		System.out.println(message);
		}catch (Exception e) {
			e.printStackTrace();
		}
		// ctx.close();

	}

}
