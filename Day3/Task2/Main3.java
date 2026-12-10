
class Main3 {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4};
        int n = a.length;

        int result[] = new int[n];

        int left = 1;

        for (int i = 0; i < n; i++) {
            result[i] = left;
            left = left * a[i];
        }

        int right = 1;

        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * right;
            right = right * a[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
