package com.linkcode.MethodOverriding2;

public class EmployeeMain {

	public static void main(String[] args) {
		
		Employee emp1 = new Employee(101, "Mansi", 50000, "Pune");
		emp1.displayInfo();
		System.out.println(emp1);
		System.out.println(emp1.toString());
		System.out.println(emp1.hashcode());
		Employee emp2 = new Employee(102,"Shubham",80000,"Mumbai");
		System.out.println(emp1);
		System.out.println(emp2);
		System.out.println(emp1.equals(emp2));
		
		
		
		
		
		
				

	}

}