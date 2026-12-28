import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static int[] energy;
    private static int target;
    private static int validCount;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int k = scanner.nextInt();
        target = scanner.nextInt();

        energy = new int[n];

        for (int i = 0; i < n; i++) {
            energy[i] = scanner.nextInt();
        }

        Arrays.sort(energy);

        validCount = 0;

        countCombinations(0, k, 0);

        System.out.println(validCount);

        scanner.close();
    }

    private static void countCombinations(int startIndex, int remaining, int currentSum) {
        if (remaining == 0) {
            if (currentSum == target) {
                validCount++;
            }
            return;
        }

        if (energy.length - startIndex < remaining) {
            return;
        }

        int minimumPossible = currentSum;
        for (int i = 0; i < remaining; i++) {
            minimumPossible += energy[startIndex + i];
        }

        if (minimumPossible > target) {
            return;
        }

        int maximumPossible = currentSum;
        for (int i = 0; i < remaining; i++) {
            maximumPossible += energy[energy.length - 1 - i];
        }

        if (maximumPossible < target) {
            return;
        }

        int lastPossibleIndex = energy.length - remaining;

        for (int i = startIndex; i <= lastPossibleIndex; i++) {
            int nextSum = currentSum + energy[i];

            if (nextSum > target) {
                break;
            }

            countCombinations(i + 1, remaining - 1, nextSum);
        }
    }
}
