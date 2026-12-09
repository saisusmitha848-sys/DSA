class Count {
    public static void main(String[] args) {
        int a[] = {10, 20, 10, 30, 10, 40};
        int num = 10, count = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == num) {
                count++;
            }
        }

        System.out.println("Occurrences: " + count);
    }
}

// Time C: O(n) 
// Space C: O(1) 