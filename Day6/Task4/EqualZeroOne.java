
import java.util.*;

public class EqualZeroOne {
    public static void main(String[] args) {

        int[] arr = {0, 1, 0, 1, 1, 0, 0};

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int sum = 0;
        int maxLength = 0;

        for(int i = 0; i < arr.length; i++){

            if(arr[i] == 0){
                sum = sum - 1;
            }
            else{
                sum = sum + 1;
            }

            if(map.containsKey(sum)){
                int length = i - map.get(sum);

                maxLength = Math.max(maxLength, length);
            }
            else{
                map.put(sum, i);
            }
        }

        System.out.println("Longest Subarray Length = " + maxLength);
    }
}
