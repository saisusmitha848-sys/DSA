class Main8 {
    public static void main(String[] args) {
        int a[] = {4, 2, 4, 3, 2, 4, 2};

        int maxCount = 0, result = Integer.MAX_VALUE;

        for (int i = 0; i < a.length; i++) {
            int count = 0;

            for (int j = 0; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }

            if (count > maxCount ||
               (count == maxCount && a[i] < result)) {
                maxCount = count;
                result = a[i];
            }
        }

        System.out.println(result);
    }
}
