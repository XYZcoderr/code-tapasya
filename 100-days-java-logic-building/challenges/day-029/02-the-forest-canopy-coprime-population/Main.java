import java.util.Scanner;

public class Main {
    private static long gcd(long first, long second) {
        while (second != 0) {
            long remainder = first % second;
            first = second;
            second = remainder;
        }

        return first;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int left = scanner.nextInt();
        int right = scanner.nextInt();
        long reference = scanner.nextLong();

        long count = 0;

        for (int candidate = left; candidate <= right; candidate++) {
            if (gcd(candidate, reference) == 1) {
                count++;
            }
        }

        System.out.println(count);
    }
}
