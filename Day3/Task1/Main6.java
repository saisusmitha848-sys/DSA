
class Main6 {
    public static void main(String[] args) {
        int a[] = {2, 4, 6, 8, 10};
        int k = 3;
        int n = a.length;

        int suffix[] = new int[n];

        suffix[n - 1] = a[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + a[i];
        }

        System.out.println("Sum: " + suffix[n - k]);
    }
}
