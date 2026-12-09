class RemoveDuplicate {
    public static void main(String[] args) {
        int a[] = {10, 20, 10, 30, 20, 40};
        int n = a.length;

        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.print(a[i] + " ");
            }
        }
    }
}

// Time C: O(n²) 
// Space C: O(1)
