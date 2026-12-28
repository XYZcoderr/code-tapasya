import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static boolean foundCode;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String mode = scanner.next();

        if (mode.equals("CODES")) {
            int length = scanner.nextInt();
            int targetDigitSum = scanner.nextInt();
            int divisor = scanner.nextInt();

            if (length < 1 || length > 4 || divisor < 1 || divisor > 1000) {
                System.out.println("Invalid input");
            } else {
                generateCodes(length, targetDigitSum, divisor);
                if (!foundCode) {
                    System.out.println("No valid codes");
                } else {
                    System.out.println();
                }
            }
        } else if (mode.equals("PERMUTE")) {
            int n = scanner.nextInt();

            if (n < 1 || n > 8) {
                System.out.println("Invalid input");
                scanner.close();
                return;
            }

            int[] digits = new int[n];
            boolean[] seen = new boolean[10];

            for (int index = 0; index < n; index++) {
                digits[index] = scanner.nextInt();

                if (digits[index] < 0 || digits[index] > 9 || seen[digits[index]]) {
                    System.out.println("Invalid input");
                    scanner.close();
                    return;
                }
                seen[digits[index]] = true;
            }

            Arrays.sort(digits);
            int[] arrangement = new int[n];
            boolean[] used = new boolean[n];

            // Start recursive construction at position zero.
            generatePermutations(digits, arrangement, used, 0);
        } else {
            System.out.println("Invalid input");
        }

        scanner.close();
    }

    private static void generateCodes(int length, int targetDigitSum, int divisor) {
        int start = (int) Math.pow(10, length - 1);
        int end = (int) Math.pow(10, length) - 1;
        boolean firstOutput = true;

        // Scan fixed-length numbers in ascending order.
        for (int candidate = start; candidate <= end; candidate++) {
            int remaining = candidate;
            int digitSum = 0;
            boolean[] seen = new boolean[10];
            boolean hasRepeatedDigit = false;

            // Extract every decimal digit and detect repetition.
            while (remaining > 0) {
                int digit = remaining % 10;
                digitSum += digit;

                if (seen[digit]) {
                    hasRepeatedDigit = true;
                }
                seen[digit] = true;
                remaining /= 10;
            }

            if (!hasRepeatedDigit && digitSum == targetDigitSum && candidate % divisor == 0) {
                if (!firstOutput) {
                    System.out.print(" ");
                }
                System.out.print(candidate);
                firstOutput = false;
                foundCode = true;
            }
        }
    }

    private static void generatePermutations(
            int[] digits, int[] arrangement, boolean[] used, int position) {

        // A full arrangement is one complete permutation.
        if (position == digits.length) {
            for (int digit : arrangement) {
                System.out.print(digit);
            }
            System.out.println();
            return;
        }

        // Try every currently unused digit in sorted order.
        for (int index = 0; index < digits.length; index++) {
            if (!used[index]) {
                arrangement[position] = digits[index];
                used[index] = true;

                // Explore all arrangements that begin with this choice.
                generatePermutations(digits, arrangement, used, position + 1);

                // Undo the choice so another digit can occupy this position.
                used[index] = false;
            }
        }
    }
}
