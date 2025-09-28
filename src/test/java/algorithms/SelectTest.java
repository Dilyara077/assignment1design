package algorithms;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class SelectTest {

    @Test
    void findsKthOnSmallArray() {
        int[] a = {9, 1, 5, 3, 7};
        int[] b = a.clone();
        int k = 2; // 0-based: третий по порядку
        int kth = Select.select(a.clone(), k);
        Arrays.sort(b);
        assertEquals(b[k], kth);
    }

    @Test
    void manyRandomTrials() {
        Random rnd = new Random(42);
        for (int t = 0; t < 100; t++) {
            int n = 200;
            int[] a = rnd.ints(n, -1000, 1000).toArray();
            int[] b = a.clone();
            int k = rnd.nextInt(n);
            int kth = Select.select(a.clone(), k);
            Arrays.sort(b);
            assertEquals(b[k], kth);
        }
    }
}
