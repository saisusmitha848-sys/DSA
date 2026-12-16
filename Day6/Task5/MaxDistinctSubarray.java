
import java.util.*;

public class MaxDistinctSubarray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 3, 4, 3};

        int maxCount = 0;
        int start = 0;
        int end = 0;

        for(int i = 0; i < arr.length; i++){

            HashSet<Integer> set = new HashSet<>();

            for(int j = i; j < arr.length; j++){

                set.add(arr[j]);

                if(set.size() > maxCount){
                    maxCount = set.size();
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Distinct Elements = " + maxCount);
        System.out.println("Starting Index = " + start);
        System.out.println("Ending Index = " + end);

        System.out.print("Subarray = ");

        for(int i = start; i <= end; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
