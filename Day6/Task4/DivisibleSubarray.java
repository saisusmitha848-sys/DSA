
import java.util.*;

public class DivisibleSubarray {
    public static void main(String[] args) {

        int[] arr = {4, 5, 0, -2, -3, 1};
        int k = 5;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for(int i = 0; i < arr.length; i++){

            sum = sum + arr[i];

            int rem = sum % k;

            if(rem < 0){
                rem = rem + k;
            }

            if(map.containsKey(rem)){
                count = count + map.get(rem);
            }

            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }

        System.out.println("Divisible Subarrays = " + count);
    }
}

