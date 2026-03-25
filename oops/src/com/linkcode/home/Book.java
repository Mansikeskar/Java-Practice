package com.linkcode.home;

public class Book {

    String bookName;
    String author;
    int noOfPages;
    double price;

    public Book(String bookName, String author, int noOfPages, double price) {
        this.bookName = bookName;
        this.author = author;
        this.noOfPages = noOfPages;
        this.price = price;
    }

    public void read() {
        System.out.println("Reading");
    }

    public void displayInfo() {
        System.out.println("Book Name   : " + bookName);
        System.out.println("Author      : " + author);
        System.out.println("No Of Pages : " + noOfPages);
        System.out.println("Price       : " + price);
    }
}
