class Main15 {
    public static void main(String[] args) {
        int a[] = {1, 3, 5, 7};
        int b[] = {2, 4, 6, 8};

        boolean disjoint = true;

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    disjoint = false;
                    break;
                }
            }

            if (!disjoint)
                break;
        }

        System.out.println(disjoint);
    }
}
