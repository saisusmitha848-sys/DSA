import java.util.*;

class Main9 {
    public static void main(String[] args) {
        int a[] = {-1, 0, 1, 2, -1, -4};
        Arrays.sort(a);

        for (int i = 0; i < a.length - 2; i++) {
            if (i > 0 && a[i] == a[i - 1])
                continue;

            int left = i + 1;
            int right = a.length - 1;

            while (left < right) {
                int sum = a[i] + a[left] + a[right];

                if (sum == 0) {
                    System.out.println(a[i] + " " + a[left] + " " + a[right]);

                    left++;
                    right--;

                    while (left < right && a[left] == a[left - 1])
                        left++;

                    while (left < right && a[right] == a[right + 1])
                        right--;
                }
                else if (sum < 0)
                    left++;
                else
                    right--;
            }
        }
    }
}
