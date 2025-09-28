# Assignment 1 – Design and Analysis of Algorithms

## 1. Architecture Notes
We implemented four algorithms: **MergeSort**, **QuickSort**, **Median-of-Medians Select**, and **Closest Pair of Points**.  
To measure their performance, we extended each implementation with counters for:
- **Comparisons** – number of element comparisons.
- **Allocations** – number of extra arrays created (e.g., in MergeSort).
- **Recursion depth** – tracked with a global counter for maximum stack depth.

This instrumentation allowed us to not only measure execution time but also analyze structural behavior of each algorithm.

---

## 2. Recurrence Analysis

- **MergeSort**  
  Recurrence: T(n) = 2T(n/2) + Θ(n).  
  By the Master Theorem, T(n) ∈ Θ(n log n).  
  MergeSort is stable, and allocations come from auxiliary arrays during merging.

- **QuickSort**  
  Recurrence: T(n) = T(k) + T(n−k−1) + Θ(n).  
  Average case: T(n) ∈ Θ(n log n); Worst case: Θ(n²).  
  Tail recursion optimization reduces depth. Random pivots yield good balance in practice.

- **Median-of-Medians Select**  
  Recurrence: T(n) = T(n/5) + T(7n/10) + Θ(n).  
  Using Akra–Bazzi, this gives T(n) ∈ Θ(n).  
  Although asymptotically linear, constant factors make it slower than QuickSort/ MergeSort for small n.

- **Closest Pair of Points**  
  Recurrence: T(n) = 2T(n/2) + Θ(n log n).  
  This solves to T(n) ∈ Θ(n log n).  
  The divide-and-conquer algorithm leverages presorting and strip-checking for efficiency.

---

## 3. Experimental Results

We tested on input sizes **n = 1000, 2000, 5000, 10000, 20000**.  
Below are the measured plots.

### Time vs n
![Time vs n](plots/time.png)

### Comparisons vs n
![Comparisons vs n](plots/comparisons.png)

### Depth vs n
![Depth vs n](plots/depth.png)

**Discussion of constant factors:**
- MergeSort is slowed by memory allocations but consistent.
- QuickSort benefits from cache locality, often outperforming MergeSort despite worse worst-case complexity.
- Select shows large constant factors and is slower in practice even with linear asymptotics.
- Closest Pair matches theory, though overhead of strip merging and recursion depth are visible.

---

## 4. Summary

- **Alignment with theory:** MergeSort, QuickSort, and Closest Pair exhibit expected Θ(n log n) growth; Select shows Θ(n) behavior.
- **Mismatch with practice:** QuickSort is faster than MergeSort due to cache and fewer allocations. Select, while linear in theory, is slowed by recursion overhead and pivoting constants.
- **Overall:** Experimental data supports theoretical recurrence analysis with constant-factor caveats.
