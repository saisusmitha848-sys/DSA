class PalindromeOptimized {
    public static void main(String[] args) {
        int n = 12321;
        int temp = n;
        boolean palindrome = true;

        int divisor = 1;

        while (temp / divisor >= 10) {
            divisor *= 10;
        }

        while (n > 0) {
            int first = n / divisor;
            int last = n % 10;

            if (first != last) {
                palindrome = false;
                break;
            }

            n = (n % divisor) / 10;
            divisor = divisor / 100;
        }

        if (palindrome)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}