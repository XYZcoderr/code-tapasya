# Deep Explanation — Monsoon Relay: The Three-Beacon Alignment

## 1. Where this problem fits

This problem belongs to **Phase 4: Enumeration**, specifically **triple enumeration**.

Day 31 introduced a scan over individual candidates. Day 32 introduced pairs. Day 33 adds a third choice.

The new skill is understanding how the candidate space changes when a solution consists of three positions rather than one or two.

Prerequisites include:

- Arrays and zero-based indexing.
- Conditions and equality checks.
- Single and nested loops.
- Pair enumeration and the rule `i < j`.
- Integer arithmetic and overflow awareness.

## 2. Real-world intuition: choosing three distinct relay beacons

Imagine a technician standing in front of a numbered list of beacons.

The technician chooses one beacon as the first member of a configuration. Then chooses a later beacon as the second member. Finally, chooses a still-later beacon as the third member.

After testing all third choices for a fixed first and second beacon, the technician moves to the next second beacon. Once all second choices are exhausted, the technician moves to the next first beacon.

The process is systematic. It neither repeats a configuration in a different order nor allows the same physical beacon to occupy two roles.

That is the meaning of three nested loops.

## 3. Define the candidate precisely

A candidate is not just three numbers. It is a triple of array positions:

\[
(i,j,k)
\]

The required conditions are:

\[
0 \le i < j < k < N
\]

and:

\[
strength[i]+strength[j]+strength[k]=T
\]

The strict inequalities matter.

- `i < j` ensures the second position differs from the first.
- `j < k` ensures the third differs from the second.
- Together they also guarantee `i < k`.

The increasing order gives each unordered selection one canonical representation.

For example, selecting positions `1`, `3`, and `5` is represented only as `(1, 3, 5)`, never as `(5, 1, 3)` or `(3, 5, 1)`.

## 4. Why three nested loops are required

The algorithm has three independent choices:

1. Choose the first position.
2. Choose a later second position.
3. Choose a later third position.

The loops mirror those choices directly.

```java
for (int i = 0; i < n - 2; i++) {
    for (int j = i + 1; j < n - 1; j++) {
        for (int k = j + 1; k < n; k++) {
            // inspect one triple
        }
    }
}
```

This is not arbitrary nesting. Each loop owns one coordinate of the candidate triple.

## 5. Visualize the search space for five positions

For positions `0, 1, 2, 3, 4`, the algorithm generates:

- Starting with `i = 0`:
  - `(0,1,2)`, `(0,1,3)`, `(0,1,4)`
  - `(0,2,3)`, `(0,2,4)`
  - `(0,3,4)`
- Starting with `i = 1`:
  - `(1,2,3)`, `(1,2,4)`
  - `(1,3,4)`
- Starting with `i = 2`:
  - `(2,3,4)`

There are ten triples.

The count is:

\[
\binom{5}{3}=\frac{5 \times 4 \times 3}{6}=10
\]

The loops generate exactly these ten combinations.

## 6. Why the inner loop starts at `j + 1`

Suppose `i = 1` and `j = 3`.

The third position must be greater than `3`. It can be `4`, `5`, and so on, but it cannot be `1`, `2`, or `3`.

Starting `k` at `j + 1` enforces that rule without an additional conditional statement.

A good loop boundary removes invalid candidates before they are generated.

## 7. Detailed dry run

Input:

```text
7 12
2 4 6 1 5 7 3
```

Array positions:

| Index | Strength |
|---:|---:|
| 0 | 2 |
| 1 | 4 |
| 2 | 6 |
| 3 | 1 |
| 4 | 5 |
| 5 | 7 |
| 6 | 3 |

Target: `12`.

The first few checks:

