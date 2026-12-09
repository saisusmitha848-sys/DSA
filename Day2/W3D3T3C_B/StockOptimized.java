
class StockOptimized {
    public static void main(String[] args) {
        int a[] = {-5, 2, 3, -1, 4, -8, 6};

        int max = a[0], sum = 0;
        int start = 0, end = 0, temp = 0;

        for (int i = 0; i < a.length; i++) {
            sum += a[i];

            if (sum > max) {
                max = sum;
                start = temp;
                end = i;
            }

            if (sum < 0) {
                sum = 0;
                temp = i + 1;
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

//TC = O(N)
//SC = O(1)

