package com.linkcode.heirarchial;

public class Car extends Vehicle {
	
	String cname;
	String color;
	int noOfWheels;
	
	public Car(int id, int cap, String et,String cname, String color, int wheels) {
		
		super(id,cap,et);
		this.cname=cname;
		this.color=color;
		this.noOfWheels=wheels;
		
	}

	
}
