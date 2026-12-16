
import java.util.*;

public class ShortestDistinct {
    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 3, 1, 4};

        HashSet<Integer> total = new HashSet<>();

        for(int i = 0; i < arr.length; i++){
            total.add(arr[i]);
        }

        int minLength = Integer.MAX_VALUE;
        int start = 0;
        int end = 0;

        for(int i = 0; i < arr.length; i++){

            HashSet<Integer> set = new HashSet<>();

            for(int j = i; j < arr.length; j++){

                set.add(arr[j]);

                if(set.size() == total.size()){

                    int length = j - i + 1;

                    if(length < minLength){
                        minLength = length;
                        start = i;
                        end = j;
                    }

                    break;
                }
            }
        }

        System.out.println("Shortest Length = " + minLength);
        System.out.println("Starting Index = " + start);
        System.out.println("Ending Index = " + end);

        System.out.print("Subarray = ");

        for(int i = start; i <= end; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
