
class Main7 {
    public static void main(String[] args) {
        int a[] = {1, 3, 5, 2, 2};

        int total = 0, left = 0;
        int min = Integer.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < a.length; i++) {
            total = total + a[i];
        }

        for (int i = 0; i < a.length; i++) {
            int right = total - left - a[i];

            int diff = Math.abs(left - right);

            if (diff < min) {
                min = diff;
                index = i;
            }

            left = left + a[i];
        }

        System.out.println("Index: " + index);
        System.out.println("Minimum Difference: " + min);
    }
}
