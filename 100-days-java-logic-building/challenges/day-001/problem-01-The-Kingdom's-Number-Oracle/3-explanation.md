# Explanation — Think in Categories Before Writing Conditions

## 1. Translate the Story into a Model

The story supplies one value: the treasury's net change.

Conceptually:

```text
netChange = money received - money spent
```

The problem has already calculated this value. We only need to interpret it.

| Mathematical relationship | Meaning in the story | Output |
|---|---|---|
| `netChange > 0` | More money came in than went out | `SURPLUS` |
| `netChange < 0` | More money went out than came in | `SHORTFALL` |
| `netChange == 0` | Money received and spent were equal | `BALANCED` |

The key observation is that the sign of the value contains all the information required.

## 2. Why Are There Exactly Three Cases?

Imagine every integer on a number line:

```text
        SHORTFALL             BALANCED              SURPLUS
  <--------------------|-------------------->
                       0
```

Every integer is either:

- Less than zero.
- Equal to zero.
- Greater than zero.

There is no fourth possibility, and no value can satisfy two of these relationships simultaneously.

This introduces two important ideas:

- **Mutually exclusive:** one input cannot belong to two cases at once.
- **Collectively exhaustive:** the cases cover every valid input.

These properties are useful when translating business rules into program decisions.

## 3. Why Use an `if-else` Chain?

An `if-else` chain expresses a choice in which one branch should execute.

```java
if (netChange > 0) {
    System.out.println("SURPLUS");
} else if (netChange < 0) {
    System.out.println("SHORTFALL");
} else {
    System.out.println("BALANCED");
}
```

Read it as three questions:

1. Is the value greater than zero?
2. If not, is it less than zero?
3. If neither is true, what remains?

The final branch represents zero by elimination. It does not need another condition.

## 4. Does the Order Matter?

For this particular problem, checking positive first is not required. This is also correct:

```java
if (netChange < 0) {
    System.out.println("SHORTFALL");
} else if (netChange > 0) {
    System.out.println("SURPLUS");
} else {
    System.out.println("BALANCED");
}
```

The important requirement is that all three cases are represented correctly. The order is flexible because the conditions do not overlap.

## 5. Common Incorrect Approaches

### Mistake 1: Treating zero as positive

```java
if (netChange >= 0) {
    System.out.println("SURPLUS");
} else {
    System.out.println("SHORTFALL");
}
```

This incorrectly reports zero as a surplus. The specification assigns zero its own meaning.

### Mistake 2: Forgetting the zero case

```java
if (netChange > 0) {
    System.out.println("SURPLUS");
} else {
    System.out.println("SHORTFALL");
}
```

This incorrectly reports zero as a shortfall.

### Mistake 3: Confusing net change with total balance

The input is not the total money in the treasury. It is the difference between money received and money spent during the period. The story deliberately defines this to prevent ambiguity.

## 6. Where Does This Reasoning Appear in Real Systems?

The same decision model appears in different domains:

- **Payment reconciliation:** excess paid, amount outstanding, or exactly settled.
- **Inventory adjustment:** stock increased, decreased, or remained unchanged.
- **Performance monitoring:** improvement, regression, or no change.
- **Account activity:** net credit, net debit, or no net movement.

The business vocabulary changes, but the mathematical classification stays the same.

## 7. The Engineering Lesson

Before choosing a Java statement, ask:

1. What does the input represent?
2. What possible categories exist?
3. Are the categories mutually exclusive?
4. Do they cover every valid input?
5. What happens at the boundaries?

This habit is more transferable than memorizing `if-else` syntax.
