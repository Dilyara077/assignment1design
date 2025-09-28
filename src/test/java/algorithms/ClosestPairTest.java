package algorithms;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class ClosestPairTest {

    @Test
    void tinySetKnownAnswer() {
        ClosestPair.Point[] pts = {
                new ClosestPair.Point(0,0),
                new ClosestPair.Point(3,4),
                new ClosestPair.Point(1,1)
        };
        double d = ClosestPair.closestPair(pts);
        assertEquals(Math.sqrt(2), d, 1e-6);
    }

    @Test
    void matchesBruteForceOnSmallRandom() {
        Random r = new Random(123);
        for (int t = 0; t < 20; t++) {
            int n = 50;
            ClosestPair.Point[] pts = new ClosestPair.Point[n];
            for (int i = 0; i < n; i++) {
                pts[i] = new ClosestPair.Point(r.nextDouble()*100, r.nextDouble()*100);
            }
            double fast = ClosestPair.closestPair(pts.clone());
            double slow = bruteForce(pts);
            assertEquals(slow, fast, 1e-6);
        }
    }

    // O(n^2) проверка для малых n
    private static double bruteForce(ClosestPair.Point[] pts) {
        double best = Double.POSITIVE_INFINITY;
        for (int i = 0; i < pts.length; i++) {
            for (int j = i+1; j < pts.length; j++) {
                double dx = pts[i].x - pts[j].x, dy = pts[i].y - pts[j].y;
                double d = Math.hypot(dx, dy);
                if (d < best) best = d;
            }
        }
        return best;
    }
}
