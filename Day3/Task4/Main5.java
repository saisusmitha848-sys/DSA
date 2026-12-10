
class Main5 {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 40, 50};
        int k = 2;
        int n = a.length;

        k = k % n;

        for (int j = 0; j < k; j++) {
            int first = a[0];

            for (int i = 0; i < n - 1; i++) {
                a[i] = a[i + 1];
            }

            a[n - 1] = first;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}

