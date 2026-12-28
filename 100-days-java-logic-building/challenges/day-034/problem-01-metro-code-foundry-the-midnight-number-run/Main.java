import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int length = scanner.nextInt();
        int count = scanner.nextInt();

        boolean[] allowed = new boolean[10];

        for (int i = 0; i < count; i++) {
            int digit = scanner.nextInt();
            allowed[digit] = true;
        }

        long start = length == 1 ? 0 : powerOfTen(length - 1);
        long end = powerOfTen(length) - 1;

        StringBuilder result = new StringBuilder();

        for (long candidate = start; candidate <= end; candidate++) {
            long remaining = candidate;
            boolean valid = true;

            do {
                int digit = (int) (remaining % 10);

                if (!allowed[digit]) {
                    valid = false;
                    break;
                }

                remaining /= 10;
            } while (remaining > 0);

            if (valid) {
                result.append(candidate).append("\n");
            }
        }

        if (result.length() == 0) {
            System.out.println(-1);
        } else {
            System.out.print(result);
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
