class CommonElements {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 40};
        int b[] = {20, 30, 50, 60};

        for (int i = 0; i < a.length; i++) {
            boolean found = false;

            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    found = true;
                    break;
                }
            }

            if (found) {
                boolean duplicate = false;

                for (int k = 0; k < i; k++) {
                    if (a[i] == a[k]) {
                        duplicate = true;
                        break;
                    }
                }

                if (!duplicate)
                    System.out.print(a[i] + " ");
            }
        }
    }
}

// Time C: O(n × m + n²) 
// Space C: O(1)