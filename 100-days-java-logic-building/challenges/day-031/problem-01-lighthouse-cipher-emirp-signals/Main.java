import java.util.Scanner;

public class Main {
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }

        return true;
    }

    public static int reverseNumber(int number) {
        int reversed = 0;

        while (number > 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return reversed;
    }

    public static boolean isEmirp(int number) {
        if (!isPrime(number)) {
            return false;
        }

        int reversed = reverseNumber(number);

        if (reversed == number) {
            return false;
        }

        return isPrime(reversed);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int left = scanner.nextInt();
        int right = scanner.nextInt();

        StringBuilder result = new StringBuilder();

        for (int candidate = left; candidate <= right; candidate++) {
            if (isEmirp(candidate)) {
                if (result.length() > 0) {
                    result.append(" ");
                }

                result.append(candidate);
            }
        }

        if (result.length() == 0) {
            System.out.println(-1);
        } else {
            System.out.println(result);
        }

        scanner.close();
    }
}
