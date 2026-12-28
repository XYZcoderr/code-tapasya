# Deep Explanation — Aurora Array: Calibration Pairs Without Echoes

## 1. Where this problem fits

This problem belongs to **Phase 4: Enumeration**, under nested enumeration.

It adds three important ideas to the basic pair search:

- Sorting to establish an order.
- Duplicate suppression to enumerate distinct value combinations.
- Search pruning to stop when later candidates cannot succeed.

The core search is still over pairs. The challenge is to define which pairs count as different answers.

## 2. The real-world analogy: a catalogue of recipes, not a list of purchases

Imagine an observatory owns several filters with the same calibration setting.

A physical inventory report might distinguish filter number 12 from filter number 19. But a calibration catalogue cares only about the two settings used together.

If the settings are `4` and `6`, choosing filter 12 with filter 19 and choosing filter 15 with filter 21 are physically different choices, but both represent the same calibration combination `(4, 6)`.

The reporting requirement is therefore about **unique value combinations**, not physical item identities.

That change in meaning changes how duplicates must be handled.

## 3. Two different meanings of a pair

Consider:

`[4, 4, 4]`, target `8`.

If the output asks for index pairs, the answers are:

`(0,1), (0,2), (1,2)`

If the output asks for distinct value pairs, the answer is:

`(4,4)`

The input is identical. The target is identical. The correct output differs because the meaning of “different answer” differs.

Before writing a pair algorithm, clarify:

- Are answers identified by positions?
- Are answers identified by values?
- Does order matter?
- Can the same element be used twice?

These questions define the search space.

## 4. Why sort first?

Sorting gives two benefits.

### Benefit A: Equal values become adjacent

Before sorting:

`[4, 1, 7, 4, 2, 4]`

After sorting:

`[1, 2, 4, 4, 4, 7]`

Now every repeated value can be recognized by comparing it with the previous value.

### Benefit B: Partner values are non-decreasing

For a fixed first value, increasing `j` never decreases the partner value.

This makes the sum monotonic:

\[
values[i] + values[j]
\]

never decreases as `j` increases.

If the sum becomes greater than the target, later positions cannot produce a match. That is why `break` is safe.

Sorting is not merely a formatting step. It creates structure that the algorithm can exploit.

## 5. The outer duplicate rule

The outer loop chooses the first value.

Suppose the sorted array is:

`[1, 2, 4, 4, 4, 7]`

The outer loop should start searches for:

`1`, `2`, `4`, and `7`

It should not start three separate searches for `4`.

The condition:

```java
if (i > 0 && values[i] == values[i - 1]) {
    continue;
}
```

keeps only the first occurrence of each distinct value as an outer-loop anchor.

Why is it safe? Because every later copy has the same value. Starting from that later copy cannot create a new value combination that the first copy could not represent.

## 6. The inner duplicate rule

For a selected first value, the inner loop chooses the partner.

Suppose the first value is `1` and the sorted array is:

`[1, 2, 4, 4, 4, 7]`

The partner value `4` appears three times. Only the first eligible occurrence should be considered for the value-pair catalogue.

The condition:

```java
if (j > i + 1 && values[j] == values[j - 1]) {
    continue;
}
```

skips later copies of the same partner value.

The `j > i + 1` guard matters. The first partner position for the current `i` must not be skipped simply because it happens to equal the first value.

## 7. Why `(4, 4)` is not the same as using one `4` twice

The problem requires two physical filters.

The loops enforce this by requiring `j > i`.

For the sorted array:

`[4, 4]`

the outer loop can choose index `0`, and the inner loop can choose index `1`. The pair is valid.

For:

`[4]`

there is no index after `0`. The inner loop never executes, so the algorithm does not invent a second filter.

This is an example of encoding a resource-availability rule through the search-space boundaries.

## 8. Why the early break works

Fix `i = 1`, where `values[i] = 2`.

Suppose the sorted partner values are:

`4, 5, 7, 9`

and the target is `8`.

The sums are:

`6, 7, 9, 11`

Once the sum becomes `9`, it is too large. Every later partner is at least `7`, so every later sum is at least `9`.

