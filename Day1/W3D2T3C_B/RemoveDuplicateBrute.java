class RemoveDuplicatesBrute {
    public static void main(String[] args) {
        int a[] = {1, 1, 2, 2, 3, 4, 4};
        int b[] = new int[a.length];
        int k = 0;

        for (int i = 0; i < a.length; i++) {
            boolean found = false;

            for (int j = 0; j < k; j++) {
                if (b[j] == a[i]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                b[k++] = a[i];
            }
        }

        System.out.print("Array: ");

        for (int i = 0; i < k; i++) {
            System.out.print(b[i] + " ");
        }
    }
}
