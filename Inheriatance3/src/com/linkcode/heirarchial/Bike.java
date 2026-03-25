package com.linkcode.heirarchial;

public class Bike extends Vehicle {
	
	String cname;
	String power;
	double price;
	
	public Bike(int id, int cap, String et, String cname, String power, double price) {
		super(id, cap, et);
		this.cname = cname;
		this.power = power;
		this.price = price;
	}
}