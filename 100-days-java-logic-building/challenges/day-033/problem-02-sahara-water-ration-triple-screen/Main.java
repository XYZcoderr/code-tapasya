import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    static class Item {
        int value;
        int originalIndex;

        Item(int value, int originalIndex) {
            this.value = value;
            this.originalIndex = originalIndex;
        }
    }

    static class Triple implements Comparable<Triple> {
        int first;
        int second;
        int third;

        Triple(int a, int b, int c) {
            int[] indices = {a, b, c};
            Arrays.sort(indices);
            first = indices[0];
            second = indices[1];
            third = indices[2];
        }

        @Override
        public int compareTo(Triple other) {
            if (first != other.first) {
                return Integer.compare(first, other.first);
            }
            if (second != other.second) {
                return Integer.compare(second, other.second);
            }
            return Integer.compare(third, other.third);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();

        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            items[i] = new Item(scanner.nextInt(), i);
        }

        Arrays.sort(items, Comparator
                .comparingInt((Item item) -> item.value)
                .thenComparingInt(item -> item.originalIndex));

        List<Triple> answers = new ArrayList<>();

        for (int i = 0; i < n - 2; i++) {
            long smallestPossible = (long) items[i].value
                    + items[i + 1].value
                    + items[i + 2].value;

            if (smallestPossible > target) {
                break;
            }

            long largestPossible = (long) items[i].value
                    + items[n - 2].value
                    + items[n - 1].value;

            if (largestPossible < target) {
                continue;
            }

            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                long sum = (long) items[i].value
                        + items[left].value
                        + items[right].value;

                if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                } else {
                    int leftValue = items[left].value;
                    int rightValue = items[right].value;

                    if (leftValue != rightValue) {
                        int leftEnd = left;
                        int rightStart = right;

                        while (leftEnd + 1 < right && items[leftEnd + 1].value == leftValue) {
                            leftEnd++;
                        }

                        while (rightStart - 1 > left && items[rightStart - 1].value == rightValue) {
                            rightStart--;
                        }

                        for (int a = left; a <= leftEnd; a++) {
                            for (int b = rightStart; b <= right; b++) {
                                answers.add(new Triple(
                                        items[i].originalIndex,
                                        items[a].originalIndex,
                                        items[b].originalIndex
                                ));
                            }
                        }

                        left = leftEnd + 1;
                        right = rightStart - 1;
                    } else {
                        for (int a = left; a < right; a++) {
                            for (int b = a + 1; b <= right; b++) {
                                answers.add(new Triple(
                                        items[i].originalIndex,
                                        items[a].originalIndex,
                                        items[b].originalIndex
                                ));
                            }
                        }
                        break;
                    }
                }
            }
        }

        answers.sort(null);

        if (answers.isEmpty()) {
            System.out.println(-1);
        } else {
            StringBuilder result = new StringBuilder();
            for (Triple triple : answers) {
                result.append(triple.first)
                      .append(" ")
                      .append(triple.second)
                      .append(" ")
                      .append(triple.third)
                      .append("\n");
            }
            System.out.print(result);
        }

        scanner.close();
    }
}
