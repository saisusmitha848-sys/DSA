
import java.util.*;

public class AtMostK {
    public static void main(String[] args) {
        int[] arr = {2, -1, 3, 4, -2};
        int k = 3;

        int[] prefix = new int[arr.length + 1];

        for (int i = 0; i < arr.length; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        Deque<Integer> dq = new LinkedList<>();
        int maxSum = Integer.MIN_VALUE;

        for (int i = 1; i <= arr.length; i++) {

            while (!dq.isEmpty() && dq.peekFirst() < i - k) {
                dq.removeFirst();
            }

            while (!dq.isEmpty() &&
                   prefix[dq.peekLast()] >= prefix[i - 1]) {
                dq.removeLast();
            }

            dq.addLast(i - 1);

            int sum = prefix[i] - prefix[dq.peekFirst()];
            maxSum = Math.max(maxSum, sum);
        }

        System.out.println("Maximum Sum = " + maxSum);
    }
}

