
public class TransposeSymmetric {
    public static void main(String[] args) {
        int[][] a = {
            {1, 2},
            {2, 1}
        };

        int n = a.length;
        int[][] transpose = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                transpose[j][i] = a[i][j];
            }
        }

        System.out.println("Transpose:");

        boolean symmetric = true;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(transpose[i][j] + " ");

                if (a[i][j] != transpose[i][j]) {
                    symmetric = false;
                }
            }
            System.out.println();
        }

        if (symmetric) {
            System.out.println("Symmetric: Yes");
        } else {
            System.out.println("Symmetric: No");
        }
    }
}
