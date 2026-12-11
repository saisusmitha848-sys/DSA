import java.util.Arrays;

class Main1 {
    public static void main(String[] args) {
        int a[] = {40, 10, 20, 30};
        int b[] = a.clone();

        Arrays.sort(b);

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    a[i] = j + 1;
                    break;
                }
            }
        }

        System.out.println(Arrays.toString(a));
    }
}