# Project 2 — DeepSpace Numeric Intelligence Toolkit

A Java console application that inspects numeric telemetry readings using arithmetic digit processing. It counts digits, sums digits, reverses integers with overflow detection, checks palindromes, and repeatedly applies digit sums until a single digit remains.

Run:
```bash
javac -d out src/Main.java
java -cp out Main
```

The implementation uses arithmetic operations (`% 10`, `/ 10`), loops, conditions, and primitive variables. It does not convert numbers to strings to inspect digits.

Read the nine documents in `docs/` before studying the commented implementation.
