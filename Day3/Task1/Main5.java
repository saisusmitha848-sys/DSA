
class Main5 {
    public static void main(String[] args) {
        int a[] = {2, 4, 6, 8, 10};
        int k = 3;

        int prefix[] = new int[a.length];

        prefix[0] = a[0];

        for (int i = 1; i < a.length; i++) {
            prefix[i] = prefix[i - 1] + a[i];
        }

        System.out.println("Sum: " + prefix[k - 1]);
    }
}
