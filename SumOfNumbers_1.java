
import java.util.Scanner;

public class SumOfNumbers_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n  +----------------------------------+");
        System.out.print("  | Enter N: ");
        int n = sc.nextInt();

        

        if (n < 0) {
            System.out.printf("  | %-32s |\n", "Invalid: N cannot be negative.");
        } else {
            long sum = 0;
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
            System.out.printf("  | %-32s |\n", "Sum from 1 to " + n + " is: " + sum);
        }

        System.out.println("  +==================================+");
        System.out.printf("  | %-32s |\n", "Name: Kamalesh S");
        System.out.printf("  | %-32s |\n", "Reg no: 2117250020182");
        System.out.println("  +==================================+");

        sc.close();
    }
}
