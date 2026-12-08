class MissingOptimized {
    public static void main(String[] args) {
        int a[] = {1, 2, 4, 5};
        int n = 5;

        int total = n * (n + 1) / 2;
        int sum = 0;

        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }

        System.out.println("Missing Number = " + (total - sum));
    }
}