
import java.util.*;

class ProductOptimized {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4};
        int n = a.length;

        long result[] = new long[n];
        long prefix = 1;

     
        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix *= a[i];
        }

        long suffix = 1;

      
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= a[i];
        }

        System.out.println(Arrays.toString(result));
    }
}

//TC = O(N)
//SC = O(1)
