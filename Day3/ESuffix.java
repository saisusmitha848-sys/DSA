public class ESuffix {
    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 1, 5, 2, 2};

        int len = arr.length;

        int[] suffix = new int[len];

        suffix[len - 1] = arr[len - 1];

        for (int i = len - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[i];
        }

        for (int i = 1; i < len - 1; i++) {

            int leftsum = suffix[0] - suffix[i];
            int rightsum = suffix[i + 1];

            if (leftsum == rightsum) {
                System.out.println("Index: " + i);
                break;
            }
        }
    }
}
