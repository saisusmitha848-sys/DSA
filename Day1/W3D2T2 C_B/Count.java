class Count {
    public static void main(String[] args) {
        int n = 45;
        int count = 0;

        n = Math.abs(n);

        if (n == 0) {
            count = 1;
        }

        while (n > 0) {
            count++;
            n = n / 10;
        }

        System.out.println("Number of digits: " + count);
    }
}