No later partner can produce `8`.

This reasoning depends on sorted order. Without sorting, a later value could be smaller, and the break would be incorrect.

## 9. Detailed dry run

Input:

```text
8 10
2 8 4 6 4 6 5 5
```

After sorting:

`[2, 4, 4, 5, 5, 6, 6, 8]`

Target:

`10`

### Outer index `i = 0`, first value `2`

- `j = 1`, value `4`: sum `6`.
- `j = 2`, value `4`: duplicate partner, skip.
- `j = 3`, value `5`: sum `7`.
- `j = 4`, value `5`: duplicate partner, skip.
- `j = 5`, value `6`: sum `8`.
- `j = 6`, value `6`: duplicate partner, skip.
- `j = 7`, value `8`: sum `10`; print `(2, 8)`.

### Outer index `i = 1`, first value `4`

- `j = 2`, value `4`: sum `8`.
- `j = 3`, value `5`: sum `9`.
- `j = 4`, value `5`: duplicate partner, skip.
- `j = 5`, value `6`: sum `10`; print `(4, 6)`.
- `j = 6`, value `6`: duplicate partner, skip.
- `j = 7`, value `8`: sum `12`; break.

### Outer index `i = 2`

`values[2]` is `4`, equal to the previous value. Skip this outer iteration.

### Outer index `i = 3`, first value `5`

- `j = 4`, value `5`: sum `10`; print `(5, 5)`.
- `j = 5`, value `6`: sum `11`; break.

### Remaining outer indices

- Index `4` is another `5`; skip.
- Index `5` is `6`; its later partners produce sums greater than `10`, so the inner loop breaks.
- Index `6` is another `6`; skip.
- Index `7` has no later partner.

Output:

```text
2 8
4 6
5 5
```

## 10. Complexity and search-space analysis

Sorting takes `O(N log N)`.

The nested loops still have a worst-case upper bound of:

\[
\frac{N(N-1)}{2}
\]

candidate pairs.

Duplicate suppression can reduce the number of actual sum calculations when many values repeat. Early breaking can reduce work further for some inputs. But neither improvement changes the worst-case time complexity:

\[
O(N^2)
\]

The lesson is important: an optimization can improve many practical inputs without changing the worst-case complexity class.

## 11. Common incorrect approaches

### Mistake 1: Use the first problem's output definition

Printing index pairs would produce multiple copies of a value combination. This problem explicitly wants unique value pairs.

### Mistake 2: Skip duplicates before sorting

Equal values may be far apart in the original array. Sorting first makes duplicates adjacent and easy to identify.

### Mistake 3: Skip every repeated value in the inner loop without a boundary guard

The first eligible partner occurrence must be considered. The guard `j > i + 1` protects it.

### Mistake 4: Forget that equal values require two occurrences

A single `4` cannot form `(4, 4)` with itself.

### Mistake 5: Break when the sum is less than the target

A larger partner may still bring the sum up to the target. Only a sum greater than the target justifies breaking.

### Mistake 6: Use early break without sorting

Without sorted order, a later partner might be smaller. The monotonicity proof would no longer hold.

### Mistake 7: Claim the algorithm is `O(N log N)`

Sorting is `O(N log N)`, but the nested enumeration can still inspect quadratically many pairs.

## 12. Transferable lessons

This pattern is useful when:

- A reporting system wants distinct combinations rather than individual transactions.
- A catalogue must collapse equivalent configurations.
- A data-cleaning task needs unique value combinations.
- A search procedure can exploit sorted order to prune impossible candidates.
- A combinatorial generator needs one canonical representation for each unordered choice.

The general method is:

1. Clarify what makes two answers different.
2. Sort when ordering can expose duplicate structure.
3. Define a canonical ordering for each pair.
4. Skip repeated choices only when they cannot create a new answer.
5. Use monotonicity to justify early termination.
6. Keep the worst-case complexity separate from practical reductions.

## 13. What to learn next

- Two-pointer pair-sum search.
- Hash-based pair lookup.
- Three-sum with duplicate suppression.
- K-sum enumeration.
- Backtracking and pruning.
- Combinatorial search-space counting.
