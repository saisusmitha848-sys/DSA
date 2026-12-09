
import java.util.*;

class ProductBrute {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4};
        int n = a.length;

        long result[] = new long[n];

        for (int i = 0; i < n; i++) {
            long product = 1;

            for (int j = 0; j < n; j++) {
                if (i != j) {
                    product *= a[j];
                }
            }

            result[i] = product;
        }

        System.out.println(Arrays.toString(result));
    }
}

//TC = O(N²)
//SC = O(1)
