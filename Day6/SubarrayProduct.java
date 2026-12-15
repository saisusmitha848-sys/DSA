class SubarrayProduct {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3};

        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {

                int product = 1;

                for (int k = i; k <= j; k++) {

                    System.out.print(arr[k] + " ");

                    product = product * arr[k];
                }

                System.out.println("Product = " + product);
            }
        }
    }
}