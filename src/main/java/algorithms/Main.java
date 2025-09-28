package algorithms;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] sizes = {1000, 2000, 5000, 10000, 20000};

        System.out.println("Algorithm,n,Time(ms),Comparisons,Allocations,MaxDepth");

        for (int n : sizes) {
            int[] arr = new Random(42).ints(n, -1_000_000, 1_000_000).toArray();

            // --- MergeSort ---
            int[] a1 = arr.clone();
            long t1 = System.nanoTime();
            MergeSort.sort(a1);
            long t2 = System.nanoTime();
            System.out.println("MergeSort," + n + "," + (t2 - t1) / 1e6 + ","
                    + MergeSort.stats.comparisons + ","
                    + MergeSort.stats.allocations + ","
                    + MergeSort.stats.maxDepth);

            // --- QuickSort ---
            int[] a2 = arr.clone();
            long t3 = System.nanoTime();
            QuickSort.sort(a2);
            long t4 = System.nanoTime();
            System.out.println("QuickSort," + n + "," + (t4 - t3) / 1e6 + ","
                    + QuickSort.stats.comparisons + ",, "
                    + QuickSort.stats.maxDepth);

            // --- Select ---
            int[] a3 = arr.clone();
            int k = a3.length / 2;
            long t5 = System.nanoTime();
            int kth = Select.select(a3, k);
            long t6 = System.nanoTime();
            Arrays.sort(a3);
            if (kth != a3[k]) {
                System.err.println("Select gave wrong result for n=" + n);
            }
            System.out.println("Select," + n + "," + (t6 - t5) / 1e6 + ","
                    + Select.stats.comparisons + ",,"
                    + Select.stats.maxDepth);

            // --- ClosestPair ---
            ClosestPair.Point[] pts = new ClosestPair.Point[n];
            Random rnd = new Random(42);
            for (int i = 0; i < n; i++) {
                pts[i] = new ClosestPair.Point(rnd.nextDouble() * 10000, rnd.nextDouble() * 10000);
            }
            long t7 = System.nanoTime();
            double d = ClosestPair.closestPair(pts);
            long t8 = System.nanoTime();
            System.out.println("ClosestPair," + n + "," + (t8 - t7) / 1e6 + ","
                    + ClosestPair.stats.comparisons + ","
                    + ClosestPair.stats.allocations + ","
                    + ClosestPair.stats.maxDepth);
        }
    }
}
