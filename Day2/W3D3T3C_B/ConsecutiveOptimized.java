import java.util.*;
public class ConsecutiveOptimized {
    public static void main(String[] args) {
        int a[] = {100, 4, 200, 1, 3, 2, 5};

        HashSet<Integer> set = new HashSet<>();

        for (int x : a) {
            set.add(x);
        }

        int max = 0, start = 0;

        for (int x : set) {
            if (!set.contains(x - 1)) {
                int num = x;
                int count = 1;

                while (set.contains(num + 1)) {
                    num++;
                    count++;
                }

                if (count > max) {
                    max = count;
                    start = x;
                }
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < max; i++) {
            System.out.print(start + i);
            if (i < max - 1) System.out.print(", ");
        }

        System.out.println("\nLength: " + max);
    }
}

//TC = O(N)
//SC = O(1)



