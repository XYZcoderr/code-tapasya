import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int length = scanner.nextInt();
        long multiplier = scanner.nextLong();

        long start = powerOfTen(length - 1);
        long end = powerOfTen(length) - 1;

        boolean found = false;

        for (long candidate = start; candidate <= end; candidate++) {
            long remaining = candidate;
            long digitProduct = 1;

            while (remaining > 0) {
                int digit = (int) (remaining % 10);
                digitProduct *= digit;
                remaining /= 10;
            }

            long expectedValue = multiplier * digitProduct;

            if (candidate == expectedValue) {
                System.out.println(candidate);
                found = true;
            }
        }

        if (!found) {
            System.out.println(-1);
        }

        scanner.close();
    }

    private static long powerOfTen(int exponent) {
        long result = 1;

        for (int i = 0; i < exponent; i++) {
            result *= 10;
        }

        return result;
    }
}
