
class Main8 {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 3};

        int total = 0, left = 0;
        boolean found = false;

        for (int i = 0; i < a.length; i++) {
            total = total + a[i];
        }

        for (int i = 0; i < a.length - 1; i++) {
            left = left + a[i];

            if (left == total - left) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Array can be split");
        } else {
            System.out.println("Array cannot be split");
        }
    }
}
