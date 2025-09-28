package algorithms;

public class MergeSort {
    private static final int CUTOFF = 16; // small-n cutoff

    // ---------- METRICS ----------
    public static class Stats {
        public long comparisons = 0;   // сколько раз сравнивали значения
        public long allocations = 0;   // сколько раз создавали вспомогательные массивы
        public int maxDepth = 0;       // максимальная глубина рекурсии
    }
    public static final Stats stats = new Stats();
    private static int currentDepth = 0;

    private static void resetStats() {
        stats.comparisons = 0;
        stats.allocations = 0;
        stats.maxDepth = 0;
        currentDepth = 0;
    }
    // -----------------------------

    public static void sort(int[] a) {
        resetStats();

        // один раз создаём буфер и считаем аллокацию
        int[] aux = new int[a.length];
        stats.allocations++; // одна аллокация на весь запуск
        if (a.length > 0) {
            sort(a, aux, 0, a.length - 1);
        }
    }

    private static void sort(int[] a, int[] aux, int lo, int hi) {
        // учёт глубины рекурсии
        currentDepth++;
        if (currentDepth > stats.maxDepth) stats.maxDepth = currentDepth;

        if (hi - lo <= CUTOFF) {
            insertionSort(a, lo, hi);
            currentDepth--;
            return;
        }
        int mid = lo + (hi - lo) / 2;
        sort(a, aux, lo, mid);
        sort(a, aux, mid + 1, hi);

        // оптимизация: если уже отсортировано, merge не нужен
        stats.comparisons++; // сравнение a[mid] <= a[mid+1]
        if (a[mid] <= a[mid + 1]) {
            currentDepth--;
            return;
        }

        merge(a, aux, lo, mid, hi);
        currentDepth--;
    }

    private static void merge(int[] a, int[] aux, int lo, int mid, int hi) {
        System.arraycopy(a, lo, aux, lo, hi - lo + 1);
        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) {
                a[k] = aux[j++];
            } else if (j > hi) {
                a[k] = aux[i++];
            } else {
                // одно ценное сравнение значений
                stats.comparisons++;
                if (aux[j] < aux[i]) {
                    a[k] = aux[j++];
                } else {
                    a[k] = aux[i++];
                }
            }
        }
    }

    private static void insertionSort(int[] a, int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;
            // считаем только сравнения значений a[j] > key (границу массива не считаем)
            while (j >= lo) {
                stats.comparisons++; // сравнение a[j] > key
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = key;
        }
    }
}
