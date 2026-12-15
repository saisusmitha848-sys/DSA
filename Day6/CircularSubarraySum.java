public class CircularSubarraySum {
    public static void main( String [] args) {

        int[] arr = {5,-3,5};
        int totalSum = 0;
        int maxCurrent = arr[0];
        int maxSum = arr[0];
        int minCurrent = arr[0];
        int minSum = arr[0];

        for(int i=0; i<arr.length; i++) {

            totalSum += arr[i];
            if(i == 0) {
                continue;
            }
            maxCurrent = Math.max (
                arr[i],
                maxCurrent + arr[i]
            );
            maxSum = Math.max(maxSum , maxCurrent);
            minCurrent = Math.min(
                arr[i],
                minCurrent + arr[i]
            );
            minSum = Math.min(minSum , minCurrent);
        }

        if(maxSum < 0){
            System.out.println(maxSum);
        } else {
            System.out.println(
                Math.max(maxSum , totalSum - minSum)
            );
        }
        
    }
}
