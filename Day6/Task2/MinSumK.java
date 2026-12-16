
public class MinSumK {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 5, 4, 6};
        int k = 3;
        int minSum = Integer.MAX_VALUE;

        for(int i = 0; i <= arr.length - k; i++){
            int sum = 0;

            for(int j = i; j < i + k; j++){
                sum = sum + arr[j];
            }

            if(sum < minSum){
                minSum = sum;
            }
        }

        System.out.println("Minimum Sum = " + minSum);
    }
}

