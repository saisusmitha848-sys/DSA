
import java.util.*;

class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        int a[] = new int[n];
        int sum = 0;
        System.out.println("Enter the elements into array");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
        }

        double avg = (double) sum / n;

        System.out.println("Average = " + avg);
    }
}

// Time Complexity: O(N)
// Space Complexity: O(N)


