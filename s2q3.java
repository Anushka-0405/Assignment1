package Assignment;

//Write a java program to create class Account (accno, accname, balance). Create an array 
//of “n” Account objects. Define static method “sortAccount” which sorts the array on the 
//basis of balance. Display account details in sorted order.
import java.util.Scanner;

class Account {
    // Data members
    int accno;
    String accname;
    double balance;

    // Constructor
    Account(int accno, String accname, double balance) {
        this.accno = accno;
        this.accname = accname;
        this.balance = balance;
    }

    // Method to display account details
    void display() {
        System.out.println("Account No: " + accno + ", Name: " + accname + ", Balance: " + balance);
    }

    // Static method to sort array of Account objects by balance
    public static void sortAccount(Account[] accounts) {
        int n = accounts.length;
        // Simple Bubble Sort based on balance
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (accounts[j].balance > accounts[j + 1].balance) {
                    // Swap accounts
                    Account temp = accounts[j];
                    accounts[j] = accounts[j + 1];
                    accounts[j + 1] = temp;
                }
            }
        }
    }
}

public class s2q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get number of accounts
        System.out.print("Enter number of accounts: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume newline

        // Create array of Account objects
        Account[] accounts = new Account[n];

        // Input account details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Account " + (i + 1) + ":");

            System.out.print("Account Number: ");
            int accno = scanner.nextInt();
            scanner.nextLine(); // consume newline

            System.out.print("Account Holder Name: ");
            String accname = scanner.nextLine();

            System.out.print("Balance: ");
            double balance = scanner.nextDouble();
            scanner.nextLine(); // consume newline

            accounts[i] = new Account(accno, accname, balance);
        }

        // Sort accounts by balance
        Account.sortAccount(accounts);

        // Display sorted account details
        System.out.println("\n--- Accounts Sorted by Balance ---");
        for (Account acc : accounts) {
            acc.display();
        }

        scanner.close();
    }
}
