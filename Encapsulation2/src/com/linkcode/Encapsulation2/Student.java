package com.linkcode.Encapsulation2;

public class Student {

    String name;
    String address;
    int rollNo;

    private int marks;

    // Constructor
    public Student(String name, String address, int rollNo) {
        this.name = name;
        this.address = address;
        this.rollNo = rollNo;
    }

    // Getter for marks
    public int getMarks() {
        return marks;
    }

    // Setter for marks
    public void setMarks(int marks) {
        this.marks = marks;
    }

    public void display() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
    }
}
