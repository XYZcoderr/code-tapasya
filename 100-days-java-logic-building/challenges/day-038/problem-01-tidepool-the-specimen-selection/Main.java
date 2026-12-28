import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static int[] values;
    private static int[] selection;
    private static int k;
    private static StringBuilder output;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        k = scanner.nextInt();

        values = new int[n];
        selection = new int[k];
        output = new StringBuilder();

        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        Arrays.sort(values);

        generate(0, 0);

        System.out.print(output);

        scanner.close();
    }

    private static void generate(int startIndex, int selectedCount) {
        if (selectedCount == k) {
            for (int i = 0; i < k; i++) {
                if (i > 0) {
                    output.append(" ");
                }
                output.append(selection[i]);
            }
            output.append("\n");
            return;
        }

        int remainingNeeded = k - selectedCount;
        int lastPossibleIndex = values.length - remainingNeeded;

        for (int i = startIndex; i <= lastPossibleIndex; i++) {
            selection[selectedCount] = values[i];

            generate(i + 1, selectedCount + 1);
        }
    }
}
