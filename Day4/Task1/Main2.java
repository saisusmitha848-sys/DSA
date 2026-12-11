class Main2 {
    public static void main(String[] args) {
        int a[] = {3, 4, -1, 1};

        int num = 1;

        while (true) {
            boolean found = false;

            for (int i = 0; i < a.length; i++) {
                if (a[i] == num) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println(num);
                break;
            }

            num++;
        }
    }
}