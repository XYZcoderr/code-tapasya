import java.util.Scanner;

public class Main {
    public static long floorSquareRoot(long number) {
        long root = (long) Math.sqrt(number);

        while ((root + 1) <= number / (root + 1)) {
            root++;
        }

        while (root > number / root) {
            root--;
        }

        return root;
    }

    public static long ceilSquareRoot(long number) {
        long floorRoot = floorSquareRoot(number);

        if (floorRoot * floorRoot == number) {
            return floorRoot;
        }

        return floorRoot + 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long left = scanner.nextLong();
        long right = scanner.nextLong();

        long firstRoot = ceilSquareRoot(left);
        long lastRoot = floorSquareRoot(right);

        long firstEligibleRoot = firstRoot;

        long remainder = firstEligibleRoot % 3;
        if (remainder != 0) {
            firstEligibleRoot += 3 - remainder;
        }

        StringBuilder result = new StringBuilder();

        for (long root = firstEligibleRoot; root <= lastRoot; root += 3) {
            long square = root * root;

            if (result.length() > 0) {
                result.append(" ");
            }

            result.append(square);
        }

        if (result.length() == 0) {
            System.out.println(-1);
        } else {
            System.out.println(result);
        }

        scanner.close();
    }
}
