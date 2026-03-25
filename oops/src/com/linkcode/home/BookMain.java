package com.linkcode.home;

import java.util.Scanner;

public class BookMain {

    static Scanner sc = new Scanner(System.in);
    static Book books[] = new Book[50];
    static int count;

    static {
        books[count++] = new Book("Wings of Fire", "Abdul Kalam", 100, 300);
        books[count++] = new Book("Java", "abc", 200, 500);
        books[count++] = new Book("Python", "xyz", 300, 400);
    }

    public static void main(String[] args) {

        boolean flag = true;

        while (flag) {
            System.out.println("-----------Book Management-------------");
            System.out.println("1.Add a Book");
            System.out.println("2.Find Book By Name");
            System.out.println("3.Update Book Details");
            System.out.println("4.Display All Books");
            System.out.println("5.Delete Book");  
            System.out.println("6.Exit");        
            System.out.println("Enter your choice");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> addBook();
                case 2 -> findBookByName();
                case 3 -> updateBook();
                case 4 -> display();
                case 5 -> deleteBook();  
                case 6 -> {
                    flag = false;
                    System.out.println("Thank You!");
                }
                default -> System.out.println("Invalid Choice");
            }
        }
    }

    private static void deleteBook() {

        System.out.println("Enter Book Name to Delete:");
        String name = sc.nextLine();
        boolean flag = true;

        for (int i = 0; i < count; i++) {

            if (books[i].bookName.equalsIgnoreCase(name)) {

                books[i] = books[count - 1];
                books[count - 1] = null;
                count--;
                System.out.println("Book Deleted successfully");
                flag = false;
                return;
            }
        }

        if (flag) {
            System.out.println("Book not found");
        }
    }

    private static void updateBook() {

        System.out.println("Enter Book Name to Update:");
        String name = sc.nextLine();
        boolean flag = true;

        for (int i = 0; i < count; i++) {

            if (books[i].bookName.equalsIgnoreCase(name)) {

                System.out.println("Book Found");
                System.out.println("Enter New Author:");
                String author = sc.nextLine();

                System.out.println("Enter New No of Pages:");
                int pages = sc.nextInt();

                System.out.println("Enter New Price:");
                double price = sc.nextDouble();
                sc.nextLine();

                books[i].author = author;
                books[i].noOfPages = pages;
                books[i].price = price;

                System.out.println("Book Updated Successfully");
                flag = false;
            }
        }

        if (flag) {
            System.out.println("Book Not Found");
        }
    }

    private static void findBookByName() {

        System.out.println("Enter Book Name:");
        String name = sc.nextLine();
        boolean flag = true;

        for (int i = 0; i < count; i++) {
            if (books[i].bookName.equalsIgnoreCase(name)) {
                System.out.println("Book Found Successfully");
                books[i].displayInfo();
                flag = false;
            }
        }

        if (flag) {
            System.out.println("Book Not Found");
        }
    }

    private static void display() {

        System.out.println("-----------Book Details-------------");

        for (int i = 0; i < count; i++) {
            books[i].displayInfo();
            System.out.println("-----------------------");
        }
    }

    private static void addBook() {

        System.out.println("Enter Book Name:");
        String name = sc.nextLine();

        System.out.println("Enter Book Author:");
        String author = sc.nextLine();

        System.out.println("Enter No of Pages:");
        int pages = sc.nextInt();

        System.out.println("Enter Book Price:");
        double price = sc.nextDouble();
        sc.nextLine();

        books[count++] = new Book(name, author, pages, price);
        System.out.println("Book Added Successfully");
    }
}
