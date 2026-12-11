import java.util.Arrays;

class Main7 {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4, 5, 6};
        int b[] = new int[a.length];

        int left = 0, right = a.length - 1;

        for (int i = 0; i < a.length; i++) {
            if (i % 2 == 0)
                b[i] = a[right--];
            else
                b[i] = a[left++];
        }

        System.out.println(Arrays.toString(b));
    }
}
