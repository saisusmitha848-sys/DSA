class SumBrute {
    public static void main(String[] args) {
        int n = 1234;
        String s = String.valueOf(n);
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            sum += s.charAt(i) - '0';
        }

        System.out.println("Sum = " + sum);
    }
}