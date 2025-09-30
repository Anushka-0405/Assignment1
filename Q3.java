package Assignment;
//import java.util.Scanner;
//public class Q3 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Scanner scr=new Scanner(System.in);
//		int a=0;
//		int b=1;
//		System.out.println("Enter a no");
//		int no=scr.nextInt();
//		
//		for(int i=1;i<=no;i++) {
//			System.out.println(a+" ");
//			int next=a+b;
//			a=b;
//			b=next;
//		}
//	}
//
//}
import java.util.Arrays;
import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Create array and read elements
        int[] arr = new int[size];
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        // Calculate sum of array elements
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }

        // Sort the array in ascending order
        Arrays.sort(arr);

        // Display results
        System.out.println("\nSum of array elements: " + sum);
        System.out.println("Array elements in ascending order:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        // Close scanner
        scanner.close();
    }
}

