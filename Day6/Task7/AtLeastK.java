
public class AtLeastK {
    public static void main(String[] args) {
        int[] arr = {1, 2, -1, 3, 4};
        int k = 2;

        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int maxSum = sum;
        int currentSum = sum;

        for (int i = k; i < arr.length; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);

            sum += arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, sum);
        }

        System.out.println("Maximum Sum = " + maxSum);
    }
}
