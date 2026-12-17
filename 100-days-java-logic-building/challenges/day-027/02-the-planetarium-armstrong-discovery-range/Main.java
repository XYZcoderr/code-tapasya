import java.util.Scanner;

public class Main {
    private static int countDigits(int number) {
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

    private static long integerPower(int base, int exponent) {
        long result = 1;

        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }

        return result;
    }

    private static boolean isArmstrong(int number) {
        int digitCount = countDigits(number);
        int remaining = number;
        long sum = 0;

        if (number == 0) {
            return true;
        }

        while (remaining > 0) {
            int digit = remaining % 10;
            sum += integerPower(digit, digitCount);
            remaining /= 10;
        }

        return sum == number;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int left = scanner.nextInt();
        int right = scanner.nextInt();

        boolean found = false;

        for (int number = left; number <= right; number++) {
            if (isArmstrong(number)) {
                if (found) {
                    System.out.print(" ");
                }

                System.out.print(number);
                found = true;
            }
        }

        if (!found) {
            System.out.println("NONE");
        } else {
            System.out.println();
        }
    }
}
