# Detailed Dry Run — Metro Code Foundry

## Input

```text
2 3
0 2 5
```

## Step 1: Read the input

- Required length: `L = 2`.
- Number of permitted digits: `M = 3`.
- Permitted digits: `0`, `2`, and `5`.

## Step 2: Build the lookup table

Initially every position is `false`.

After reading the permitted digits:

| Digit | `allowed[digit]` |
|---:|---|
| 0 | true |
| 1 | false |
| 2 | true |
| 3 | false |
| 4 | false |
| 5 | true |
| 6 | false |
| 7 | false |
| 8 | false |
| 9 | false |

## Step 3: Determine the candidate range

Because `L = 2`:

- Start: `10`.
- End: `99`.

The algorithm checks these candidates in increasing order.

## Step 4: Inspect representative candidates

### Candidate 10

- `10 % 10 = 0`: allowed.
- `10 / 10 = 1`.
- `1 % 10 = 1`: not allowed.

Reject `10`.

### Candidate 20

- `20 % 10 = 0`: allowed.
- Remaining value becomes `2`.
- `2 % 10 = 2`: allowed.
- Remaining value becomes `0`.

Every digit is allowed. Append `20`.

### Candidate 21

- `21 % 10 = 1`: not allowed.

Reject immediately. There is no need to inspect the remaining digit.

### Candidate 22

- Extract `2`: allowed.
- Extract `2`: allowed.

Append `22`.

### Candidate 25

- Extract `5`: allowed.
- Extract `2`: allowed.

Append `25`.

### Candidate 50

- Extract `0`: allowed.
- Extract `5`: allowed.

Append `50`.

### Candidate 52

- Extract `2`: allowed.
- Extract `5`: allowed.

Append `52`.

### Candidate 55

- Extract `5`: allowed.
- Extract `5`: allowed.

Append `55`.

## Step 5: Finish the candidate range

Every other two-digit number contains at least one digit outside `{0, 2, 5}` and is rejected.

## Final output

```text
20
22
25
50
52
55
```

## Special dry run: one-digit zero

Input:

```text
1 2
0 8
```

The candidate range is `0` through `9`.

- Candidate `0`: the `do-while` loop extracts digit `0`; it is allowed.
- Candidates `1` through `7`: rejected.
- Candidate `8`: accepted.
- Candidate `9`: rejected.

Output:

```text
0
8
```

## Special dry run: no valid multi-digit number

Input:

```text
3 1
0
```

The candidate range is `100` through `999`.

Every candidate contains at least one non-zero digit. The only permitted digit is zero. Therefore every candidate is rejected, and the program prints `-1`.

## Dry-run checklist

- [x] The candidate range contains exactly the required number of digits.
- [x] Each digit is checked against the lookup table.
- [x] Repeated permitted digits are accepted.
- [x] A forbidden digit rejects the candidate.
- [x] Zero is inspected correctly for the one-digit case.
- [x] Output order follows increasing candidate order.
