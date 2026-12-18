# Complete Explanation — The Volcanic Sample's Prime Signature

## 1. What is prime factorization?

Prime factorization expresses an integer greater than 1 as a product of prime numbers. For example:

```text
84 = 2 × 2 × 3 × 7
```

The factors must be prime. Writing 84 as 4 × 21 is a factorization, but it is not a prime factorization because 4 and 21 are composite.

The Fundamental Theorem of Arithmetic guarantees that every integer greater than 1 has one unique prime factorization, apart from the order in which the prime factors are written.

## 2. Begin with the smallest possible prime factor

The smallest prime is 2. If 2 divides the number, divide it out. Continue dividing by 2 while it remains a factor. Only after all copies of 2 are removed should the algorithm try 3, then 4, then 5, and so on.

Why can the candidate sequence include composite values? It is safe to do so. A composite candidate cannot be the first candidate to divide the remaining value, because it has a smaller prime divisor that would already have been processed and removed. Skipping even candidates after 2 is a possible optimization, but the beginner-friendly implementation checks every integer candidate.

## 3. Why repeated division is essential

Consider 72:

```text
72 / 2 = 36
36 / 2 = 18
18 / 2 = 9
```

The factor 2 occurs three times. If the algorithm divided only once and immediately moved on, it would fail to capture the full multiplicity.

## 4. Why trial division stops at the square root

At every point, the original N equals the product of all factors already printed multiplied by `remaining`. Initially, no factors have been printed and remaining = N, so the invariant holds. Whenever candidate divides remaining, printing candidate and dividing remaining by candidate preserves the product invariant. Candidates are tested in increasing order. If candidate divides remaining, it cannot be composite: any composite candidate has a prime divisor smaller than itself, and that smaller prime divisor would already have been tested and removed from remaining. Therefore every printed candidate is prime. Repeated division prints each occurrence of that prime factor, so multiplicity is preserved.

The outer loop stops when candidate > remaining / candidate, meaning candidate² > remaining. If remaining were composite, it would have a non-trivial factor at most its square root. That factor would be a candidate no greater than the current boundary and would already have been removed. Therefore the remaining value is either 1 or prime. If it is greater than 1, printing it completes the factorization. The invariant guarantees that the product of all printed factors is exactly the original N, and the increasing candidate order guarantees non-decreasing output.

## 5. Why the leftover value is prime

When all candidate divisors through the square-root boundary have been processed, any leftover value greater than one cannot be composite. A composite leftover would have a factor no greater than its square root, but that factor would already have been tested. Therefore the leftover is prime.

## 6. Why output can be streamed

The candidates are visited in increasing order, and each candidate is completely removed before the next one is considered. Therefore each factor can be printed immediately. There is no need to build an array and sort it later.

## 7. Detailed dry run

## Trace: N = 360

Start with `remaining = 360`.

| Candidate | Is it a divisor? | Factors printed now | New remaining |
|---:|---|---|---:|
| 2 | Yes | 2, 2, 2 | 45 |
| 3 | Yes | 3, 3 | 5 |
| 4 | No | — | 5 |
| 5 | The loop boundary is already passed after the remainder shrinks | Final leftover 5 | 1 conceptually |

The factor sequence is `2 2 2 3 3 5`. The product is 8 × 9 × 5 = 360.

A more precise control-flow view: after removing 3 twice, `remaining` is 5. The outer condition checks candidate 4 against `5 / 4`, which is 1, so the loop ends. The final leftover 5 is prime and is printed.

## Trace: N = 49

- Candidate 2 does not divide 49.
- Candidate 3 does not divide 49.
- Candidate 4 does not divide 49.
- Candidate 5 does not divide 49.
- Candidate 6 does not divide 49.
- Candidate 7 is still within the boundary because 7 ≤ 49 / 7.
- Divide 49 by 7: print 7 and leave 7.
- Divide 7 by 7: print 7 and leave 1.
- The loop ends. There is no leftover greater than one.

Output: `7 7`.

## Trace: N = 13

No candidate divisor is found before the square-root boundary. The remaining value is 13, which is prime, so it is printed once.


## 8. Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int remaining = scanner.nextInt();

        boolean firstPrinted = false;
        int candidate = 2;

        while (candidate <= remaining / candidate) {
            while (remaining % candidate == 0) {
                if (firstPrinted) {
                    System.out.print(" ");
                }
                System.out.print(candidate);
                firstPrinted = true;
                remaining /= candidate;
            }
            candidate++;
        }

        if (remaining > 1) {
            if (firstPrinted) {
                System.out.print(" ");
            }
            System.out.print(remaining);
        }

        System.out.println();
    }
}
```

## 9. Common mistakes

- Prime factorization includes repeated factors. For example, 72 = 2 × 2 × 2 × 3 × 3.
- Do not stop after finding one factor. Divide repeatedly while the same candidate still divides the remaining value.
- The candidate must be increased in ascending order so the printed factors are non-decreasing.
- A candidate is prime when it is printed because any smaller prime divisor would already have been removed.
- After the loop, a remaining value greater than 1 is itself prime; do not forget to print it.
- Use `candidate <= remaining / candidate` rather than `candidate * candidate <= remaining` to avoid multiplication overflow.
- Do not store the factors; the problem explicitly asks for streaming output.
- The input is at least 2, so the output always contains at least one prime factor.

## 10. Complexity

Time: O(√N) worst case for the trial-division approach. The inner division loop removes repeated copies of a factor; the outer candidate loop tests possible divisors up to the square-root boundary of the shrinking remainder. Space: O(1) auxiliary space, because factors are printed immediately and never stored.

## 11. Transferable lessons

1. Repeatedly remove a discovered component to expose the structure that remains.
2. Use a proven boundary to avoid unnecessary search.
3. Exploit ordered discovery to avoid a later sorting step.
4. Maintain a product invariant while transforming the input.
5. Stream results when the output order is already guaranteed.
