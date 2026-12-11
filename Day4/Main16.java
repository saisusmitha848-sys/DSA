class Main16 {
    public static void main(String[] args) {
        int a[] = {8, 3, 1, 2};
        int n = a.length;

        int sum = 0, current = 0;

        for (int i = 0; i < n; i++) {
            sum += a[i];
            current += i * a[i];
        }

        int max = current;

        for (int i = 1; i < n; i++) {
            current = current + sum - n * a[n - i];

            max = Math.max(max, current);
        }

        System.out.println(max);
    }
}