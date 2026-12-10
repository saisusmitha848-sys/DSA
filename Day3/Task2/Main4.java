
class Main4 {
    public static void main(String[] args) {
        int a[] = {2, 4, 6, 8};
        int n = a.length;

        int total = 0, left = 0;

        for (int i = 0; i < n; i++) {
            total = total + a[i];
        }

        for (int i = 0; i < n; i++) {
            int right = total - left - a[i];

            System.out.println("Index " + i +
                " Left: " + left + " Right: " + right);

            left = left + a[i];
        }
    }
}

