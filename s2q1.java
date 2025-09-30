package Assignment;
public class s2q1 {
    // Private data member
    private int number;

    // Default constructor
    public s2q1() {
        this.number = 0;
    }

    // Parameterized constructor
    public s2q1(int number) {
        this.number = number;
    }

    // Method to check if number is negative
    public boolean isNegative() {
        return number < 0;
    }

    // Method to check if number is positive
    public boolean isPositive() {
        return number > 0;
    }

    // Method to check if number is odd
    public boolean isOdd() {
        return number % 2 != 0;
    }

    // Method to check if number is even
    public boolean isEven() {
        return number % 2 == 0;
    }

    // Main method
    public static void main(String[] args) {
        // Check if command-line argument is provided
        if (args.length == 0) {
            System.out.println("Please provide an integer as a command-line argument.");
            return;
        }

        try {
            // Parse the input value
            int value = Integer.parseInt(args[0]);

            // Create object using parameterized constructor
           s2q1 num = new  s2q1 (value);

            // Perform tests
            System.out.println("Number: " + value);
            System.out.println("Is Positive? " + num.isPositive());
            System.out.println("Is Negative? " + num.isNegative());
            System.out.println("Is Odd?     " + num.isOdd());
            System.out.println("Is Even?    " + num.isEven());

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid integer.");
        }
    }
}
