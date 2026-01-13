/*
Justin Synnott
I pledge my honor that I have abided by the Stevens Honor System
 */
package countingsort;
import java.util.Arrays;

public class CountingSort {

    /**
     * The method performs a counting sort on the inputted array.
     * @param A: an integer array
     * @return: integerarray B (array A sorted)
     */
    public static int[] sort(int[] A){
        int k = 0;
        for(int i: A){
            if(i > k)
                k = i;
        }
        int[] C = new int[k+1];
        for(int j: A)
            C[j]++;
        for(int i = 1; i < C.length; i++)
            C[i] = C[i] + C[i-1];
        int[] B = new int[A.length];
        for(int j = A.length-1; j >= 0; j--){
            B[C[A[j]]-1] = A[j];
            C[A[j]] = C[A[j]] - 1;
        }
        return B;
    }

}
