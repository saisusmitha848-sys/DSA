
import java.util.*;

public class LongestSubarrayK {
    public static void main(String[] args) {

        int[] arr = {10, 5, 2, 7, 1, -3};
        int k = 15;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int sum = 0;
        int maxLength = 0;

        for(int i = 0; i < arr.length; i++){

            sum = sum + arr[i];

            if(map.containsKey(sum - k)){
                int length = i - map.get(sum - k);

                maxLength = Math.max(maxLength, length);
            }

            if(!map.containsKey(sum)){
                map.put(sum, i);
            }
        }

        System.out.println("Longest Subarray Length = " + maxLength);
    }
}

