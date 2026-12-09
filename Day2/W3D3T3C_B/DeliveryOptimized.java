
import java.util.*;

class DeliveryOptimized {
    public static void main(String[] args) {
        int a[] = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;
        int n = a.length;

        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.removeFirst();
            }

            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) {
                dq.removeLast();
            }

            dq.addLast(i);

            if (i >= k - 1) {
                System.out.print(a[dq.peekFirst()] + " ");
            }
        }
    }
}

//TC = O(N)
//SC = O(1)

