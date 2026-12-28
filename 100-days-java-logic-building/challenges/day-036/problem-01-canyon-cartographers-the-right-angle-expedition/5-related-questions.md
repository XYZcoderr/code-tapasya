# Related Questions and Guided Extensions

## 1. Print only primitive triples

**Question:** Print only triples whose greatest common divisor is one.

**Learning objective:** Connect Pythagorean triples with greatest common divisor and coprimality.

## 2. Count the triples

**Question:** Instead of printing triples, print only how many exist for the supplied hypotenuse limit.

**Learning objective:** Change output aggregation without changing the search space.

## 3. Find the triple with the smallest perimeter

**Question:** Among all triples with `c <= H`, find the one with the smallest perimeter. If there is a tie, choose the smaller hypotenuse.

**Learning objective:** Maintain a best-so-far candidate and implement tie-breaking.

## 4. Add a perimeter limit

**Question:** Print only triples whose perimeter is at most a supplied value `P`.

**Learning objective:** Combine geometric and arithmetic constraints.

## 5. Compare exhaustive search with Euclid's formula

**Question:** Generate primitive triples using Euclid's formula, then scale them to obtain non-primitive triples.

**Learning objective:** Replace broad enumeration with structured mathematical generation.

## 6. Find triples for a fixed hypotenuse

**Question:** Given `H`, print only triples whose hypotenuse is exactly `H`.

**Learning objective:** Restrict the candidate space using a direct constraint.

## Reflection prompts

1. Why is `a <= b` necessary?
2. Why must non-primitive triples be included?
3. What makes the loop search complete?
4. Why is the time complexity cubic?
5. Which mathematical property could reduce the search space without losing valid triples?
