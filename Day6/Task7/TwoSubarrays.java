
public class TwoSubarrays {

    static int findMax(int[] arr, int L, int M) {
        int n = arr.length;

        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        int[] left = new int[n];
        int[] right = new int[n];

        int best = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (i >= L - 1) {
                int sum = prefix[i + 1] - prefix[i + 1 - L];
                best = Math.max(best, sum);
            }
            left[i] = best;
        }

        best = Integer.MIN_VALUE;

        for (int i = n - 1; i >= 0; i--) {
            if (i + M <= n) {
                int sum = prefix[i + M] - prefix[i];
                best = Math.max(best, sum);
            }
            right[i] = best;
        }

        int answer = Integer.MIN_VALUE;

        for (int i = L - 1; i < n - M; i++) {
            answer = Math.max(answer, left[i] + right[i + 1]);
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] arr = {0, 6, 5, 2, 2, 5, 1, 9, 4};

        int L = 1;
        int M = 2;

        int a = findMax(arr, L, M);
        int b = findMax(arr, M, L);

        System.out.println("Maximum Sum = " + Math.max(a, b));
    }
}

