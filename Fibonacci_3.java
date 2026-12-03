package LabExp;
import java.util.Scanner;

public class Fibonacci_3 {
    static int callCount = 0;

    public static int fib(int n) {
        callCount++;
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n  Select Mode:");
        System.out.println("  1. Fibonacci Series");
        System.out.println("  2. Fibonacci Value at Specified Position");
        System.out.println("  3. Recursive Call Count");
        System.out.print("  Enter your choice (1-3): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("  Enter number of terms (N): ");
                int terms = sc.nextInt();
                if (terms <= 0) {
                    System.out.println("  Invalid input! Enter a positive integer.");
                } else {
                    StringBuilder seq = new StringBuilder();
                    for (int i = 0; i < terms; i++) {
                        if (i > 0) seq.append(" ");
                        seq.append(fib(i));
                    }
                    System.out.println("  Fibonacci Series: " + seq);
                }
                break;

            case 2:
                System.out.print("  Enter position (N): ");
                int pos = sc.nextInt();
                if (pos < 0) {
                    System.out.println("  Invalid input! Position cannot be negative.");
                } else {
                    System.out.println("  Fibonacci value at position " + pos + " = " + fib(pos));
                }
                break;

            case 3:
                System.out.print("  Enter position (N): ");
                int n = sc.nextInt();
                if (n < 0) {
                    System.out.println("  Invalid input! Position cannot be negative.");
                } else {
                    callCount = 0;
                    fib(n);
                    System.out.println("  Recursive Function Calls for fib(" + n + ") = " + callCount);
                }
                break;

            default:
                System.out.println("  Invalid choice! Please select 1, 2, or 3.");
        }

        System.out.println("  +==================================+");
        System.out.printf("  | %-32s |\n", " Name: Kamalesh S");
        System.out.printf("  | %-32s |\n", " Reg no: 2117250020182");
        System.out.println("  +==================================+");
        sc.close();
    }
}
