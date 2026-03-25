package com.linkcode.derivedTypeCasting;

public class Main {

	public static void main(String[] args) {
		
		//Upcasting child--> parent
//		Puppy puppy=new Puppy();
//		puppy.play();
//		puppy.bark();
//		puppy.sleep();
//		Dog dog=puppy;//upcasting
//		dog.bark();
//		dog.sleep();
//		Animal animal=dog;//upcasting
//		animal.sleep();
		
//		 dowmCasting - parent -> child
		//cast - class name
		Animal animal=new Puppy();
		animal.sleep();
		Dog dog=(Dog)animal;
		dog.bark();
		dog.sleep();
		Puppy puppy=(Puppy)dog;
		puppy.bark();
		puppy.sleep();
		puppy.play();
		
		
		
	}
}
