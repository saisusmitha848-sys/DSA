
public class TwoNonOverlapping {
    public static void main(String[] args) {

        int[] arr = {1, 2, -1, 3, -2, 4};

        int n = arr.length;

        int[] left = new int[n];
        int[] right = new int[n];

        int currentSum = arr[0];
        left[0] = arr[0];

        for(int i = 1; i < n; i++){

            currentSum = Math.max(arr[i], currentSum + arr[i]);

            left[i] = Math.max(left[i - 1], currentSum);
        }

        currentSum = arr[n - 1];
        right[n - 1] = arr[n - 1];

        for(int i = n - 2; i >= 0; i--){

            currentSum = Math.max(arr[i], currentSum + arr[i]);

            right[i] = Math.max(right[i + 1], currentSum);
        }

        int maxSum = Integer.MIN_VALUE;

        for(int i = 0; i < n - 1; i++){

            int sum = left[i] + right[i + 1];

            maxSum = Math.max(maxSum, sum);
        }

        System.out.println("Maximum Two Subarray Sum = " + maxSum);
    }
}

