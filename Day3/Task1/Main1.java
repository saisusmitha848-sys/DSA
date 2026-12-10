
class Main1 {
    public static void main(String[] args) {
        int a[] = {2, 4, 6, 8, 10};
        int n = a.length;

        int prefix[] = new int[n];

        prefix[0] = a[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + a[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] + " ");
        }
    }
}
