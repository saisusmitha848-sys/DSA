class ArmstrongBrute {
    public static void main(String[] args) {
        int n = 153;
        int temp = n;
        int count = 0;

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        temp = n;
        int a[] = new int[count];

        for (int i = 0; i < count; i++) {
            a[i] = temp % 10;
            temp /= 10;
        }

        int sum = 0;

        for (int i = 0; i < count; i++) {
            sum += (int)Math.pow(a[i], count);
        }

        if (sum == n)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong");
    }
}