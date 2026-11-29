# Deep Explanation — Skyport Baggage Routing

## 1. A decision tree is a routing model

A decision tree connects questions to later questions or final outcomes. Its root is the first check, internal nodes are additional checks, branches represent answers, and leaves are final routes.

## 2. Draw the tree

```text
Scan successful?
├── No -> MANUAL_INSPECTION
└── Yes -> Oversized?
    ├── Yes -> SPECIAL_BELT
    └── No -> International?
        ├── Yes -> CUSTOMS_BELT
        └── No (DOMESTIC) -> Fragile?
            ├── Yes -> CARE_HANDLING_BELT
            └── No  -> STANDARD_BELT
```

## 3. Priority conflict

For `1 1 DOMESTIC 1`, oversized, domestic, and fragile are all true. The first applicable rule after scan success is oversized, so the output is `SPECIAL_BELT`. The program must not print a second route.

## 4. Branch scope

For `1 0 INTERNATIONAL 1`, the bag is fragile, but the international branch is selected before the domestic fragile check. The output is customs. The fragile question is not globally relevant; it belongs only inside the domestic branch.

## 5. A repeatable translation method

1. Find priority words such as first, otherwise, only when, and before.
2. Number the rules in their required order.
3. Draw the root and each branch.
4. Put each final route at a leaf.
5. Translate each question to an `if`.
6. Use `else if` for ordered alternatives and nested `if` for branch-specific questions.
7. Test combinations where more than one property is true.

## 6. Common mistakes

- Checking fragile before destination can misroute international fragile bags.
- Checking oversized before scan status violates the stated priority.
- Independent `if` statements can print multiple routes.
- Treating arbitrary destination text as domestic is unsafe unless the input contract guarantees only the two stated values.
- Testing only one example per output can miss priority errors; test overlapping properties too.

## 7. Real systems

Message queues, payment gateways, support triage, content delivery, and continuous-integration test selection use decision trees to route work. A system may reject invalid input first, then apply restrictions, then select a processing path.

## 8. Transferable lesson

A decision tree captures policy, not merely syntax. Priority determines which branch wins; nesting determines when a condition is relevant; leaves define allowed outcomes; tests verify all paths and conflicts.

## Prerequisites and next mastery

Prerequisites: variables, comparisons, Boolean logic, `if-else`, nested conditionals, and `Scanner`. Next: branch coverage, repeated outcomes on different paths, simplifying decision trees safely, and modelling larger workflows.
