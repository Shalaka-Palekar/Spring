package com.nt.comp;

public final class JavaCourseMaterial implements ICourseMaterial {

	
	
	public JavaCourseMaterial() {
		System.out.println("JavaCourseMaterial.JavaCourseMaterial()- 0- ParamConstructor");
	}

	@Override
	public String material() {
		
		System.out.println("JavaCourseMaterial.material()");
		return " Java Course Material";
		
	}
	

}
