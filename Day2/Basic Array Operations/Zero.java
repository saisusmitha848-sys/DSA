import java.util.*;

class Zero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a[] = new int[n];

        int positive = 0, negative = 0, zero = 0;

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            if(a[i] > 0)
                positive++;
            else if(a[i] < 0)
                negative++;
            else
                zero++;
        }

        System.out.println("Positive = " + positive);
        System.out.println("Negative = " + negative);
        System.out.println("Zero = " + zero);
    }
}