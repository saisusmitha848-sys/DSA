class Array5 {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 40, 50};

        boolean positive = true;

        for (int i = 0; i < a.length; i++) {
            if (a[i] <= 0) {
                positive = false;
                break;
            }
        }

        if (positive) {
            System.out.println("All elements are positive");
        }
        else {
            System.out.println("All elements are not positive");
        }
    }
}
