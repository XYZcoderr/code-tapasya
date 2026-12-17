import java.util.Scanner;

/**
 * Harborlight Fleet Operations — Daily Movement Analyzer
 *
 * A loop-driven operational report over a sequence of daily vehicle counts.
 * It demonstrates:
 * - counting loops and range traversal
 * - accumulating a total and a running total
 * - counting values satisfying conditions
 * - tracking minimum and maximum without arrays
 * - repeated transformations through a sequence of readings
 * - loop invariant reasoning: after processing i readings, total is the sum
 *   of exactly those i readings and counters describe exactly those readings.
 *
 * Input:
 *   numberOfDays threshold
 *   followed by numberOfDays non-negative daily counts
 *
 * Constraints are deliberately small and use only concepts from Phase 2.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfDays = scanner.nextInt();
        int threshold = scanner.nextInt();

        if (numberOfDays <= 0 || threshold < 0) {
            System.out.println("INVALID INPUT");
            return;
        }

        int total = 0;
        int aboveThresholdDays = 0;
        int zeroActivityDays = 0;
        int maximum = -1;
        int minimum = Integer.MAX_VALUE;

        System.out.println("=== HARBORLIGHT DAILY FLEET REPORT ===");

        for (int day = 1; day <= numberOfDays; day++) {
            int vehicles = scanner.nextInt();

            if (vehicles < 0) {
                System.out.println("INVALID INPUT");
                return;
            }

            total += vehicles;

            if (vehicles > threshold) {
                aboveThresholdDays++;
            }

            if (vehicles == 0) {
                zeroActivityDays++;
            }

            if (vehicles > maximum) {
                maximum = vehicles;
            }

            if (vehicles < minimum) {
                minimum = vehicles;
            }

            System.out.println("DAY " + day
                    + " | VEHICLES " + vehicles
                    + " | RUNNING TOTAL " + total);
        }

        int average = total / numberOfDays;

        System.out.println("TOTAL VEHICLES: " + total);
        System.out.println("AVERAGE PER DAY (INTEGER): " + average);
        System.out.println("DAYS ABOVE THRESHOLD: " + aboveThresholdDays);
        System.out.println("ZERO-ACTIVITY DAYS: " + zeroActivityDays);
        System.out.println("MAXIMUM DAILY COUNT: " + maximum);
        System.out.println("MINIMUM DAILY COUNT: " + minimum);
    }
}
