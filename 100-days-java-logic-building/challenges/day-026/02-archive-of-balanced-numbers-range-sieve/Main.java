import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int left = scanner.nextInt();
        int right = scanner.nextInt();

        long[] divisorSum = new long[right + 1];

        for (int divisor = 1; divisor <= right / 2; divisor++) {
            for (int multiple = divisor * 2; multiple <= right; multiple += divisor) {
                divisorSum[multiple] += divisor;
            }
        }

        boolean found = false;

        for (int number = left; number <= right; number++) {
            if (divisorSum[number] == number) {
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
