package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.Environment;

import com.nt.config.AppConfig;
import com.nt.sbeans.PersonalInfo;

public class ValueAnnotationTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(AnnotationConfigApplicationContext ctx= new AnnotationConfigApplicationContext(AppConfig.class);){
			
			PersonalInfo pobj = ctx.getBean("pInfo", PersonalInfo.class);
			System.out.println("ValueAnnotationTest.main()"+pobj);
			
			Environment envOnj= ctx.getEnvironment();
			System.out.println("ValueAnnotationTest.main()"+envOnj);
			
			System.out.println("ValueAnnotationTest.main()-user.name"+envOnj.getProperty("user.name"));
		}catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
