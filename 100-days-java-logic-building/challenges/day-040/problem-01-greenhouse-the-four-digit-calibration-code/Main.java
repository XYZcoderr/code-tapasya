import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int targetSum = scanner.nextInt();
        boolean found = false;

        for (int a = 1; a <= 9; a++) {
            for (int b = 0; b <= 9; b++) {
                if (b == a) {
                    continue;
                }

                for (int c = 0; c <= 9; c++) {
                    if (c == a || c == b) {
                        continue;
                    }

                    int d = targetSum - a - b - c;

                    if (d < 0 || d > 9) {
                        continue;
                    }

                    if (d == a || d == b || d == c) {
                        continue;
                    }

                    if ((10 * c + d) % 4 != 0) {
                        continue;
                    }

                    int number = 1000 * a + 100 * b + 10 * c + d;

                    System.out.println(number);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No solution");
        }

        scanner.close();
    }
}
