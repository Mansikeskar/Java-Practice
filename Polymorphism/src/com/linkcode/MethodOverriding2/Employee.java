package com.linkcode.MethodOverriding2;

public class Employee {
	
	private int id;
	private String name;
	private double sal;
	private String loc;
	public Employee(int id, String name, double sal, String loc) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
		this.loc = loc;
		
		
		
		
		
		
		
		
	}
	
	public void displayInfo() {
		System.out.println("Name"    +this.name);
		System.out.println("sal"     +this.sal);
		System.out.println("location"     +this.loc);
		
	}
	
	public String toString1() {
		return loc;
	}
	
	public int hashcode() {
		return id;
	}
	
	

	
	public String toString() {
		return name;
	}
	
	public boolean equals(Object obj) {
		return (this.name == ((Employee)obj).name);
		
		}
		
	}
	
	


