import java.util.*;

public class EqualEvenOdd {
    public static void main(String[] args) {

        int[] arr = {2, 4, 3, 5, 6};

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int count = 0;

        map.put(0, 1);

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 == 0)
                sum++;
            else
                sum--;

            if (map.containsKey(sum)) {
                count += map.get(sum);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("Count = " + count);
    }
}