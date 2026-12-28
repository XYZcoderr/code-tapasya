import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static int[] values;
    private static int target;
    private static StringBuilder output;
    private static boolean found;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        target = scanner.nextInt();

        values = new int[n];

        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        Arrays.sort(values);

        output = new StringBuilder();
        found = false;

        generate(0, 0, new StringBuilder());

        if (found) {
            System.out.print(output);
        } else {
            System.out.println("No solution");
        }

        scanner.close();
    }

    private static void generate(int startIndex, int currentSum, StringBuilder combination) {
        if (currentSum == target) {
            output.append(combination).append("\n");
            found = true;
            return;
        }

        for (int i = startIndex; i < values.length; i++) {
            int nextSum = currentSum + values[i];

            if (nextSum > target) {
                break;
            }

            int previousLength = combination.length();

            if (previousLength > 0) {
                combination.append(" ");
            }

            combination.append(values[i]);

            generate(i, nextSum, combination);

            combination.setLength(previousLength);
        }
    }
}
