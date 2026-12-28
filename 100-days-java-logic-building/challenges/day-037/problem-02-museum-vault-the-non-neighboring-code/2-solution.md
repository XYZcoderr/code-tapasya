# Solution — Museum Vault: The Non-Neighboring Code

## Java implementation

```java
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
```

## Algorithm

1. Read `N` and the distinct digits.
2. Create a `used` array to track which input positions have been selected.
3. Initialize the valid permutation count to zero.
4. Start recursive generation at position zero, with no previous digit.
5. Try every digit that has not been used.
6. If this is not the first position, compare the candidate digit with the previous digit.
7. If their absolute difference is one, skip this choice.
8. Otherwise, mark the digit as used and recursively fill the next position.
9. After recursion returns, unmark the digit.
10. When all positions are filled, increment the valid count.
11. Print the final count.

## Why check the previous digit only?

The restriction concerns adjacent positions.

When a new digit is placed at the current position, the only newly created adjacent pair is:

```text
previous position, current position
```

All earlier adjacent pairs were already checked when those positions were filled.

Therefore, checking the previous digit is sufficient. Comparing the new digit with every earlier digit would enforce a different, stronger rule.

## Why prune an invalid choice immediately?

If the current digit differs from the previous digit by exactly one, no later choice can repair that already-invalid adjacent pair.

The partial sequence can never become valid.

The `continue` statement skips that branch before marking the digit or making a recursive call.

This is an example of **pruning**: stop exploring a partial candidate as soon as it is impossible for that branch to produce a valid complete answer.

## Why pass `previousDigit` as a parameter?

The recursive method needs to know the final digit of the partial sequence so it can validate the next choice.

Passing it as a parameter gives each recursive call the correct local context.

The initial value `-1` is a sentinel indicating that no digit has been selected yet. Since valid digits are between zero and nine, `-1` cannot be a real digit.

## Complexity analysis

There are at most `N!` complete permutations. Each recursive state tries at most `N` input positions, and the adjacency check takes constant time.

- **Worst-case time complexity:** `O(N × N!)`.
- **Auxiliary space:** `O(N)` for the `used` array and recursion depth.
- **Output space:** `O(1)` beyond the recursion state, because only a counter is printed.

Pruning can reduce the number of explored branches, but the worst-case upper bound remains factorial.

## Correctness proof

**Every counted sequence is valid.**

The recursion selects only unused digits, so every complete sequence contains every input digit exactly once. Before a digit is selected after the first position, its absolute difference from the previous digit is checked. A branch is continued only when that difference is not one. Therefore every adjacent pair in a completed sequence satisfies the restriction. The count is increased only at a complete sequence.

**Every valid permutation is counted.**

Consider any valid permutation. At each position, its required digit has not appeared earlier, so it is available. Since the permutation is valid, its difference from the previous digit is not one. The algorithm therefore does not prune that choice and explores it. Repeating this reasoning for every position reaches the complete permutation and increments the count.

**No permutation is counted more than once.**

At each position, the algorithm selects one unused input index. A complete permutation uniquely identifies the selected index at each position because all input digits are distinct. Thus each permutation corresponds to exactly one recursive path and is counted once.

## Edge cases

- `N = 1`: the single arrangement is valid.
- All digit differences are at least two: every permutation is valid.
- Two input digits differ by one and `N = 2`: no permutation is valid.
- A partial sequence creates a forbidden adjacent pair: that branch is pruned immediately.
- Input order does not affect the count.
