public class Suffix {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        int len = arr.length;
        int[] suffixsum = new int[len];

        suffixsum[len - 1] = arr[len - 1];

        for(int i = len - 2; i >= 0; i--) {
            suffixsum[i] = suffixsum[i + 1] + arr[i];
        }

        for(int i = 0; i < len; i++) {
            System.out.println(suffixsum[i]);
        }
    }
}