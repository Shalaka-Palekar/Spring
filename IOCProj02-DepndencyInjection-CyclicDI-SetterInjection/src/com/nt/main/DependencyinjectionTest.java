package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.A;
import com.nt.sbeans.B;

public class DependencyinjectionTest {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		try(FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nt/config/applicationContext.xml");){
			
			A a = ctx.getBean("a1", A.class);
			System.out.println("DependencyinjectionTest.enclosing_method()"+ a.toString());
			
			B b = ctx.getBean("b1", B.class);
			System.out.println("DependencyinjectionTest.enclosing_method()"+ b.toString());
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	
	}
	
	
}
