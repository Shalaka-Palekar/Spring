package com.nt.factory;

import com.nt.comp.DotNetCourseMaterial;
import com.nt.comp.ICourseMaterial;
import com.nt.comp.JavaCourseMaterial;
import com.nt.comp.PythonCourseMaterial;
import com.nt.comp.Student;

public class StrudentFactory {
	
	public static Student getInstance(String courseType) {
		
		System.out.println("StrudentFactory.getInstance()");
		
		ICourseMaterial courseMaterial = null;
		
		if(courseType.equalsIgnoreCase("DotNet")) {
			courseMaterial = new DotNetCourseMaterial();
		}else if(courseType.equalsIgnoreCase("Python")) {
			courseMaterial = new PythonCourseMaterial();
		}else if(courseType.equalsIgnoreCase("Java")) {
			courseMaterial = new JavaCourseMaterial();
		}else {
			new IllegalArgumentException("Invalid Course Type");
		}
		
		Student st = new Student();
		st.setCourseMaterial(courseMaterial);
		
		return st; 
		
	}

}
