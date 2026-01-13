/*
Justin Synnott
I pledge my honor that I have abided by the Stevens Honor System
 */
import org.junit.jupiter.api.Test;
import countingsort.CountingSort;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class CountingSortTest {

    @Test
    void sort1(){
        int A[] = {2, 5, 3, 0, 2, 3, 0, 3};
        int AA[] = CountingSort.sort(A);
        int B[] = {0, 0, 2, 2, 3, 3, 3, 5};
        for(int i = 0; i < AA.length; i++)
            assertEquals(B[i], AA[i]);
    }

    @Test
    void sort2(){
        int A[] = {5, 4, 3, 2, 1};
        int AA[] = CountingSort.sort(A);
        int B[] = {1, 2, 3, 4, 5};
        for(int i = 0; i < AA.length; i++)
            assertEquals(B[i], AA[i]);
    }

    @Test
    void sort3(){
        int A[] = {55, 72, 38, 25, 61, 99, 25, 30, 47};
        int AA[] = CountingSort.sort(A);
        int B[] = {25, 25, 30, 38, 47, 55, 61, 72, 99};
        for(int i = 0; i < AA.length; i++)
            assertEquals(B[i], AA[i]);
    }

}
