package com.nt.comp;

public class Student {
	
	ICourseMaterial courseMaterial = null;

	public Student() {
		System.out.println("Student.Student()-o Param constructor");
	}
	
	public void setCourseMaterial(ICourseMaterial courseMaterial) {
		System.out.println("Student.setCourseMaterial()");
		this.courseMaterial = courseMaterial;
	}

	public String preparation() {
		System.out.println("Student.preparation()");		
		return "Strudent has prepare for course using" +courseMaterial.material();
	}
}
