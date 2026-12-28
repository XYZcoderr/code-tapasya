# Solution — Aurora Radio: The Six-Tone Sequence

## Java implementation

```java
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
```

## Algorithm

1. Read `N` and the `N` distinct digits.
2. Sort the digits in ascending order.
3. Create:
   - `sequence`, which stores the permutation currently being built.
   - `used`, which records whether each input digit is already present in the current sequence.
4. Start recursive generation at position zero.
5. At the current position, try every digit that has not been used.
6. Mark the chosen digit as used and place it in the current position.
7. Recursively fill the next position.
8. When all positions are filled, append the complete sequence to the output.
9. After the recursive call returns, unmark the chosen digit so another branch can use it.
10. Print the accumulated output.

## Why sort the input first?

The recursive procedure tries available digits from left to right in the sorted array.

This makes the first position increase in ascending order. For each first-position choice, the remaining choices are also explored in ascending order.

As a result, the generated permutations are already in lexicographic order. No separate sorting of the final output is required.

## Why use a `used` array?

A permutation must use every input digit exactly once.

The `used[i]` flag answers:

> Has the digit at input index `i` already been selected for the current partial sequence?

The array is indexed by input position rather than by digit value. This is a general representation that works even if the input values are not consecutive.

## Why reset `used[i]` after recursion?

The recursive call explores one complete branch of choices.

When it returns, the program must restore the state that existed before that choice. Otherwise, later branches would incorrectly believe the digit was still occupied.

This restore step is called **backtracking**:

```java
used[i] = true;
sequence[position] = digits[i];

generate(position + 1);

used[i] = false;
```

The final assignment is essential. It makes the selected digit available to sibling branches.

## Complexity analysis

There are `N!` permutations.

Each completed permutation requires `N` digits to be appended.

- **Time complexity:** `O(N × N!)` including output construction.
- **Auxiliary space:** `O(N)` for the current sequence, used flags, and recursion depth.
- **Output storage:** `O(N × N!)` characters in the `StringBuilder`.

The constraint `N <= 8` keeps the output manageable: at most `8! = 40,320` sequences.

## Correctness proof

**Every printed sequence is a valid permutation.**

A position is filled only with a digit whose `used` flag is false. The digit is then marked used before the next position is filled. Therefore no digit can be selected twice in one sequence. A sequence is printed only when all `N` positions are filled. Since there are exactly `N` distinct input digits and no digit is repeated, every input digit appears exactly once.

**Every valid permutation is generated.**

At each position, the algorithm tries every input digit not already used. Consider any target permutation. At its first position, the required digit is available and is explored. At its second position, the target's second digit is available because it differs from the first, and that choice is explored. This reasoning continues for every position. Therefore the recursion reaches and prints the target permutation.

**No permutation is printed more than once.**

At each position, a particular input digit is selected in one branch only. A complete sequence uniquely determines the selected digit at every position. Therefore no two different recursive paths can produce the same sequence when all input digits are distinct.

**The output is lexicographically ordered.**

The input array is sorted. At every position, available digits are tried in ascending order. The recursive search fully explores the subtree for a smaller choice before moving to a larger choice. Thus the complete sequences are generated in lexicographic order.

## Edge cases

- `N = 1`: exactly one sequence is printed.
- The input digits are in descending order: sorting still produces the required output order.
- Zero is present: sequences beginning with zero are included.
- `N = 8`: exactly 40,320 sequences are generated.
- The input contains distinct digits by constraint, so equal-value permutations do not arise.
