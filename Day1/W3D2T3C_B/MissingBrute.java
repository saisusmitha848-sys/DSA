class MissingBrute {
    public static void main(String[] args) {
        int a[] = {1, 2, 4, 5};
        int n = 5;

        for (int i = 1; i <= n; i++) {
            boolean found = false;

            for (int j = 0; j < a.length; j++) {
                if (a[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Missing Number = " + i);
                break;
            }
        }
    }
}