# Solution — Coral Reef Rescue: The Supply Capsule Combinations

## Java implementation

```java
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
```

## Algorithm

1. Read the available values and target.
2. Sort the available values in ascending order.
3. Start recursive search with:
   - `startIndex = 0`
   - `currentSum = 0`
   - An empty combination.
4. If `currentSum == target`, record the combination and return.
5. Iterate through candidate values beginning at `startIndex`.
6. Calculate the sum after selecting the candidate.
7. If the new sum exceeds the target, stop the loop.
8. Append the candidate to the current combination.
9. Recurse using index `i`, not `i + 1`, because the same value may be reused.
10. Restore the combination after returning from recursion.
11. If no combination was found, print `No solution`.

## Why does recursion use `i`, not `i + 1`?

The problem explicitly allows unlimited reuse of every available value.

If the algorithm chooses the value at index `i`, it must be allowed to choose that same value again.

Therefore, the recursive call is:

```java
generate(i, nextSum, combination);
```

If it used `i + 1`, each value could be selected at most once, which would solve a different problem.

## Why does the algorithm never move backwards?

The next recursive call starts at the current index, not at zero.

This means a combination may contain:

```text
2 2 3
```

but the algorithm will not separately generate:

```text
2 3 2
3 2 2
```

The non-decreasing construction gives each multiset one canonical representation.

## Why is the overshoot pruning safe?

All candidate values are positive.

If the current sum plus the next value exceeds the target, every later candidate is at least as large because the values are sorted.

Adding any later candidate would also exceed the target.

Therefore, the loop can safely stop.

If negative values were permitted, this argument would no longer be valid because a later negative value could reduce the sum.

## Why restore the StringBuilder?

Each recursive call temporarily appends a selected value. When that branch is finished, the program must return to the exact combination that existed before the choice.

The code stores the previous length and restores it:

```java
combination.setLength(previousLength);
```

This is backtracking: make a choice, explore it, then undo the choice before trying another one.

## Complexity analysis

Let `S` be the number of recursive search states visited and `L` the total number of characters written to the output.

- Sorting: `O(N log N)`.
- Search: `O(S)` recursive states, with up to `N` candidate checks per state in the straightforward upper bound.
- Output construction: proportional to `L`.
- Recursion depth: at most `T / min(values)`, because every selected value is at least one.
- Working recursion state: `O(T / min(values))`, excluding stored output.

The exact number of states depends on the values and target. This is a combinatorial search problem; pruning helps, but does not guarantee polynomial time.

## Correctness proof

**Every printed combination is valid.**

The algorithm appends only values from the available input. It prints only when the current sum equals the target. Therefore, every printed combination uses permitted values and has the required sum.

**Every valid combination is generated.**

Consider any valid multiset. Since values in a combination can be rearranged without changing the answer, write its values in non-decreasing order. At each level, the loop considers every candidate index from the current `startIndex` onward. Reusing the current value is allowed because recursion continues from index `i`. Thus the sorted representation of every valid multiset is reachable.

**No combination is generated twice.**

Every generated sequence is non-decreasing in candidate index. Each multiset has exactly one non-decreasing representation because the available values are distinct. Therefore, no ordering duplicate is generated.

**Pruning does not remove a valid answer.**

All values are positive and sorted. If adding the current candidate makes the sum exceed the target, every later candidate is at least as large and also exceeds the target. No extension of that branch can return to the target. Stopping the loop is safe.

## Edge cases

- Smallest available value equals the target: one single-value combination is found.
- Target is not representable: print `No solution`.
- Only one available value: repeated use is supported.
- Several values can be reused: recursion continues at the same index.
- Target is reached: record the answer and return; adding another positive value would exceed it.
