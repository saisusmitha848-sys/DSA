
class Main1 {
    public static void main(String[] args) {
        int a[] = {1, 3, 5, 2, 2};
        int total = 0, left = 0;

        for (int i = 0; i < a.length; i++) {
            total = total + a[i];
        }

        for (int i = 0; i < a.length; i++) {
            total = total - a[i];

            if (left == total) {
                System.out.println("Equilibrium Index: " + i);
            }

            left = left + a[i];
        }
    }
}
