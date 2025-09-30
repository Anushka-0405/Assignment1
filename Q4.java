package Assignment;

public class Q4 {
    // Data members
    int dd, mm, yy;

    // Default constructor
    public Q4() {
        this.dd = 1;
        this.mm = 1;
        this.yy = 2000;
    }

    // Parameterized constructor
    public Q4(int dd, int mm, int yy) {
        this.dd = dd;
        this.mm = mm;
        this.yy = yy;
    }

    // Method to display date in dd-mm-yy format
    public void displayDate() {
        System.out.printf("%02d-%02d-%02d\n", this.dd, this.mm, this.yy % 100);
    }

    // Main method to test the class
    public static void main(String[] args) {
        // Using default constructor
        Q4 date1 = new Q4();
        System.out.print("Default Date: ");
        date1.displayDate();

        // Using parameterized constr
    }
}
