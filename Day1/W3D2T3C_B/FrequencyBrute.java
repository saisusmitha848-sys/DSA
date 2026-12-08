class FrequencyBrute {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 2, 4, 2};
        int key = 2;
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == key)
                count++;
        }

        System.out.println("Frequency = " + count);
    }
}
