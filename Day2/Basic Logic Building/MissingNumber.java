class MissingNumber {
    public static void main(String[] args) {
        int a[] = {1, 2, 4, 5, 6};
        int n = 6;

        int sum = n * (n + 1) / 2;

        for (int i = 0; i < a.length; i++) {
            sum = sum - a[i];
        }

        System.out.println("Missing Number: " + sum);
    }
}


// Time C: O(n) 
// Space C: O(1)