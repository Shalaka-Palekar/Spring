package com.nt.sbeans;

public class A {
	
	private B b;
	
	public A() {
		System.out.println("A.A() - 0-param constructor");
	}

	public void setB(B b) {
		System.out.println("A.setB()");
		this.b = b;
	}

	@Override
	public String toString() {
		return "Class A ";
	}
	
	
	
	

}
