
import java.util.*;

class Search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the elements of the array");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int key = sc.nextInt();
        int index = -1;

        for (int i = 0; i < n; i++) {
            if (a[i] == key) {
                index = i;
                break;
            }
        }

        if (index != -1)
            System.out.println("Found at index " + index);
        else
            System.out.println("Not Found");
    }
}

