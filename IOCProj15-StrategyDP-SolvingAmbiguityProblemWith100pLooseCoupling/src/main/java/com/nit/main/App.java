package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.factory.EngineFactory;
import com.nit.sbeans.IEngine;
import com.nit.sbeans.Vehicle;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        try(AnnotationConfigApplicationContext  ctx = new AnnotationConfigApplicationContext(AppConfig.class);){
        	
        	Vehicle v= ctx.getBean("vehicle", Vehicle.class);
        	v.journey("Bombay", "Kerala");
        	
        	IEngine iObj = ctx.getBean("engineFactory", IEngine.class);
        	System.out.println("App.main()"+iObj);
        	
        	
        }catch (Exception ex) {
        	ex.printStackTrace();
        }
        
    }
}
