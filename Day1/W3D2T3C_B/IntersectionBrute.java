class IntersectionBrute {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4};
        int b[] = {3, 4, 5, 6};

        System.out.print("Intersection: ");

        for (int i = 0; i < a.length; i++) {
            boolean found = false;

            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    found = true;
                    break;
                }
            }

            if (found) {
                boolean printed = false;

                for (int k = 0; k < i; k++) {
                    if (a[k] == a[i]) {
                        printed = true;
                        break;
                    }
                }

                if (!printed)
                    System.out.print(a[i] + " ");
            }
        }
    }
}
