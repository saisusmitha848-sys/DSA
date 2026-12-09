class StockBrute {
    public static void main (String [] args) {
         
        int a[] = {-5, 2, 3, -1, 4, -8, 6};
        int max = Integer.MIN_VALUE;
        int start = 0, end = 0;

        for (int i = 0; i < a.length; i++) {
            int sum = 0;

            for (int j = i; j < a.length; j++) {
                sum += a[j];

                if (sum > max) {
                    max = sum;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Profit: " + max);
        System.out.print("Subarray: [");

        for (int i = start; i <= end; i++) {
            System.out.print(a[i]);
            if (i < end) System.out.print(", ");
        }

        System.out.println("]");
    }
}

//TC = O(N²)
//SC = O(1)

    