package com.linkcode.Inheritance2;

public class Company {
	
	String ctype;
	long turnover;
	String origin;
	
	public Company(String ctype2, int to, String origin2) {
		this.ctype=ctype2;
		this.turnover=to;
		this.origin=origin2;
		
		
	}

	public void service() {
		System.out.println("Providing IT services");
	}
	
	

}
