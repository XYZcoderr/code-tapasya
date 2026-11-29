# Deep Explanation — Moonbase Rover

## 1. What is a decision tree?

A decision tree is a model in which each question determines the next question or the final action. The first question is the root, intermediate questions are internal nodes, branches represent answers, and final actions are leaves.

## 2. Draw the tree first

```text
Battery < 20?
├── Yes -> RETURN_TO_BASE
└── No -> Terrain is STORM?
    ├── Yes -> SHELTER
    └── No -> Terrain is ROCKY?
        ├── Yes -> Sensor operational?
        │   ├── Yes -> PROCEED_SLOWLY
        │   └── No  -> SHELTER
        └── No (CLEAR) -> Battery >= 60?
            ├── Yes -> EXPLORE
            └── No  -> PROCEED_CAUTIOUSLY
```

## 3. Priority is part of the requirement

For `18 STORM 0`, both low battery and storm are true. The first rule wins, so the result is `RETURN_TO_BASE`. Reordering the checks changes program behavior. The order is not a coding preference; it is policy.

## 4. Why nesting matters

The sensor check is relevant only on rocky terrain. For `45 CLEAR 0`, the failed sensor must not cause shelter; the clear-terrain branch ignores it. A nested decision expresses that dependency: the child question is reached only after its parent branch is selected.

## 5. Convert prose to code

1. Identify the highest-priority rule and make it the root.
2. Separate the major alternatives.
3. Put branch-specific questions inside their parent branch.
4. Put one final action at every leaf.
5. Verify every valid input reaches exactly one leaf.
6. Translate each branch into `if`, `else if`, or `else`.

## 6. Common mistakes

- **Independent `if` statements:** Multiple true conditions can print multiple actions. Use an exclusive chain when exactly one outcome is required.
- **Global sensor check:** It incorrectly affects clear and storm terrain. Keep it inside the rocky branch.
- **Wrong boundary:** `B <= 20` is not the same as `B < 20`. Test 19 and 20.
- **Wrong exploration threshold:** “At least 60” means `B >= 60`; test 59 and 60.
- **Unnecessary final condition:** Since the input guarantees the three terrain values, after excluding storm and rocky, the remaining value is clear.

## 7. Real systems

Payment routing, access control, delivery allocation, incident response, and workflow orchestration all use ordered decisions. A payment system may first reject an invalid request, then check account restrictions, then select a processor. Priority and branch scope matter in each.

## 8. Transferable lens

Do not start by counting `if` statements. Ask: What is the first question? Which answers lead to more questions? Which conditions are relevant only in a particular branch? What are the leaves? Does every valid case reach exactly one leaf?

## Prerequisites and next mastery

Prerequisites: variables, comparisons, Boolean expressions, `if-else`, nested conditionals, and input with `Scanner`. Next: branch coverage, boundary-value testing, simplifying decision trees without changing behavior, and combining several trees into a workflow.
