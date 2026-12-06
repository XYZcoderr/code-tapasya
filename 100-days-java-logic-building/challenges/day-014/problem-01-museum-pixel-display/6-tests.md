# Test Cases — The Museum's Pixel Display

The tests below validate minimum input, ordinary inputs, and the maximum permitted input.

| Test | Input | Expected output |
|---|---|---|
| Minimum | `1` | One line containing `*` |
| Small odd | `3` | Three lines, each containing `***` |
| Small even | `4` | Four lines, each containing `****` |
| Larger | `7` | Seven lines, each containing seven asterisks |
| Maximum | `100` | One hundred lines, each containing one hundred asterisks |

## Exact Sample Checks

### Test 1

Input:
```text
1
```

Output:
```text
*
```

### Test 2

Input:
```text
2
```

Output:
```text
**
**
```

### Test 3

Input:
```text
5
```

Output:
```text
*****
*****
*****
*****
*****
```

## Validation Checklist

For every test:

- The number of output lines must equal `N`.
- The length of every output line must equal `N`.
- Every character in every line must be `*`.
- There must be no spaces or labels in the output.
- The program must not print additional diagnostic messages.

## Automated Test Oracle

A reliable checker can validate the output structurally:

1. Split the output into lines.
2. Confirm there are exactly `N` lines.
3. For each line, confirm its content is exactly `"*" repeated N times`.

This checks the full requirement rather than comparing only one visually inspected sample.
