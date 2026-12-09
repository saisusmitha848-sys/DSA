import java.util.*;

class Copy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a[] = new int[n];
        int b[] = new int[n];

        for(int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        for(int i = 0; i < n; i++)
            b[i] = a[i];

        System.out.println("Copied Array:");

        for(int i = 0; i < n; i++)
            System.out.print(b[i] + " ");
    }
}