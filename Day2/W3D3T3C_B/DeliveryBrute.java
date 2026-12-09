
class DeliveryBrute {
    public static void main(String[] args) {
        int a[] = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;
        int n = a.length;

        for (int i = 0; i <= n - k; i++) {
            int max = a[i];

            for (int j = i; j < i + k; j++) {
                if (a[j] > max) {
                    max = a[j];
                }
            }

            System.out.print(max + " ");
        }
    }
}

//TC = O(N²)
//SC = O(1)