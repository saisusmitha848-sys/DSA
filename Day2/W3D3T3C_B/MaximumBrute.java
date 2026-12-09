
class MaximumBrute {
    public static void main(String[] args) {
        int a[] = {7, 2, 5, 1, 8, 3, 9};

        int max = 0, buy = 0, sell = 0;

        for (int i = 0; i < a.length - 1; i++) {
            for (int j = i + 1; j < a.length; j++) {
                int profit = a[j] - a[i];

                if (profit > max) {
                    max = profit;
                    buy = a[i];
                    sell = a[j];
                }
            }
        }

        System.out.println("Maximum Profit: " + max);
        System.out.println("Buy Price: " + buy);
        System.out.println("Sell Price: " + sell);
    }
}

//TC = O(N²)
//SC = O(1)

