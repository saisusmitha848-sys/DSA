public class SumOfPossibleArray {
   public static void main(String[] args) {

        int[] arr = {3, 4, 5};
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){

                int sum = 0;

                for(int k = i; k <= j; k++){
                    sum = sum + arr[k];
                }

                System.out.println("Subarray Sum = " + sum);
                count++;
            }
        }

        System.out.println("Total Subarray = " + count);
    }
}
