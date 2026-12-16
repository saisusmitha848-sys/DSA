
import java.util.*;

public class ReplaceKNegatives {
    public static void main(String[] args) {
        int[] arr = {1, -2, 0, 3, -4, 5};
        int k = 2;

        int n = arr.length;
        int NEG = Integer.MIN_VALUE;

        int[] dp = new int[k + 1];
        Arrays.fill(dp, NEG);

        int maxSum = NEG;

        for (int i = 0; i < n; i++) {

            int[] next = new int[k + 1];
            Arrays.fill(next, NEG);

           
            next[0] = Math.max(arr[i],
                dp[0] == NEG ? NEG : dp[0] + arr[i]);

            for (int j = 1; j <= k; j++) {

               
                if (dp[j] != NEG) {
                    next[j] = dp[j] + arr[i];
                }

              
                if (arr[i] < 0) {
                    int replace = dp[j - 1];

                    if (j == 1) {
                        replace = Math.max(0, replace);
                    }

                    next[j] = Math.max(next[j], replace);
                }
            }

            dp = next;

            for (int j = 0; j <= k; j++) {
                maxSum = Math.max(maxSum, dp[j]);
            }
        }

        System.out.println("Maximum Sum = " + maxSum);
    }
}

