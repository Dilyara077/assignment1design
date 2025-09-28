package algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MergeSortTest {
    @Test
    void sortsArray() {
        int[] a = {5,3,8,1,2};
        MergeSort.sort(a);
        assertArrayEquals(new int[]{1,2,3,5,8}, a);
    }
}
