package com.nt.main;

import java.lang.reflect.Modifier;
import java.lang.reflect.Constructor;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nt.config.AppConfig;
import com.nt.sbeans.WishMessageGenerator;

public class DependencyInjection {



	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);){
		
//		Object obj = ctx.getBean("wmg");
//		System.out.println("DependencyInjection.main():wmg"+ obj.hashCode());		
//		WishMessageGenerator wmg = (WishMessageGenerator)obj;
			
		WishMessageGenerator wmg= ctx.getBean("wmg", WishMessageGenerator.class);
		
		Class<?> clazz = Class.forName("com.nt.sbeans.WishMessageGenerator");
		
		Constructor<?>[] constructors = clazz.getDeclaredConstructors();
		
		for(Constructor<?> constructor:constructors ) {
			 System.out.print(Modifier.toString(constructor.getModifiers()) + " ");

	            // Print constructor name
	            System.out.print(constructor.getName() + "(");

	            // Print parameter types
	            Class<?>[] paramTypes = constructor.getParameterTypes();
	            for (int i = 0; i < paramTypes.length; i++) {
	                System.out.print(paramTypes[i].getSimpleName());
	                if (i < paramTypes.length - 1) {
	                    System.out.print(", ");
	                }
	            }
	            System.out.println(")");
		}
			
		
		
		
		String message = wmg.showWishMessage("Shalaka");
		
		System.out.println(message);
		}catch (Exception e) {
			e.printStackTrace();
		}
		// ctx.close();

	}

}
