class LargestBrute {
    public static void main(String[] args) {
        int n = 58321;
        int temp = n;
        int count = 0;

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        int a[] = new int[count];

        for (int i = 0; i < count; i++) {
            a[i] = n % 10;
            n /= 10;
        }

        int max = a[0];

        for (int i = 1; i < count; i++) {
            if (a[i] > max)
                max = a[i];
        }

        System.out.println("Largest Digit = " + max);
    }
}