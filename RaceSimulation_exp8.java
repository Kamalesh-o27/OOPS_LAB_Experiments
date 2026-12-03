package LabExp;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;

class Runner extends Thread {
    private static final AtomicBoolean winnerDeclared = new AtomicBoolean(false);
    private final String runnerName;
    private final int delayMs;

    public Runner(String runnerName, int delayMs) {
        this.runnerName = runnerName;
        this.delayMs = delayMs;
    }

    public static void resetRace() {
        winnerDeclared.set(false);
    }

    @Override
    public void run() {
        try {
            for (int step = 1; step <= 10; step++) {
                System.out.println(runnerName + " : " + step);
                Thread.sleep(delayMs);
            }
            System.out.println(runnerName + " Finished!");
            if (winnerDeclared.compareAndSet(false, true)) {
                System.out.println(runnerName + " Wins the Race!");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class RaceSimulation_exp8 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter delay (ms) for Runner A and Runner B \n(e.g. 500 500): ");
        int delayA = sc.hasNextInt() ? sc.nextInt() : 500;
        int delayB = sc.hasNextInt() ? sc.nextInt() : 500;

        System.out.print("Enter number of executions: ");
        int runs = sc.hasNextInt() ? sc.nextInt() : 1;

        for (int i = 1; i <= runs; i++) {
            if (runs > 1) {
                System.out.println("\n--- Execution " + i + " ---");
            }
            Runner.resetRace();
            Runner runnerA = new Runner("Runner A", delayA);
            Runner runnerB = new Runner("Runner B", delayB);

            runnerA.start();
            runnerB.start();

            runnerA.join();
            runnerB.join();
        }

        System.out.println("  +==================================+");
        System.out.printf("  | %-32s |\n", "Name: Kamalesh S");
        System.out.printf("  | %-32s |\n", "Reg no: 2117250020182");
        System.out.println("  +==================================+");
        sc.close();
    }
}
