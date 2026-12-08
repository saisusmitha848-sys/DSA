class Array4 {
    public static void main(String[] args) {
        int a[] = {50, 20, 10, 40, 30};

        int smallest = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i] < smallest) {
                smallest = a[i];
            }
        }

        System.out.println("Smallest element: " + smallest);
    }
}
