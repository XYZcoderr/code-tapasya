import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the inclusive range and the required divisor.
        int left = scanner.nextInt();
        int right = scanner.nextInt();
        int divisor = scanner.nextInt();

        // Validate the input before starting the search.
        if (left > right || divisor <= 0) {
            System.out.println("Invalid input");
            scanner.close();
            return;
        }

        boolean found = false;

        // Enumerate every integer in the closed interval.
        for (int candidate = left; candidate <= right; candidate++) {
            // A candidate must satisfy every business rule.
            boolean divisibleByRequiredValue = candidate % divisor == 0;
            boolean isOdd = candidate % 2 != 0;
            boolean isNotDivisibleByThree = candidate % 3 != 0;

            if (divisibleByRequiredValue && isOdd && isNotDivisibleByThree) {
                if (found) {
                    System.out.print(" ");
                }
                System.out.print(candidate);
                found = true;
            }
        }

        // Make the empty-result case explicit.
        if (!found) {
            System.out.println("No qualifying readings");
        } else {
            System.out.println();
        }

        scanner.close();
    }
}
