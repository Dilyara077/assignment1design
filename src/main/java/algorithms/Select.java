package algorithms;

import java.util.Arrays;

public class Select {

    // ---------- METRICS ----------
    public static class Stats {
        public long comparisons = 0;   // количество сравнений
        public int maxDepth = 0;       // максимальная глубина рекурсии
    }
    public static final Stats stats = new Stats();
    private static int currentDepth = 0;

    private static void resetStats() {
        stats.comparisons = 0;
        stats.maxDepth = 0;
        currentDepth = 0;
    }
    // -----------------------------

    // k — 0-based индекс (0 = минимальный элемент)
    public static int select(int[] a, int k) {
        resetStats();
        if (k < 0 || k >= a.length) throw new IllegalArgumentException("k out of range");
        return select(a, 0, a.length - 1, k);
    }

    private static int select(int[] a, int lo, int hi, int k) {
        currentDepth++;
        if (currentDepth > stats.maxDepth) stats.maxDepth = currentDepth;

        if (lo == hi) {
            currentDepth--;
            return a[lo];
        }

        int pivot = medianOfMedians(a, lo, hi);
        int pivotIndex = partition(a, lo, hi, pivot);

        if (k == pivotIndex) {
            currentDepth--;
            return a[pivotIndex];
        } else if (k < pivotIndex) {
            int res = select(a, lo, pivotIndex - 1, k);
            currentDepth--;
            return res;
        } else {
            int res = select(a, pivotIndex + 1, hi, k);
            currentDepth--;
            return res;
        }
    }

    private static int partition(int[] a, int lo, int hi, int pivotValue) {
        int pivotIndex = -1;
        for (int i = lo; i <= hi; i++) {
            stats.comparisons++;
            if (a[i] == pivotValue) {
                pivotIndex = i;
                break;
            }
        }
        swap(a, pivotIndex, hi);

        int storeIndex = lo;
        for (int i = lo; i < hi; i++) {
            stats.comparisons++;
            if (a[i] < pivotValue) {
                swap(a, storeIndex, i);
                storeIndex++;
            }
        }
        swap(a, storeIndex, hi);
        return storeIndex;
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    private static int medianOfMedians(int[] a, int lo, int hi) {
        int n = hi - lo + 1;
        if (n <= 5) {
            Arrays.sort(a, lo, hi + 1);
            return a[lo + n / 2];
        }

        int numMedians = (n + 4) / 5;
        int[] medians = new int[numMedians];
        for (int i = 0; i < numMedians; i++) {
            int subLo = lo + i * 5;
            int subHi = Math.min(subLo + 4, hi);
            Arrays.sort(a, subLo, subHi + 1);
            medians[i] = a[subLo + (subHi - subLo) / 2];
        }
        return medianOfMedians(medians, 0, numMedians - 1);
    }
}
