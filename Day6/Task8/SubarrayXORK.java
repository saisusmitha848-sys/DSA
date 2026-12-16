import java.util.*;

public class SubarrayXORK {
    public static void main(String[] args) {

        int[] arr = {4, 2, 2, 6, 4};
        int k = 6;

        HashMap<Integer, Integer> map = new HashMap<>();

        int xor = 0;
        int count = 0;

        map.put(0, 1);

        for (int i = 0; i < arr.length; i++) {

            xor = xor ^ arr[i];

            int value = xor ^ k;

            if (map.containsKey(value)) {
                count += map.get(value);
            }

            map.put(xor, map.getOrDefault(xor, 0) + 1);
        }

        System.out.println("Count = " + count);
    }
}
