package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.WishMessageGenerator;

public class DependencyInjection {



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src\\com\\nt\\config\\applicationContext.xml");
		
		Object obj = ctx.getBean("wmg");
		 System.out.println("DependencyInjection.main()"+ obj.hashCode());
		
		Object obj1 = ctx.getBean("wmg");
		System.out.println("DependencyInjection.main()"+ obj1.hashCode());
		
		WishMessageGenerator wmg = (WishMessageGenerator)obj;
		
		String message = wmg.showWishMessage("Shalaka");
		
		System.out.println(message);
		 ctx.close();

	}

}
