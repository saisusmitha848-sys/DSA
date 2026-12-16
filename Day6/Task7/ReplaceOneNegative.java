
public class ReplaceOneNegative {
    public static void main(String[] args) {
        int[] arr = {1, -2, 0, 3, -4, 5};

        int no = arr[0];

        int one = arr[0] < 0 ? 0 : Integer.MIN_VALUE;

        int maxSum = Math.max(no, one);

        for (int i = 1; i < arr.length; i++) {

            int prevNo = no;
            int prevOne = one;

            no = Math.max(arr[i], prevNo + arr[i]);

            if (arr[i] < 0) {
                int replace = Math.max(0, prevNo);

                one = Math.max(
                    prevOne == Integer.MIN_VALUE
                        ? Integer.MIN_VALUE
                        : prevOne + arr[i],
                    replace
                );
            } else {
                one = prevOne == Integer.MIN_VALUE
                    ? Integer.MIN_VALUE
                    : prevOne + arr[i];
            }

            maxSum = Math.max(maxSum, Math.max(no, one));
        }

        System.out.println("Maximum Sum = " + maxSum);
    }
}

