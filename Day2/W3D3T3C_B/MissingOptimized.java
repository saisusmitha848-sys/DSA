
class MissingOptimized {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 5, 6, 7};
        int n = 7;

        long expected = (long)n * (n + 1) / 2;
        long actual = 0;

        for (int i = 0; i < a.length; i++) {
            actual += a[i];
        }

        System.out.println("Missing ID: " + (expected - actual));
    }
}

//TC = O(N)
//SC = O(1)
