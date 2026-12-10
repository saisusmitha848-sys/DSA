
class Main5 {
    public static void main(String[] args) {
        int a[] = {2, -4, 6, 3, -2};

        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i];

            if (sum > max) {
                max = sum;
            }
        }

        System.out.println("Maximum Prefix Sum: " + max);
    }
}

