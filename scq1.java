package Assignment;

import java.util.Scanner;

class MyDate {
    int dd, mm, yy;

    // Default constructor
    public MyDate() {
        this.dd = 1;
        this.mm = 1;
        this.yy = 2000;
    }

    // Parameterized constructor
    public MyDate(int dd, int mm, int yy) {
        this.dd = dd;
        this.mm = mm;
        this.yy = yy;
    }

    // Accept method
    public void accept(Scanner sc) {
        System.out.print("Enter day: ");
        this.dd = sc.nextInt();
        System.out.print("Enter month: ");
        this.mm = sc.nextInt();
        System.out.print("Enter year: ");
        this.yy = sc.nextInt();
    }

    // Display method
    public void display() {
        System.out.printf("%02d-%02d-%04d", dd, mm, yy);
    }
}

public class scq1 {
    private int id;
    private String name;
    private MyDate dob;
    private static int cnt = 1;

    // Default constructor
    public scq1() {
        this.id = cnt++;
        this.name = "";
        this.dob = new MyDate();
    }

    // Parameterized constructor
    public scq1(String name, MyDate dob) {
        this.id = cnt++;
        this.name = name;
        this.dob = dob;
    }

    // Accept method
    public void accept(Scanner sc) {
        System.out.print("Enter name: ");
        this.name = sc.nextLine();
        this.dob = new MyDate();
        System.out.println("Enter date of birth:");
        this.dob.accept(sc);
        sc.nextLine();  // Consume newline after numeric inputs
    }

    // Display method
    public void display() {
        System.out.print("ID: " + id + ", Name: " + name + ", DOB: ");
        dob.display();
        System.out.println();
    }

    // Main method to accept and display n persons
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        scq1[] persons = new scq1[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of person " + (i + 1) + ":");
            persons[i] = new scq1();
            persons[i].accept(sc);
        }

        System.out.println("\n--- Person Details ---");
        for (scq1 p :scq1) {
            p.display();
        }

        sc.close();
    }
}
