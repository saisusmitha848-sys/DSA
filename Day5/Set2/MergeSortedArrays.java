
public class MergeSortedArrays {
    public static void main(String[] args) {

        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};

        int n = a.length;
        int m = b.length;

        int[] c = new int[n + m];

        int i = 0, j = 0, k = 0;

        while (i < n && j < m) {

            if (a[i] < b[j]) {
                c[k] = a[i];
                i++;
            }
            else {
                c[k] = b[j];
                j++;
            }

            k++;
        }

        while (i < n) {
            c[k] = a[i];
            i++;
            k++;
        }

        while (j < m) {
            c[k] = b[j];
            j++;
            k++;
        }

        for (int x = 0; x < c.length; x++) {
            System.out.print(c[x] + " ");
        }
    }
}

