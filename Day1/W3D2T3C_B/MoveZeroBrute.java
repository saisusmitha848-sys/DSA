class MoveZerosBrute {
    public static void main(String[] args) {
        int a[] = {0, 1, 0, 3, 12};
        int b[] = new int[a.length];
        int k = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                b[k++] = a[i];
            }
        }

        System.out.print("Result: ");

        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }
    }
}