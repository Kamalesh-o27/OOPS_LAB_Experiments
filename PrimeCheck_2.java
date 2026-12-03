package LabExp;
import java.util.Scanner;

public class PrimeCheck_2 {
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("\n Enter a number or [start and end] : ");
        String line = sc.nextLine().trim();

        try {
            if (line.isEmpty()) {
                System.out.println(" Invalid input! Please enter a valid integer.");
            } else {
                String[] parts = line.split("\\s+");

                if (parts.length == 1) {
                    int n = Integer.parseInt(parts[0]);
                    System.out.println( " "+n + (isPrime(n) ? " is Prime" : " is Not Prime"));
                } else if (parts.length == 2) {
                    int start = Integer.parseInt(parts[0]);
                    int end = Integer.parseInt(parts[1]);

                    // Swap if the user enters the range in reverse order
                    if (start > end) {
                        int temp = start;
                        start = end;
                        end = temp;
                    }

                    StringBuilder sb = new StringBuilder();
                    for (int i = start; i <= end; i++) {
                        if (isPrime(i)) {
                            if (sb.length() > 0) sb.append(" ");
                            sb.append(i);
                        }
                    }

                    String result = sb.length() > 0 ? sb.toString() : "None";
                    System.out.println(" Prime numbers between " + start + " and " + end + ": " + result);
                } else {
                    System.out.println(" Invalid input! Enter either 1 number or 2 numbers for a range.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println(" Invalid input! Please enter a valid integer.");
        } finally {
            System.out.println(" +==================================+");
            System.out.printf(" | %-32s |\n", "Name: Kamalesh S");
            System.out.printf(" | %-32s |\n", "Reg no: 2117250020182");
            System.out.println(" +==================================+");
            sc.close();
        }
    }
}
