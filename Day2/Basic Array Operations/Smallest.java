
import java.util.*;

class Smallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the elements of the array");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int min = a[0];

        for (int i = 1; i < n; i++) {
            if (a[i] < min)
                min = a[i];
        }

        System.out.println("Smallest = " + min);
    }
}

// Time Complexity: O(N)
// Space Complexity: O(N)