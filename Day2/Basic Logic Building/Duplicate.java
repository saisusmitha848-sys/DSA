class Duplicate {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 20, 10, 40};

        for (int i = 0; i < a.length; i++) {
            boolean found = false;

            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                for (int j = i + 1; j < a.length; j++) {
                    if (a[i] == a[j]) {
                        System.out.println(a[i]);
                        break;
                    }
                }
            }
        }
    }
}

// Time C: O(n²) 
// Space C: O(1)