import java.util.*;

public class LongestEqualPositiveNegative {
    public static void main(String[] args) {

        int[] arr = {2, -3, 4, -5, 6, -7, 8};

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0)
                sum++;
            else if (arr[i] < 0)
                sum--;

            if (map.containsKey(sum)) {
                maxLength = Math.max(maxLength, i - map.get(sum));
            } else {
                map.put(sum, i);
            }
        }

        System.out.println("Longest Length = " + maxLength);
    }
}