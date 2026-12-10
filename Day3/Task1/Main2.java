
class Main2 {
    public static void main(String[] args) {
        int a[] = {2, 4, 6, 8, 10};
        int n = a.length;

        int suffix[] = new int[n];

        suffix[n - 1] = a[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + a[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(suffix[i] + " ");
        }
    }
}
