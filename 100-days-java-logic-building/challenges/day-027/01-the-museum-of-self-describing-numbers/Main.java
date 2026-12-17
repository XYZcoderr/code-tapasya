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

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        int digitCount = countDigits(number);
        int remaining = number;
        long sum = 0;

        if (number == 0) {
            sum = 0;
        } else {
            while (remaining > 0) {
                int digit = remaining % 10;
                sum += integerPower(digit, digitCount);
                remaining /= 10;
            }
        }

        if (sum == number) {
            System.out.println("ARMSTRONG");
        } else {
            System.out.println("NOT ARMSTRONG");
        }
    }
}
