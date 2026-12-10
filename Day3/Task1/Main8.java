
class Main8 {
    public static void main(String[] args) {
        int a[] = {2, 4, 6, 8, 10};
        int n = a.length;

        a[2] = 20;

        int prefix[] = new int[n];

        prefix[0] = a[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + a[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] + " ");
        }

        System.out.println();

        int l = 1, r = 3;
        int sum = prefix[r] - prefix[l - 1];

        System.out.println("Range Sum: " + sum);
    }
}
