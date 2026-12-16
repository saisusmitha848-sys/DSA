
public class NoAdjacent {
    public static void main(String[] args) {
        int[] arr = {3, 2, 7, 10, 12, 7};

        int prev2 = arr[0];
        int prev1 = Math.max(arr[0], arr[1]);

        for (int i = 2; i < arr.length; i++) {

            int current = Math.max(
                prev1,
                arr[i] + prev2
            );

            prev2 = prev1;
            prev1 = current;
        }

        System.out.println("Maximum Sum = " + prev1);
    }
}
