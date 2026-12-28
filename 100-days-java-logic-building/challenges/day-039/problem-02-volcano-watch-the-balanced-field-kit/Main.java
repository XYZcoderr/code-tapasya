import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static int[][] categories;
    private static int[] minimumRemaining;
    private static int[] maximumRemaining;
    private static int[] selection;
    private static int target;
    private static StringBuilder output;
    private static boolean found;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int categoryCount = scanner.nextInt();
        target = scanner.nextInt();

        categories = new int[categoryCount][];
        minimumRemaining = new int[categoryCount + 1];
        maximumRemaining = new int[categoryCount + 1];
        selection = new int[categoryCount];

        for (int i = 0; i < categoryCount; i++) {
            int modelCount = scanner.nextInt();
            categories[i] = new int[modelCount];

            for (int j = 0; j < modelCount; j++) {
                categories[i][j] = scanner.nextInt();
            }

            Arrays.sort(categories[i]);
        }

        for (int i = categoryCount - 1; i >= 0; i--) {
            minimumRemaining[i] = minimumRemaining[i + 1] + categories[i][0];
            maximumRemaining[i] = maximumRemaining[i + 1]
                    + categories[i][categories[i].length - 1];
        }

        output = new StringBuilder();
        found = false;

        search(0, 0);

        if (found) {
            System.out.print(output);
        } else {
            System.out.println("No solution");
        }

        scanner.close();
    }

    private static void search(int categoryIndex, int currentSum) {
        if (categoryIndex == categories.length) {
            if (currentSum == target) {
                for (int i = 0; i < selection.length; i++) {
                    if (i > 0) {
                        output.append(" ");
                    }
                    output.append(selection[i]);
                }
                output.append("\n");
                found = true;
            }
            return;
        }

        int smallestPossibleTotal = currentSum + minimumRemaining[categoryIndex];
        int largestPossibleTotal = currentSum + maximumRemaining[categoryIndex];

        if (smallestPossibleTotal > target || largestPossibleTotal < target) {
            return;
        }

        for (int weight : categories[categoryIndex]) {
            int nextSum = currentSum + weight;

            selection[categoryIndex] = weight;

            search(categoryIndex + 1, nextSum);
        }
    }
}
