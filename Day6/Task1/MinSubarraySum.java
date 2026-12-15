
public class MinSubarraySum {
    public static void main(String[] args) {
        int[] arr = {3, 4, 5};
        int minSum = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){

                int sum = 0;

                for(int k = i; k <= j; k++){
                    sum = sum + arr[k];
                }

                if(sum < minSum){
                    minSum = sum;
                }
            }
        }

        System.out.println("Minimum Subarray Sum = " + minSum);
    }
}

