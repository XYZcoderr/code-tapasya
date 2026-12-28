import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static int[] digits;
    private static boolean[] used;
    private static int[] sequence;
    private static StringBuilder output;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        digits = new int[n];
        used = new boolean[n];
        sequence = new int[n];
        output = new StringBuilder();

        for (int i = 0; i < n; i++) {
            digits[i] = scanner.nextInt();
        }

        Arrays.sort(digits);

        generate(0);

        System.out.print(output);

        scanner.close();
    }

    private static void generate(int position) {
        if (position == digits.length) {
            for (int digit : sequence) {
                output.append(digit);
            }
            output.append("\n");
            return;
        }

        for (int i = 0; i < digits.length; i++) {
            if (!used[i]) {
                used[i] = true;
                sequence[position] = digits[i];

                generate(position + 1);

                used[i] = false;
            }
        }
    }
}
