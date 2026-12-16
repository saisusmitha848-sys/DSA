
public class CircularSubarray {
    public static void main(String[] args) {

        int[] arr = {5, -3, 5};

        int totalSum = 0;

        int currentMax = arr[0];
        int maxSum = arr[0];

        int currentMin = arr[0];
        int minSum = arr[0];

        for(int i = 0; i < arr.length; i++){
            totalSum = totalSum + arr[i];

            if(i > 0){
                currentMax = Math.max(arr[i], currentMax + arr[i]);
                maxSum = Math.max(maxSum, currentMax);

                currentMin = Math.min(arr[i], currentMin + arr[i]);
                minSum = Math.min(minSum, currentMin);
            }
        }

        if(maxSum < 0){
            System.out.println("Maximum Circular Sum = " + maxSum);
        }
        else{
            int circularSum = totalSum - minSum;

            System.out.println("Maximum Circular Sum = " +
                               Math.max(maxSum, circularSum));
        }
    }
}

