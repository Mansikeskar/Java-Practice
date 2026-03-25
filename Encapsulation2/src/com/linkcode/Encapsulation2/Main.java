package com.linkcode.Encapsulation2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter Roll No: ");
        int rollNo = sc.nextInt();

        // Constructor called here
        Student s = new Student(name, address, rollNo);

        System.out.print("Enter Marks: ");
        int m = sc.nextInt();

        s.setMarks(m);   // Using setter

        s.display();

        System.out.println("Total marks are: " + s.getMarks());

        
    }
}
