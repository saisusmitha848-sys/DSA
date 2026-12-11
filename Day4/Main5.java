class Main5 {
    public static void main(String[] args) {
        int a[] = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};
        int x = 5, y = 6;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                if (a[i] == x && a[j] == y) {
                    int d = Math.abs(i - j);

                    if (d < min) {
                        min = d;
                    }
                }
            }
        }

        System.out.println(min);
    }
}