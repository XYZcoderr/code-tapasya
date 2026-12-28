# Related Questions and Guided Extensions

## 1. Perimeter at most P

**Question:** Find every right-triangle triple whose perimeter does not exceed `P`.

**Learning objective:** Change an exact constraint into an upper-bound constraint.

## 2. Primitive frame designs only

**Question:** Return only triples whose greatest common divisor is one.

**Learning objective:** Connect primitive Pythagorean triples with greatest common divisor.

## 3. Count matching frames

**Question:** Print only the number of triples satisfying the hypotenuse and perimeter constraints.

**Learning objective:** Separate candidate validity from output aggregation.

## 4. Find the smallest hypotenuse

**Question:** Among all triples with exact perimeter `P`, find the triple with the smallest hypotenuse.

**Learning objective:** Maintain an optimum while enumerating.

## 5. Find all triples for a perimeter range

**Question:** Given minimum and maximum perimeter values, print every triple whose perimeter lies in that inclusive range.

**Learning objective:** Combine range constraints with mathematical predicates.

## 6. Optimize the search

**Question:** Use the fact that `a < b < c` is not required by the original problem, but `a <= b < c` is. Derive tighter upper bounds for `a` and `b` using `H` and `P`.

**Learning objective:** Derive safe pruning conditions from the problem constraints.

## Reflection prompts

1. Why are two independent equations needed?
2. What does exact perimeter mean in terms of the comparison operator?
3. Why is it unsafe to stop after finding the first frame?
4. How does the perimeter constraint reduce the set of accepted candidates?
5. What mathematical bounds could reduce the number of candidates examined?
