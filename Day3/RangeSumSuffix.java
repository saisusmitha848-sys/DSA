public class RangeSumSuffix {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        int len = arr.length;

        int[] suffix = new int[len];

        suffix[len-1] = arr[len-1];

        for(int i = len-2; i >= 0; i--) {
            suffix[i] = suffix[i+1] + arr[i];
        }

        int L = 2;
        int R = 3;

        int sum;

        if(R == len-1) {
            sum = suffix[L];
        } else {
            sum = suffix[L] - suffix[R+1];
        }

        System.out.println(sum);
    }
}