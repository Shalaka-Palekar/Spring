package com.nt.comp;

public final class DotNetCourseMaterial implements ICourseMaterial {
	
	public DotNetCourseMaterial() {
		System.out.println("DotNetCourseMaterial.DotNetCourseMaterial()- 0- ParamConstructor");
	}

	@Override
	public String material() {
		
		System.out.println("DotNetCourseMaterial.material()");
		return " DotNet Course Material";
		
	}

}
