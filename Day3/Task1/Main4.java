
class Main4 {
    public static void main(String[] args) {
        int a[] = {2, 4, 6, 8, 10};
        int k = 2;

        int sum = 0;

        for (int i = k; i < a.length; i++) {
            sum = sum + a[i];
        }

        System.out.println("Suffix Sum: " + sum);
    }
}

