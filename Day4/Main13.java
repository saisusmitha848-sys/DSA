class Main13 {
    public static void main(String[] args) {
        int a[] = {1, 2, 2, 4, 5};
        int n = a.length;

        for (int i = 1; i <= n; i++) {
            int count = 0;

            for (int j = 0; j < n; j++) {
                if (a[j] == i)
                    count++;
            }

            if (count > 1)
                System.out.println("Duplicate: " + i);

            if (count == 0)
                System.out.println("Missing: " + i);
        }
    }
}