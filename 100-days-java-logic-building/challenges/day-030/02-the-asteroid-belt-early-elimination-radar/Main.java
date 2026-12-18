import java.util.Scanner;
public class Main {

    private static long gcd(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    private static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) return false;
        }
        return true;
    }

    private static boolean isPerfect(int number) {
        if (number <= 1) return false;
        int sum = 1;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                sum += divisor;
                int pair = number / divisor;
                if (pair != divisor) sum += pair;
            }
        }
        return sum == number;
    }

    private static boolean qualifies(int number, int reference) {
        return isPrime(number) && !isPerfect(number)
                && gcd(number, reference) == 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int left = scanner.nextInt();
        int right = scanner.nextInt();
        int reference = scanner.nextInt();
        int count = 0;
        for (int candidate = left; candidate <= right; candidate++) {
            if ((candidate % 2 == 0 || candidate % 3 == 0)
                    && candidate != 2 && candidate != 3) {
                continue;
            }
            if (qualifies(candidate, reference)) count++;
        }
        System.out.println(count);
    }
}
