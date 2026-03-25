package com.linkcode.Inheritance;

public class Main {
	public static void main(String[] args) {
		 
		Battery b= new Battery(5000,"Lithium-Ion",11.11);
		
		Laptop l=new Laptop("HP",65000,16, b);
		
		l.displayInfo(); 
	}

}
