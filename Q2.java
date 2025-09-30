package Assignment;
//public class ReverseNumber {
//    public static void main(String[] args) {
//        // Check if a command-line argument is provided
//        if (args.length == 0) {
//            System.out.println("Please provide a number as a command-line argument.");
//            return;
//        }
//
//        try {
//            // Parse the first argument as an integer
//            int number = Integer.parseInt(args[0]);
//            int reversed = 0;
//
//            // Handle negative numbers
//            int sign = number < 0 ? -1 : 1;
//            number = Math.abs(number);
//
//            // Reverse the number
//            while (number > 0) {
//                int digit = number % 10;
//                reversed = reversed * 10 + digit;
//                number /= 10;
//            }
//
//            // Apply sign back
//            reversed *= sign;
//
//            // Print the reversed number
//            System.out.println("Reversed number: " + reversed);
//
//        } catch (NumberFormatException e) {
//            System.out.println("Invalid input. Please enter a valid integer.");
//        }
//    }
//}
public class Q2 {
    public static void main(String[] args) {
        // Check if a command-line argument is provided
        if (args.length == 0) {
            System.out.println("Please provide a number as a command-line argument.");
            return;
        }

        try {
            // Parse the first argument as an integer
            int number = Integer.parseInt(args[0]);
            int reversed = 0;

            // Handle negative numbers
            int sign = number < 0 ? -1 : 1;
            number = Math.abs(number);

            // Reverse the number
            while (number > 0) {
                int digit = number % 10;
                reversed = reversed * 10 + digit;
                number /= 10;
            }

            // Apply sign back
            reversed *= sign;

            // Print the reversed number
            System.out.println("Reversed number: " + reversed);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid integer.");
        }
    }
}

