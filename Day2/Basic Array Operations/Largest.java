
import java.util.*;

class Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the elemets into the array");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int max = a[0];

        for (int i = 1; i < n; i++) {
            if (a[i] > max)
                max = a[i];
        }

        System.out.println("Largest = " + max);
    }
}
// Time Complexity: O(N)
// Space Complexity: O(N)

