package algorithms;

import java.util.*;

public class ClosestPair {

    public static class Point {
        public double x, y;
        public Point(double x, double y) { this.x = x; this.y = y; }
    }

    // ---------- METRICS ----------
    public static class Stats {
        public long comparisons = 0;   // сколько раз сравнивали расстояния
        public long allocations = 0;   // сколько раз создавали массивы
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

    public static double closestPair(Point[] points) {
        resetStats();
        Arrays.sort(points, Comparator.comparingDouble(p -> p.x));
        return Math.sqrt(closest(points, 0, points.length - 1));
    }

    private static double closest(Point[] pts, int lo, int hi) {
        currentDepth++;
        if (currentDepth > stats.maxDepth) stats.maxDepth = currentDepth;

        if (hi - lo <= 3) {
            double min = Double.POSITIVE_INFINITY;
            for (int i = lo; i <= hi; i++) {
                for (int j = i + 1; j <= hi; j++) {
                    stats.comparisons++;
                    min = Math.min(min, dist2(pts[i], pts[j]));
                }
            }
            Arrays.sort(pts, lo, hi + 1, Comparator.comparingDouble(p -> p.y));
            currentDepth--;
            return min;
        }

        int mid = (lo + hi) / 2;
        double midX = pts[mid].x;

        double d1 = closest(pts, lo, mid);
        double d2 = closest(pts, mid + 1, hi);
        double d = Math.min(d1, d2);

        // merge by y
        Point[] temp = new Point[hi - lo + 1];
        stats.allocations++; // новая аллокация
        int i = lo, j = mid + 1, k = 0;
        while (i <= mid && j <= hi) {
            if (pts[i].y < pts[j].y) temp[k++] = pts[i++];
            else temp[k++] = pts[j++];
        }
        while (i <= mid) temp[k++] = pts[i++];
        while (j <= hi) temp[k++] = pts[j++];
        System.arraycopy(temp, 0, pts, lo, k);

        // check strip
        List<Point> strip = new ArrayList<>();
        for (int t = lo; t <= hi; t++) {
            if (Math.abs(pts[t].x - midX) < Math.sqrt(d)) strip.add(pts[t]);
        }

        for (int p = 0; p < strip.size(); p++) {
            for (int q = p + 1; q < strip.size() &&
                    (strip.get(q).y - strip.get(p).y) < Math.sqrt(d); q++) {
                stats.comparisons++;
                d = Math.min(d, dist2(strip.get(p), strip.get(q)));
            }
        }

        currentDepth--;
        return d;
    }

    private static double dist2(Point a, Point b) {
        double dx = a.x - b.x, dy = a.y - b.y;
        return dx * dx + dy * dy;
    }
}
