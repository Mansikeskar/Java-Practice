package com.linkcode.Inheritance2;

public class Wipro extends Company {

    String founder;
    int noofEmps;
    String department;

    public Wipro(String f, int no, String dept, String ctype, int to, String origin) {
        super(ctype, to, origin);
        this.founder = f;
        this.noofEmps = no;
        this.department = dept;
    }

    public void develop() {
        System.out.println("Working on projects");
    }

    public void display() {
        System.out.println("CTYPE: " + this.ctype);
        System.out.println("Founder: " + this.founder);
        System.out.println("No of Employees: " + this.noofEmps);
        System.out.println("TurnOver: " + this.turnover);
    }

    public static void main(String[] args) {

        Wipro wipro = new Wipro("Premji", 100000, "IT",
                "IT Company", 2000000, "Indian");

        wipro.display();
        wipro.develop();   // child method
        wipro.service();   // parent method
    }
}