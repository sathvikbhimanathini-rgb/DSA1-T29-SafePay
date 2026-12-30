# Module 2 | Matching a flagged amount

Count the subsets of transfers that add up to a flagged amount. Each transaction can be used at most once. Equal amounts at different positions count as separate transfers. Amounts must be non-negative. The empty subset counts for a target of zero.

## Run from the repository root with JDK 11 or later

```powershell
javac --release 11 -d out m2-recursion/*.java
java -cp out Main
java -cp out Main test
java -cp out Main count 100 20 30 50 40 10 60
```

The default run prints just 5. The test command compares both versions on the example and eight edge cases. For a custom run, put the target after `count` and then list the transfer amounts in the same units. Use small inputs because both methods can take exponential time.

## Worked example

The input is [20, 30, 50, 40, 10, 60] in hundreds of rupees. The target of 100 represents Rs 10,000. These five subsets match.

| Selected transfers | Sum |
| --- | ---: |
| 20 + 30 + 50 | 100 |
| 20 + 30 + 40 + 10 | 100 |
| 30 + 10 + 60 | 100 |
| 50 + 40 + 10 | 100 |
| 40 + 60 | 100 |

## Recursion and correctness

Let F(i, r) count ways to make the remaining amount r from positions i through n - 1.

- At i = n, return 1 if r = 0 and 0 otherwise.
- Take transfer i or skip it. The recurrence is `F(i, r) = F(i + 1, r - amounts[i]) + F(i + 1, r)`.
- Every subset belongs to exactly one of these two groups, so adding the counts visits each valid subset once.

BruteForce explores both choices at every position. Backtracking first computes suffix[i], the sum of all transfers from i onward. If r is negative, future non-negative transfers cannot undo the excess. If r exceeds suffix[i], taking every remaining transfer still falls short. Both branches can safely stop with zero matches. When r is zero, later zero amounts can still be taken or skipped.

## Measurements

One call means one entry to the recursive search, including base cases and pruned calls. The separate O(n) suffix calculation is excluded from the call count.

| Method | Matches | Calls | Worst-case time | Extra space |
| --- | ---: | ---: | --- | --- |
| Brute force | 5 | 127 | O(2^n) | O(n) stack |
| Pruned backtracking | 5 | 93 | O(2^n) | O(n) stack and suffix sums |

Pruning saves 34 calls, about 27% on this example. When all amounts and the target are zero, neither bound cuts a branch. Sums and counts use long, with checked addition for counts.

## Sources

- KL University DSA-1 (26SC1203E), SafePay UPI Fraud Monitor, milestone 2 and [Week 4](https://y26btech.klef.in/slm/26SC1203E.html#/w/4/learn).
- OpenAI ChatGPT generated the Java implementation, tests and explanatory notes. The example and eight edge cases were run locally.
