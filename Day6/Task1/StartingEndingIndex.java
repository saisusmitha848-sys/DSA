public class StartingEndingIndex {
   public static void main(String[] args) {
        int[] arr = {3, 4, 5};
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){

                System.out.print("Subarray: ");

                for(int k = i; k <= j; k++){
                    System.out.print(arr[k] + " ");
                }

                System.out.println(" Starting Index = " + i +
                                   " Ending Index = " + j);

                count++;
            }
        }

        System.out.println("Total Subarray = " + count);
    }
}

    

