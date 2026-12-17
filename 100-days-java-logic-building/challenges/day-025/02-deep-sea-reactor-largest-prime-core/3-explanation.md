# Complete Explanation — The Deep-Sea Reactor's Largest Prime Core

## 1. Distinguish a factor from a prime factor

A factor only needs to divide the number. A prime factor must itself be prime. For example, 12 has divisors 1, 2, 3, 4, 6, and 12, but its prime factors are only 2 and 3.

The task asks for the largest prime factor, not the largest divisor.

## 2. Why factor stripping works

Start with the smallest possible prime factor, 2. Whenever it divides the remaining value, divide it out. Repeat until it no longer divides. Then move to the next candidate.

This process reveals the prime components in increasing order. Any smaller prime factor would already have been removed, so a candidate that successfully divides the remainder cannot be composite.

## 3. Track the maximum instead of storing the factorization

The full factor list is unnecessary. Because prime factors are discovered in non-decreasing order, every newly discovered factor is at least as large as the previous one. A single variable can retain the latest discovered factor.

## 4. Why the leftover value must be prime

The trial candidates are processed in increasing order. Whenever a candidate divides remaining, it is prime: if it were composite, it would have a smaller prime divisor that would already have been processed and removed. Assigning it to largestPrimeFactor therefore records a genuine prime factor. Because candidates are processed in increasing order, the recorded value never decreases and is the largest among all factors removed so far.

When the loop ends, candidate² is greater than remaining. If remaining is greater than 1 and composite, it must have a factor at most its square root. That factor would have been a candidate no greater than the current boundary and would have been removed, a contradiction. Therefore remaining is prime. It is larger than every candidate already removed, so it is the largest prime factor of the original number. If remaining is 1, all prime factors were already removed and largestPrimeFactor contains the largest one. Thus the algorithm returns the largest prime factor in every allowed case.

## 5. Why the leftover can be the largest factor

The loop has tested candidates up to the square-root boundary of the remaining value. Any composite leftover would have a factor within that boundary, which contradicts the fact that all such candidates have been processed. Therefore a leftover greater than one is prime. It is also larger than all previously removed factors, so it is the largest prime factor.

## 6. Detailed dry run

## Trace: N = 630

Start with `remaining = 630` and `largestPrimeFactor = 1`.

| Candidate | Repeated divisions | Remaining after removal | Largest factor recorded |
|---:|---|---:|---:|
| 2 | 630 / 2 = 315 | 315 | 2 |
| 3 | 315 / 3 = 105; 105 / 3 = 35 | 35 | 3 |
| 4 | Does not divide 35 | 35 | 3 |
| 5 | 35 / 5 = 7 | 7 | 5 |

The loop ends because candidate 6 is greater than 7 / 6 using integer division. The leftover 7 is prime and is larger than 5, so it replaces the answer. The program prints `7`.

## Trace: N = 72

- Remove 2 repeatedly: 72 → 36 → 18 → 9. Record 2.
- Candidate 3 divides 9 repeatedly: 9 → 3 → 1. Record 3.
- No leftover greater than one remains.
- Print `3`.

## Trace: N = 97

No candidate divisor is found before the square-root boundary. The leftover remains 97, which is prime. It is assigned to `largestPrimeFactor` and printed.

## Trace: N = 2147483646

The algorithm removes 2 first, leaving 1073741823. It then strips smaller prime factors from the remainder. The final remaining prime factor is the largest one; the complete result is verified by the program's test case.


## 7. Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int remaining = scanner.nextInt();

        int largestPrimeFactor = 1;
        int candidate = 2;

        while (candidate <= remaining / candidate) {
            while (remaining % candidate == 0) {
                largestPrimeFactor = candidate;
                remaining /= candidate;
            }
            candidate++;
        }

        if (remaining > 1) {
            largestPrimeFactor = remaining;
        }

        System.out.println(largestPrimeFactor);
    }
}
```

## 8. Common mistakes

- The question asks for the largest prime factor, not the largest factor or largest divisor.
- Do not assume the largest prime factor is the square root or the last divisor of the original input without removing repeated factors correctly.
- Divide repeatedly by a discovered candidate before moving to the next candidate.
- The remaining value greater than 1 at loop termination is prime and larger than all previously removed prime factors.
- Initialize the answer carefully. Since N ≥ 2, at least one prime factor exists; initializing to 1 is safe.
- Use `candidate <= remaining / candidate` to avoid multiplication overflow.
- Do not store the factorization; a single variable is sufficient to retain the largest prime factor.
- For a prime input, the loop finds no divisor and the leftover is the input itself.

## 9. Complexity

Time: O(√N) worst case using trial division. Space: O(1) auxiliary space. The algorithm stores only the current remainder, candidate, and largest factor.

## 10. Transferable lessons

1. Store only the information the output requires.
2. Ordered discovery can turn a maximum-tracking problem into a one-variable update.
3. Remove repeated occurrences before advancing to the next candidate.
4. Prove the status of the leftover instead of assuming it is prime.
5. Use the same mathematical reduction for a full factorization and for a summary such as the largest factor.
