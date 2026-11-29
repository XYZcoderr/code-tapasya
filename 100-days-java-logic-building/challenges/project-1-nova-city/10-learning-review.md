# 10. Learning Review and Transferable Lessons

## Phase 1 concept mapping
| Concept | Project application |
|---|---|
| Conditions | Selecting service outcomes |
| Multiple conditions | Combined business requirements |
| Divisibility | Maintenance cycles |
| Comparison logic | Severity, age, units, vehicle counts |
| Boolean reasoning | Flags, ranges, AND/OR |
| Boundary conditions | 50/51, 150/151, 100/101, 300/301, age 17/18 |
| Piecewise logic | Progressive electricity tariff |
| Classification | Congestion and visitor outcomes |
| Decision trees | Emergency, traffic, facility |
| Combined reasoning | Validation, precedence, fallback |

## Transfer to real systems
**Payment approval:** Is the request valid? Is the account active? Is the method allowed? Is the amount within a limit? Which rule wins?

**Shipping:** Is the address valid? Is the destination serviceable? Is the parcel oversized? Does it need special handling?

**Authorization:** Is identity valid? Is the account active? Does the user have permission? Is the resource restricted? Is additional approval needed?

The domain changes, but the reasoning structure is reusable.

## Common mistakes
1. Checking a broad rule before a specific higher-priority rule.
2. Classifying invalid values instead of rejecting them.
3. Leaving gaps between adjacent ranges.
4. Overlapping inclusive ranges unintentionally.
5. Applying the highest electricity rate to all units.
6. Using OR where all conditions are required, or AND where any invalid field is enough.

## What comes next: Phase 2
Phase 2 introduces loops and iterative logic. NovaCity can then process multiple emergencies, calculate bills for many households, repeat the menu until Exit, and process many traffic cycles.

Phase 1 decides correctly for one case. Phase 2 repeats the decision process for many cases.

## Reflection questions
1. Why validate before classification?
2. What does first matching branch mean?
3. Why can branch order change output?
4. What is the difference between `&&` and `||`?
5. Why is `%` useful for divisibility?
6. Why does progressive billing need piecewise formulas?
7. How can you prove congestion ranges cover every valid count?
8. Which tests expose missing boundaries?
9. Why is a fallback needed?
10. Which other decision system can use this pattern?

You have mastered the core objective when you can explain and defend the rules, not merely produce matching output.
