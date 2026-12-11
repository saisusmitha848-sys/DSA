class Main14 {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 1, 4, 1};

        int max = 0;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    int d = j - i;

                    if (d > max)
                        max = d;
                }
            }
        }

        System.out.println(max);
    }
}