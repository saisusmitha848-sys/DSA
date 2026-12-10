
class Main3 {
    public static void main(String[] args) {
        int a[] = {2, 4, 6, 8, 10};
        int k = 3;

        int sum = 0;

        for (int i = 0; i <= k; i++) {
            sum = sum + a[i];
        }

        System.out.println("Prefix Sum: " + sum);
    }
}
