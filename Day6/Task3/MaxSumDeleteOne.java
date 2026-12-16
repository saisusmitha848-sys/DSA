
public class MaxSumDeleteOne {
    public static void main(String[] args) {

        int[] arr = {1, -2, 0, 3};

        int noDelete = arr[0];
        int oneDelete = Integer.MIN_VALUE;

        int result = arr[0];

        for(int i = 1; i < arr.length; i++){

            int temp = noDelete;

            noDelete = Math.max(arr[i], noDelete + arr[i]);

            oneDelete = Math.max(temp,
                         oneDelete == Integer.MIN_VALUE
                         ? Integer.MIN_VALUE
                         : oneDelete + arr[i]);

            result = Math.max(result, Math.max(noDelete, oneDelete));
        }

        System.out.println("Maximum Sum = " + result);
    }
}
