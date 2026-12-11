class Main10 {
    public static void main(String[] args) {
        int a[] = {10, 22, 28, 29, 30, 40};
        int k = 54;

        int left = 0, right = a.length - 1;
        int min = Integer.MAX_VALUE;
        int x = 0, y = 0;

        while (left < right) {
            int sum = a[left] + a[right];
            int diff = Math.abs(k - sum);

            if (diff < min) {
                min = diff;
                x = a[left];
                y = a[right];
            }

            if (sum < k)
                left++;
            else
                right--;
        }

        System.out.println(x + " + " + y + " = " + (x + y));
    }
}