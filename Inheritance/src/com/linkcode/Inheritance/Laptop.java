package com.linkcode.Inheritance;

public class Laptop {
	
	 private String brand;        // String
	    private double price;        // double
	    private int ram;  
	    Battery battery;
		public Laptop(String brand, double price, int ram, Battery battery) {
			
			this.brand = brand;
			this.price = price;
			this.ram = ram;
			this.battery = battery;
		}
		
		public void displayInfo() {
	    
		System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("RAM: " + ram + " GB"); 	 
        System.out.println("Battery Details:"+battery.capacity+","+battery.type+","+battery.voltage);	    
        }
	    
	    


}