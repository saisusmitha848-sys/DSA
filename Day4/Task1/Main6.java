class Main6 {
    public static void main(String[] args) {
        int a[] = {5, -3, 5};

        int total = 0;
        int max = a[0], min = a[0];
        int sumMax = 0, sumMin = 0;

        for (int i = 0; i < a.length; i++) {
            total += a[i];

            sumMax = Math.max(a[i], sumMax + a[i]);
            max = Math.max(max, sumMax);

            sumMin = Math.min(a[i], sumMin + a[i]);
            min = Math.min(min, sumMin);
        }

        if (max < 0)
            System.out.println(max);
        else
            System.out.println(Math.max(max, total - min));
    }
}