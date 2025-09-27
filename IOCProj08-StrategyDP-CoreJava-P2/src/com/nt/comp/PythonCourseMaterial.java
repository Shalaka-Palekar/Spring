package com.nt.comp;

public final class PythonCourseMaterial implements ICourseMaterial {

	
	public PythonCourseMaterial() {
		System.out.println("PythonCourseMaterial.PythonCourseMaterial()- 0- ParamConstructor");
	}

	@Override
	public String material() {
		
		System.out.println("PythonCourseMaterial.material()");
		return " Python Course Material";
		
	}
}
