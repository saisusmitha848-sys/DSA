
import java.util.*;

public class MaxDistinctWindow {
    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 3, 4, 2, 3};
        int k = 4;

        HashMap<Integer, Integer> map = new HashMap<>();

        int maxCount = 0;
        int start = 0;

        for(int i = 0; i < arr.length; i++){

            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);

            if(i >= k){

                map.put(arr[i-k], map.get(arr[i-k]) - 1);

                if(map.get(arr[i-k]) == 0){
                    map.remove(arr[i-k]);
                }
            }

            if(i >= k-1){

                if(map.size() > maxCount){
                    maxCount = map.size();
                    start = i-k+1;
                }
            }
        }

        System.out.println("Maximum Distinct Count = " + maxCount);
        System.out.println("Window = ");

        for(int i = start; i < start+k; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

