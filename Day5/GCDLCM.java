
public class GCDLCM {
    public static void main(String[] args) {
        int a = 12, b = 18;
        int x = a, y = b;

        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        int gcd = x;
        int lcm = (a / gcd) * b;

        System.out.println("GCD: " + gcd);
        System.out.println("LCM: " + lcm);
    }
}

