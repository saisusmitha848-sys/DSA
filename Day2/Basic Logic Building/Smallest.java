class Smallest{
    public static void main(String[] args) {
        int a[] = {10, 5, 20, 3, 5};

        int min = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int i = 0; i < a.length; i++) {
            if (a[i] < min) {
                second = min;
                min = a[i];
            }
            else if (a[i] < second && a[i] != min) {
                second = a[i];
            }
        }

        if (second == Integer.MAX_VALUE)
            System.out.println("No second smallest");
        else
            System.out.println("Second Smallest: " + second);
    }
}   

// Time C: O(n) 
// Space C: O(1)