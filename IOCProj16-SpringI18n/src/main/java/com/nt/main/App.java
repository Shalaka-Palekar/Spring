package com.nt.main;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        	Scanner sc = new Scanner(System.in);	
        		){
        	System.out.println("Enter Lanaguage::");
        	String language = sc.next();
        	
        	System.out.println("Enter Country::");
        	String country =sc.next();
        	
        	Locale locale = Locale.of(language, country);
        	
        	String msg1= ctx.getMessage("greeting", new String[] {"Shalaka"}, "msg1", locale);
        	String msg2= ctx.getMessage("farewell", new String[] {}, "msg2",locale);
        	String msg3= ctx.getMessage("welcome", new String[] {}, "msg3",locale);
        	String msg4= ctx.getMessage("error.notfound", new String[] {}, "msg4",locale);
        	String msg5= ctx.getMessage("error.server", new String[] {}, "msg5",locale);
        	
        	System.out.println(msg1+" : "+msg2+" : "+msg3+" : "+msg4+" : "+msg5+" ");
        	
        }catch(Exception ex) {
        	ex.printStackTrace();
        }
    }
}
