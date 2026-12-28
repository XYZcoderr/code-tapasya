# Detailed Dry Run — Deep-Sea Beacon

## Input

```text
3 2 3
1 2
```

## Step 1: Read the input

- Required length: `3`.
- Number of permitted digits: `2`.
- Divisor: `3`.
- Permitted digits: `1` and `2`.

## Step 2: Build the lookup table

| Digit | Allowed? |
|---:|---|
| 0 | false |
| 1 | true |
| 2 | true |
| 3 | false |
| 4 | false |
| 5 | false |
| 6 | false |
| 7 | false |
| 8 | false |
| 9 | false |

## Step 3: Determine the candidate range

For three-digit numbers:

- Start: `100`.
- End: `999`.

The algorithm visits each candidate in this interval.

## Step 4: Inspect the valid digit candidates

Most candidates are rejected because they contain a digit outside `{1, 2}`.

The eight candidates that pass digit validation are:

`111, 112, 121, 122, 211, 212, 221, 222`.

Now apply divisibility.

| Candidate | Digit validation | `candidate % 3` | Count action |
|---:|---|---:|---|
| 111 | Pass | 0 | Increment to 1 |
| 112 | Pass | 1 | No change |
| 121 | Pass | 1 | No change |
| 122 | Pass | 2 | No change |
| 211 | Pass | 1 | No change |
| 212 | Pass | 2 | No change |
| 221 | Pass | 2 | No change |
| 222 | Pass | 0 | Increment to 2 |

## Step 5: Final count

The counter is `2`.

Output:

```text
2
```

## Special dry run: zero is included

Input:

```text
1 2 7
0 7
```

Candidate range: `0` through `9`.

- Candidate `0`: digit zero is allowed. `0 % 7 = 0`. Count becomes 1.
- Candidates `1` through `6`: digit not allowed.
- Candidate `7`: digit seven is allowed. `7 % 7 = 0`. Count becomes 2.
- Candidates `8` and `9`: digit not allowed.

Output:

```text
2
```

## Special dry run: leading zero is rejected by the range

Input:

```text
2 1 3
0
```

The candidate range is `10` through `99`.

The only two-digit sequence made from the permitted digit is `00`, but its numeric value is zero and it is not a two-digit integer. Since the loop does not examine padded strings, no candidate is valid.

Output:

```text
0
```

## Dry-run checklist

- [x] Every candidate has the required number of digits.
- [x] Every digit is checked against the allowed set.
- [x] Divisibility is checked only after digit validation succeeds.
- [x] The count increments once per valid candidate.
- [x] Zero is handled according to the one-digit rule.
- [x] Only the count is stored.
