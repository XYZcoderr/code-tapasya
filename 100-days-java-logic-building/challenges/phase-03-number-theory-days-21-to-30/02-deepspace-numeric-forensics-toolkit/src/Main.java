import java.util.Scanner;

/**
 * DeepSpace Numeric Forensics
 *
 * Phase 2 capstone for digit processing and repeated transformations.
 * The program analyzes one signed 32-bit integer and reports:
 * - number of digits
 * - sum of digits
 * - reversed value (with overflow-safe long arithmetic)
 * - palindrome classification
 * - repeated digit sum (digital root for non-negative magnitude)
 *
 * The input is read as long so the magnitude of Integer.MIN_VALUE can be
 * represented safely. The accepted input range is the signed 32-bit range.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long input = scanner.nextLong();

        if (input < Integer.MIN_VALUE || input > Integer.MAX_VALUE) {
            System.out.println("INPUT OUT OF RANGE");
            return;
        }

        long magnitude = input < 0 ? -input : input;

        int digitCount = countDigits(magnitude);
        int digitSum = sumDigits(magnitude);
        long reversed = reverseDigits(magnitude);
        boolean palindrome = input >= 0 && magnitude == reversed;
        int repeatedDigitSum = reduceToOneDigit(digitSum);

        System.out.println("=== DEEPSPACE NUMERIC FORENSICS ===");
        System.out.println("INPUT: " + input);
        System.out.println("DIGITS: " + digitCount);
        System.out.println("DIGIT SUM: " + digitSum);
        System.out.println("REVERSED MAGNITUDE: " + reversed);
        System.out.println("PALINDROME: " + (palindrome ? "YES" : "NO"));
        System.out.println("REPEATED DIGIT SUM: " + repeatedDigitSum);
    }

    /**
     * Zero has one digit. Repeated integer division removes the last digit.
     */
    private static int countDigits(long number) {
        if (number == 0) {
            return 1;
        }

        int count = 0;
        while (number > 0) {
            count++;
            number /= 10;
        }
        return count;
    }

    /**
     * The last decimal digit is number % 10.
     * Integer division by 10 removes that digit.
     */
    private static int sumDigits(long number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    /**
     * Builds the reversed number from left to right:
     * previous result * 10 + next extracted digit.
     * long is used so the reversed 32-bit input magnitude is safe.
     */
    private static long reverseDigits(long number) {
        long reversed = 0;
        while (number > 0) {
            long lastDigit = number % 10;
            reversed = reversed * 10 + lastDigit;
            number /= 10;
        }
        return reversed;
    }

    /**
     * Repeats digit summation until one digit remains.
     * Example: 987 -> 9 + 8 + 7 = 24 -> 2 + 4 = 6.
     */
    private static int reduceToOneDigit(int number) {
        while (number >= 10) {
            int sum = 0;
            while (number > 0) {
                sum += number % 10;
                number /= 10;
            }
            number = sum;
        }
        return number;
    }
}
