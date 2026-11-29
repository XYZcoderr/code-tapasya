# Solution — The Championship Scoreboard

## Approach

First determine the maximum without sorting:
- Start by assuming `scoreA` is the maximum.
- Compare `scoreB` with the current maximum and update it when `scoreB` is greater.
- Compare `scoreC` with the current maximum and update it when `scoreC` is greater.

Then make a separate pass over the three values conceptually (three explicit equality checks) and count how many are equal to the maximum.

Separating maximum selection from counting makes the reasoning easier to verify. Use `>` to update the maximum and `==` to count matches. Do not use `>=` when updating as a way to count winners: the maximum value itself is unchanged by equal scores, and the count is a separate requirement.

## Algorithm

1. Read `scoreA`, `scoreB`, and `scoreC`.
2. Set `highest = scoreA`.
3. If `scoreB > highest`, assign `scoreB` to `highest`.
4. If `scoreC > highest`, assign `scoreC` to `highest`.
5. Set `championCount = 0`.
6. If `scoreA == highest`, increase `championCount` by one.
7. If `scoreB == highest`, increase `championCount` by one.
8. If `scoreC == highest`, increase `championCount` by one.
9. Print `highest`, then print `championCount` on the next line.

## Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int scoreA = scanner.nextInt();
        int scoreB = scanner.nextInt();
        int scoreC = scanner.nextInt();

        int highest = scoreA;

        if (scoreB > highest) {
            highest = scoreB;
        }

        if (scoreC > highest) {
            highest = scoreC;
        }

        int championCount = 0;

        if (scoreA == highest) {
            championCount++;
        }

        if (scoreB == highest) {
            championCount++;
        }

        if (scoreC == highest) {
            championCount++;
        }

        System.out.println(highest);
        System.out.println(championCount);

        scanner.close();
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(1). The program performs a fixed number of comparisons and assignments, independent of the magnitude of the input values.
- **Auxiliary Space Complexity:** O(1). Only a fixed number of integer variables are used.

## Correctness Argument

`highest` starts as `scoreA`. Each later score replaces it only when it is greater, so after both comparisons `highest` equals the maximum of all three scores. The three equality checks increase `championCount` once for each score equal to that maximum and never for a lower score. Therefore, the two output lines contain the highest score and exactly the number of finalists who achieved it.

## Why This Is an Appropriate Beginner Solution

The solution uses direct comparisons and simple variables. It does not require sorting, arrays, collections, or a library function. The goal is to make the decision logic visible and easy to reason about before introducing more advanced techniques.
