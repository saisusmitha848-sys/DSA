
class Main {
    static void reverse(int a[], int start, int end) {
        while (start < end) {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int a[] = {10, 20, 30, 40, 50};
        int k = 2;
        int n = a.length;

        k = k % n;

        reverse(a, 0, n - 1);
        reverse(a, 0, k - 1);
        reverse(a, k, n - 1);

        for (int x : a) {
            System.out.print(x + " ");
        }
    }
}

//TC = O(N)
//SC = O(1)
