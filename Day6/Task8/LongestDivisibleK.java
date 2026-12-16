import java.util.*;

public class LongestDivisibleK {
    public static void main(String[] args) {

        int[] arr = {2, 7, 6, 1, 4, 5};
        int k = 3;

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            int rem = sum % k;

            if (rem < 0)
                rem += k;

            if (map.containsKey(rem)) {
                maxLength = Math.max(maxLength, i - map.get(rem));
            } else {
                map.put(rem, i);
            }
        }

        System.out.println("Longest Length = " + maxLength);
    }
}