| `i` | `j` | `k` | Values | Sum | Decision |
|---:|---:|---:|---|---:|---|
| 0 | 1 | 2 | 2, 4, 6 | 12 | Print |
| 0 | 1 | 3 | 2, 4, 1 | 7 | Ignore |
| 0 | 1 | 4 | 2, 4, 5 | 11 | Ignore |
| 0 | 1 | 5 | 2, 4, 7 | 13 | Ignore |
| 0 | 1 | 6 | 2, 4, 3 | 9 | Ignore |
| 0 | 2 | 3 | 2, 6, 1 | 9 | Ignore |
| 0 | 2 | 4 | 2, 6, 5 | 13 | Ignore |
| 0 | 2 | 5 | 2, 6, 7 | 15 | Ignore |
| 0 | 2 | 6 | 2, 6, 3 | 11 | Ignore |

The remaining valid combinations are:

- `(1, 3, 5)`: `4 + 1 + 7 = 12`.
- `(2, 3, 4)`: `6 + 1 + 5 = 12`.

Final output:

```text
0 1 2
1 3 5
2 3 4
```

## 8. Why duplicate values must not be skipped here

Consider five beacons, all with strength `3`, and target `9`.

Every selection of three distinct positions is valid.

There are:

\[
\binom{5}{3}=10
\]

valid triples.

If the algorithm skipped repeated values, it might incorrectly report no answer. The problem asks for index triples, so equal values at different positions remain different choices.

This is the same distinction introduced on Day 32:

- Index combinations preserve physical identity.
- Value combinations may collapse repeated values.

Always follow the output definition.

## 9. Why the search grows cubically

The number of triples among `N` distinct positions is:

\[
\binom{N}{3}=\frac{N(N-1)(N-2)}{6}
\]

For large `N`, this grows proportionally to `N³`.

For `N = 10`, there are `120` triples.

For `N = 100`, there are `161,700` triples.

For `N = 400`, there are `10,586,800` triples.

The exact count is lower than `N³`, but the asymptotic growth is cubic.

This is why a third nested loop is a meaningful increase in cost.

## 10. Common incorrect approaches

### Mistake 1: Start `j` at zero

That permits `j` to equal `i` and creates reordered duplicates.

### Mistake 2: Start `k` at zero

That permits reuse of earlier positions and repeats the same selection in different orders.

### Mistake 3: Use `k = j`

That allows the second and third positions to be the same.

### Mistake 4: Use `i <= n - 2` without checking the exact boundary

The outer loop must leave two later positions. `i < n - 2` is equivalent to `i <= n - 3`.

### Mistake 5: Stop after the first match

The task requires every valid triple.

### Mistake 6: Skip equal values

That is incorrect for an index-triple problem.

### Mistake 7: Sort the array

Sorting changes the original positions. The requested output refers to the original array indices.

### Mistake 8: Use `int` for the total

Three large integer values may overflow. Promote to `long` before addition.

## 11. When exhaustive triple enumeration is appropriate

Use this direct method when:

- Every valid triple must be reported.
- The input size is small or bounded.
- The original index identities matter.
- The implementation should provide a simple, trustworthy baseline.

For larger inputs, consider different methods. But do not optimize before understanding what counts as a candidate and what the output requires.

## 12. Transferable lessons

Triple enumeration appears in:

- Finding three transactions that jointly match a settlement amount.
- Checking three-way compatibility among configuration options.
- Generating small three-item test combinations.
- Finding triangles in a small collection of vertices.
- Exploring three-variable constraints.
- Validating three-component resource allocations.

The reusable approach is:

1. Define each candidate as a tuple of positions.
2. Choose a canonical order such as `i < j < k`.
3. Let loop boundaries enforce distinctness.
4. Evaluate the candidate predicate.
5. Count the candidate space before deciding whether exhaustive search is affordable.

## 13. What to learn next

- Three-sum with sorted arrays and two pointers.
- Unique value triples and duplicate suppression.
- Search bounds for sorted candidate spaces.
- Four-element enumeration and combinatorial growth.
- Backtracking for variable-size combinations.
