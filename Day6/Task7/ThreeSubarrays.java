
public class ThreeSubarrays {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 2, 6, 7, 5, 1};
        int k = 2;

        int n = arr.length;
        int m = n - k + 1;

        int[] window = new int[m];

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        window[0] = sum;

        for (int i = k; i < n; i++) {
            sum = sum - arr[i - k] + arr[i];
            window[i - k + 1] = sum;
        }

        int[] left = new int[m];
        int[] right = new int[m];

        int best = 0;

        for (int i = 0; i < m; i++) {
            if (window[i] > window[best]) {
                best = i;
            }
            left[i] = best;
        }

        best = m - 1;

        for (int i = m - 1; i >= 0; i--) {
            if (window[i] >= window[best]) {
                best = i;
            }
            right[i] = best;
        }

        int maxSum = Integer.MIN_VALUE;

        for (int i = k; i < m - k; i++) {

            int first = left[i - k];
            int third = right[i + k];

            int total = window[first] + window[i] + window[third];

            maxSum = Math.max(maxSum, total);
        }

        System.out.println("Maximum Sum = " + maxSum);
    }
}
