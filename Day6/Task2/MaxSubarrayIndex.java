
public class MaxSubarrayIndex {
    public static void main(String[] args) {
        int[] arr = {3, -2, 5, -1, 6, -3};
        int maxSum = Integer.MIN_VALUE;
        int start = 0;
        int end = 0;

        for(int i = 0; i < arr.length; i++){
            int sum = 0;

            for(int j = i; j < arr.length; j++){
                sum = sum + arr[j];

                if(sum > maxSum){
                    maxSum = sum;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Sum = " + maxSum);
        System.out.println("Starting Index = " + start);
        System.out.println("Ending Index = " + end);
    }
}

