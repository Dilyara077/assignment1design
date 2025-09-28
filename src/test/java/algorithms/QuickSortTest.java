package algorithms;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class QuickSortTest {

    @Test
    void sortsRandomArray() {
        int[] a = new Random().ints(1000, -1000, 1000).toArray();
        int[] b = a.clone();
        QuickSort.sort(a);
        Arrays.sort(b);
        assertArrayEquals(b, a);
    }

    @Test
    void handlesDuplicatesAndSorted() {
        int[] a = {5,5,5,5,5,5,5};
        int[] b = a.clone();
        QuickSort.sort(a);
        Arrays.sort(b);
        assertArrayEquals(b, a);

        int[] c = {1,2,3,4,5,6,7,8,9};
        int[] d = c.clone();
        QuickSort.sort(c);
        Arrays.sort(d);
        assertArrayEquals(d, c);
    }
}
