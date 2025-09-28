package algorithms;

import java.util.Random;

public class QuickSort {
    private static final Random rand = new Random();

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

    public static void sort(int[] a) {
        resetStats();
        if (a.length > 0) {
            quicksort(a, 0, a.length - 1);
        }
    }

    private static void quicksort(int[] a, int lo, int hi) {
        while (lo < hi) {
            currentDepth++;
            if (currentDepth > stats.maxDepth) stats.maxDepth = currentDepth;

            int pivotIndex = lo + rand.nextInt(hi - lo + 1);
            int pivot = a[pivotIndex];
            swap(a, pivotIndex, hi);

            int p = partition(a, lo, hi, pivot);

            // recurse on smaller side, iterate on larger
            if (p - lo < hi - p) {
                quicksort(a, lo, p - 1);
                lo = p + 1; // tail recursion elimination
            } else {
                quicksort(a, p + 1, hi);
                hi = p - 1;
            }
            currentDepth--;
        }
    }

    private static int partition(int[] a, int lo, int hi, int pivot) {
        int i = lo, j = hi - 1;
        while (i <= j) {
            while (i <= j) {
                stats.comparisons++;
                if (a[i] < pivot) i++;
                else break;
            }
            while (i <= j) {
                stats.comparisons++;
                if (a[j] > pivot) j--;
                else break;
            }
            if (i <= j) swap(a, i++, j--);
        }
        swap(a, i, hi);
        return i;
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
