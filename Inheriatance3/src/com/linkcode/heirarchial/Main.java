package com.linkcode.heirarchial;

public class Main {
	
	public static void main(String[] args) {
		
		Car car = new Car(101, 21, "inline4", "BMW", "Black", 4);
		System.out.println(car.cname);
		
		Bike bike = new Bike(201, 15, "Single Cylinder", "Honda", "150cc", 90000);
		System.out.println(bike.cname);
	}
}