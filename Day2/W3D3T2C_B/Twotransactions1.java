import java.util.HashMap;
public class Twotransactions1 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 35, 40, 50, 60};
        int target = 90;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            int complement = target - num;

            if (map.containsKey(complement)) {
                System.out.println(complement + " + " + num + " = " + target);
                return;
            }

            map.put(num, 1);
        }
    }
}

// Average Time Complexity: O(N)
// Auxiliary Space: O(N)