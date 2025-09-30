package Assignment;

import java.util.Scanner;

class Employee {
    // Data members
    String name;
    double salary;

    // Constructor
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method to display employee details
    void display() {
        System.out.println("Name: " + name + ", Salary: " + salary);
    }
}

public class s2q2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create an array to store 5 Employee objects
        Employee[] employees = new Employee[5];

        // Input employee data
        for (int i = 0; i < employees.length; i++) {
            System.out.println("Enter details for Employee " + (i + 1) + ":");

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();  // Consume newline

            // Create and store employee object
            employees[i] = new Employee(name, salary);
        }

        // Display all employee details
        System.out.println("\n--- Employee Details ---");
        for (int i = 0; i < employees.length; i++) {
            System.out.print("Employee " + (i + 1) + ": ");
            employees[i].display();
        }

        scanner.close();
    }
}
