import java.util.Arrays;

class SecondLargestBrute {
    public static void main(String[] args) {
        int a[] = {10, 20, 40, 30, 40};

        Arrays.sort(a);

        int largest = a[a.length - 1];
        boolean found = false;

        for (int i = a.length - 2; i >= 0; i--) {
            if (a[i] != largest) {
                System.out.println("Second Largest = " + a[i]);
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("No Second Largest Element");
    }
}
