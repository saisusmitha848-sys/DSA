public class Duplicate {
    public static void main(String[] args) {
        int[] arr = {101, 205, 301, 205, 405, 101, 501};
        boolean[] printed = new boolean[arr.length];

        System.out.print("Duplicate IDs: ");

        for (int i = 0; i < arr.length; i++) {
            if (printed[i]) {
                continue;
            }

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    printed[i] = true;
                    break;
                }
            }
        }
    }
}
// Time Complexity: O(N²)
// Auxiliary Space: O(N) for the printed array