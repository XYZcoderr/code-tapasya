# Explanation — The Royal Eligibility Gate

## 1. Understand the Interval Before Writing Code

The committee permits every integer from the lower limit to the upper limit, including both endpoints.

Suppose:

```text
lowerLimit = 20
upperLimit = 60
```

The permitted interval looks like this:

```text
BELOW RANGE        PERMITTED INTERVAL          ABOVE RANGE
------------[===========================]------------
            20                          60
```

The values `20` and `60` are valid. Values such as `19` and `61` are not.

This is what **inclusive interval** means.

## 2. Translate the Rules into Mathematics

Let `x` represent the registration number, `L` the lower limit, and `U` the upper limit.

The three cases are:

| Case | Mathematical condition | Output |
|---|---|---|
| Below the interval | `x < L` | `BELOW_RANGE` |
| Inside the interval | `L <= x && x <= U` | `ELIGIBLE` |
| Above the interval | `x > U` | `ABOVE_RANGE` |

The important detail is that eligibility uses `>=` and `<=`, not strict comparisons.

## 3. Why Are the Endpoints Included?

Consider the lower limit:

```text
x = 20
L = 20
U = 60
```

If we use:

```java
x > L
```

the result is false. That would reject a value the committee explicitly permits.

Instead:

```java
x >= L
```

includes equality.

The same reasoning applies to the upper limit:

```java
x <= U
```

includes a registration number equal to the upper limit.

### Comparison Operator Cheat Sheet

| Operator | Meaning | Does it include equality? |
|---|---|---|
| `<` | Strictly smaller than | No |
| `<=` | Smaller than or equal to | Yes |
| `>` | Strictly greater than | No |
| `>=` | Greater than or equal to | Yes |
| `==` | Exactly equal to | Equality only |

A single missing equality case can cause a boundary bug.

## 4. Why Does the Solution Check Below and Above First?

```java
if (registrationNumber < lowerLimit) {
    System.out.println("BELOW_RANGE");
} else if (registrationNumber > upperLimit) {
    System.out.println("ABOVE_RANGE");
} else {
    System.out.println("ELIGIBLE");
}
```

Think of the logic as eliminating impossible regions:

1. Is the value smaller than the first permitted value? Then it is below.
2. If not, is it greater than the last permitted value? Then it is above.
3. If neither is true, it must be between the limits, including equality.

The final `else` is not a guess. It follows logically from the two failed conditions and the valid-interval constraint.

## 5. Why Must We Know That the Lower Limit Is Not Greater Than the Upper Limit?

The problem guarantees:

```text
lowerLimit <= upperLimit
```

This ensures the interval is valid.

For example:

```text
lowerLimit = 20
upperLimit = 60
```

There are values that can belong to the interval.

But consider:

```text
lowerLimit = 60
upperLimit = 20
```

The limits are reversed. The problem would need an additional rule to explain whether such an interval is invalid, should be swapped, or should be treated as empty.

Rather than silently inventing that behavior, the statement guarantees a valid interval.

## 6. Common Incorrect Approaches

### Mistake 1: Excluding the lower endpoint

```java
registrationNumber > lowerLimit
```

This rejects a registration number exactly equal to the lower limit.

### Mistake 2: Excluding the upper endpoint

```java
registrationNumber < upperLimit
```

This rejects a registration number exactly equal to the upper limit.

### Mistake 3: Using an incorrect inside condition

```java
registrationNumber >= lowerLimit || registrationNumber <= upperLimit
```

This uses `||` (OR) where both conditions must be true.

For example, with limits `20` and `60`, the value `10` satisfies `10 <= 60`, so the OR expression incorrectly considers it eligible.

The correct inclusive condition is:

```java
registrationNumber >= lowerLimit && registrationNumber <= upperLimit
```

Both comparisons must hold.

### Mistake 4: Ignoring the interval guarantee

If the limits were not guaranteed to be ordered, the program would need to define what to do with reversed limits. Always read constraints as part of the specification.

## 7. Where Does This Reasoning Appear in Real Systems?

Inclusive ranges are common in software:

- **Exam eligibility:** a score from the minimum passing score through the maximum allowed score.
- **Ticket validation:** a seat or ticket number within an allocated block.
- **Date filters:** records from a start date through an end date, when both dates are included.
- **Discount rules:** purchases whose amount falls within a permitted price band.
- **Access control:** identifiers permitted within a configured range.

The same boundary reasoning applies even when the values are dates, prices, or identifiers rather than integers.

## 8. The Engineering Lesson

Whenever a specification says *from A to B*, do not assume whether the endpoints are included.

Ask:

1. Is the lower endpoint included?
2. Is the upper endpoint included?
3. What happens exactly at each endpoint?
4. Are the limits guaranteed to be ordered?
5. Do the conditions cover values below, inside, and above the interval?

This is how a small comparison problem becomes a lesson in precise requirement interpretation.
