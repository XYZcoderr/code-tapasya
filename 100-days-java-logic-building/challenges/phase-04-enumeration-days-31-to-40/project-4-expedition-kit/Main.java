import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static int target;
    private static int[] weights;
    private static long[] suffixWeightSum;
    private static boolean found;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        target = scanner.nextInt();

        if (n < 1 || n > 20 || target < 1 || target > 20000) {
            System.out.println("Invalid input");
            scanner.close();
            return;
        }

        weights = new int[n];
        for (int index = 0; index < n; index++) {
            weights[index] = scanner.nextInt();

            // Positive weights are required for the pruning rules to be safe.
            if (weights[index] <= 0 || weights[index] > 1000) {
                System.out.println("Invalid input");
                scanner.close();
                return;
            }
        }

        // suffixWeightSum[i] stores the sum of all weights from i onward.
        suffixWeightSum = new long[n + 1];
        for (int index = n - 1; index >= 0; index--) {
            suffixWeightSum[index] = suffixWeightSum[index + 1] + weights[index];
        }

        List<Integer> selectedIndices = new ArrayList<>();

        // Begin with item zero, no selected weight, and an empty selection.
        search(0, 0, selectedIndices);

        if (!found) {
            System.out.println("No feasible kit");
        }

        scanner.close();
    }

    private static void search(
            int index, long currentSum, List<Integer> selectedIndices) {

        // An exact match is a complete solution. Positive weights mean
        // adding further items would make the sum too large.
        if (currentSum == target) {
            System.out.println(selectedIndices + " -> " + currentSum);
            found = true;
            return;
        }

        // No items remain, so this branch cannot make another decision.
        if (index == weights.length) {
            return;
        }

        // Safe pruning rule 1: positive remaining weights cannot reduce an overshoot.
        if (currentSum > target) {
            return;
        }

        // Safe pruning rule 2: even choosing every remaining item is insufficient.
        if (currentSum + suffixWeightSum[index] < target) {
            return;
        }

        // Decision A: include the current item.
        selectedIndices.add(index);
        search(index + 1, currentSum + weights[index], selectedIndices);

        // Backtrack: remove the choice before exploring the alternative.
        selectedIndices.remove(selectedIndices.size() - 1);

        // Decision B: skip the current item.
        search(index + 1, currentSum, selectedIndices);
    }
}
