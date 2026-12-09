import java.util.Arrays;
public class MoveZeros {
    public static void main(String[] args) {
        int[] arr = {0, 15, 0, 25, 40, 0, 10};
        int[] result = new int[arr.length];
        int index = 0;

        for (int num : arr) {
            if (num != 0) {
                result[index] = num;
                index++;
            }
        }

        System.out.println(Arrays.toString(result));
    }
}

// Time Complexity: O(N)
// Auxiliary Space: O(N)