import java.util.*;

public class SumEqualLength {
    public static void main(String[] args) {

        int[] arr = {1, 0, 2, 1};

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int count = 0;

        map.put(0, 1);

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            int value = sum - (i + 1);

            if (map.containsKey(value)) {
                count += map.get(value);
            }

            map.put(value, map.getOrDefault(value, 0) + 1);
        }

        System.out.println("Count = " + count);
    }
}
