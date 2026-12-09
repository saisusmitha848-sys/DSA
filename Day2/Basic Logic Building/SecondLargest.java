class SecondLargest {
    public static void main(String[] args) {
        int a[] = {10, 20, 5, 8, 20};

        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                second = max;
                max = a[i];
            }
            else if (a[i] > second && a[i] != max) {
                second = a[i];
            }
        }

        if (second == Integer.MIN_VALUE)
            System.out.println("No second largest");
        else
            System.out.println("Second Largest: " + second);
    }
}

// Time C: O(n) 
// Space C: O(1)