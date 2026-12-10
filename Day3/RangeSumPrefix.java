public class RangeSumPrefix {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        int len = arr.length;

        int[] prefix = new int[len];

        prefix[0] = arr[0];

        for(int i = 1; i < len; i++) {
            prefix[i] = prefix[i-1] + arr[i];
        }

        int L = 1;
        int R = 3;

        int sum = prefix[R] - prefix[L-1];

        System.out.println(sum);
    }
}