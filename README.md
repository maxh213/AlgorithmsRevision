# AlgorithmsRevision

Various sorting and searching algorithms I made to revise for my Algorithms, correctness and efficiency module at uni.

## Running

```
javac *.java
java Main
```

Each algorithm generates its own random data via `ArrayGenerator` (size = 100,000) and prints the number of steps it took.

## Results vs. expected

All runs use `n = 100,000`. "Steps" is the comparison count maintained by each algorithm (bubble/selection also count loop bookkeeping).

### Searches

| Algorithm | Expected | Measured | Notes |
|---|---|---|---|
| Linear (unsorted) | avg `n/2` = 50,000; worst `n` = 100,000 | 100,000 | Target wasn't present in this run → worst case. |
| Linear (sorted) | `target index + 1` | 69,296 | Target was 69,295, so 69,296 steps — exact. |
| Binary chop (found) | `⌊log₂ n⌋ + 1` ≈ 17 | 16 | ✓ |
| Binary chop (not found) | `⌊log₂ n⌋ + 1` ≈ 17 | 16 | Searches for −500; exits cleanly (previously looped forever in some boundary cases). |

### Sorts

| Algorithm | Expected (random data) | Measured | Notes |
|---|---|---|---|
| Merge sort | `n log₂ n` ≈ 1,660,964 | 1,668,928 | ✓ |
| Quick sort | ~`1.4 n log₂ n` ≈ 2,325,350 | 1,745,584 | Counts pivot-scan iterations, not pure compares — lower than the textbook figure. |
| Insertion sort | avg `n²/4` = 2,500,000,000 | 2,497,012,857 | ✓ |
| Selection sort | exactly `n(n−1)/2` = 4,999,950,000 | 4,999,950,000 | ✓ exact |
| Bubble sort | avg `~n²/2` ≈ 5,000,000,000 | 5,000,036,796 | `n(n−1)/2` + one extra per outer pass that didn't early-exit. |

A full run takes ~15–20s on a modern CPU; the three O(n²) sorts dominate.
