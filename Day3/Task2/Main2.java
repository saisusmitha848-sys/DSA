
class Main2 {
    public static void main(String[] args) {
        int a[] = {1, 7, 3, 6, 5, 6};
        int total = 0, left = 0;

        for (int i = 0; i < a.length; i++) {
            total = total + a[i];
        }

        for (int i = 0; i < a.length; i++) {
            if (left == total - left - a[i]) {
                System.out.println("Pivot Index: " + i);
                break;
            }

            left = left + a[i];
        }
    }
}

