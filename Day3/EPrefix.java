public class EPrefix {
    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 1, 5, 2, 2};

        int len = arr.length;

        int[] prefix = new int[len];

        prefix[0] = arr[0];

        for (int i = 1; i < len; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        for (int i = 1; i < len - 1; i++) {

            int leftsum = prefix[i - 1];
            int rightsum = prefix[len - 1] - prefix[i];

            if (leftsum == rightsum) {
                System.out.println("Index: " + i);
                break;
            }
        }
    }
}
