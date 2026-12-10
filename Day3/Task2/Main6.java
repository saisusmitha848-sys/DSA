
class Main6 {
    public static void main(String[] args) {
        int a[] = {2, -4, 6, 3, -2};

        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (int i = a.length - 1; i >= 0; i--) {
            sum = sum + a[i];

            if (sum > max) {
                max = sum;
            }
        }

        System.out.println("Maximum Suffix Sum: " + max);
    }
}
