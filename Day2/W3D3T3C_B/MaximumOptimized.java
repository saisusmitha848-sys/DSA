
class MaximumOptimized {
    public static void main(String[] args) {
        int a[] = {7, 2, 5, 1, 8, 3, 9};

        int min = a[0];
        int max = 0, buy = 0, sell = 0;

        for (int i = 1; i < a.length; i++) {
            int profit = a[i] - min;

            if (profit > max) {
                max = profit;
                buy = min;
                sell = a[i];
            }

            if (a[i] < min) {
                min = a[i];
            }
        }

        System.out.println("Maximum Profit: " + max);
        System.out.println("Buy Price: " + buy);
        System.out.println("Sell Price: " + sell);
    }
}

//TC = O(N)
//SC = O(1)
