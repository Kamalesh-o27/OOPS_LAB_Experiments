package LabExp;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DivideByZero_exp7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("\n  Enter dividend: ");
            int a = sc.nextInt();

            System.out.print("  Enter divisor: ");
            int b = sc.nextInt();

            if (a == 0 && b == 0) {
                System.out.println("  Error: Division by zero is not allowed.");
            } else {
                int result = a / b;
                System.out.println("  Result = " + result);
            }
        } catch (ArithmeticException e) {
            System.out.println("  Exception: " + e.getMessage());
            
        } catch (InputMismatchException e) {
            System.out.println("  Invalid Input");
        } finally {
            System.out.println("  Program execution completed");
            System.out.println("  +==================================+");
            System.out.printf("  | %-32s |\n", "Name: Kamalesh S");
            System.out.printf("  | %-32s |\n", "Reg no: 2117250020182");
            System.out.println("  +==================================+");
            sc.close();
        }
    }
}

