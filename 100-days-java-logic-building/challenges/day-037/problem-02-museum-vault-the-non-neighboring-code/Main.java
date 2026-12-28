import java.util.Scanner;

public class Main {
    private static int[] digits;
    private static boolean[] used;
    private static int validCount;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        digits = new int[n];
        used = new boolean[n];
        validCount = 0;

        for (int i = 0; i < n; i++) {
            digits[i] = scanner.nextInt();
        }

        generate(0, -1);

        System.out.println(validCount);

        scanner.close();
    }

    private static void generate(int position, int previousDigit) {
        if (position == digits.length) {
            validCount++;
            return;
        }

        for (int i = 0; i < digits.length; i++) {
            if (!used[i]) {
                int currentDigit = digits[i];

                if (position > 0 && Math.abs(currentDigit - previousDigit) == 1) {
                    continue;
                }

                used[i] = true;

                generate(position + 1, currentDigit);

                used[i] = false;
            }
        }
    }
}
