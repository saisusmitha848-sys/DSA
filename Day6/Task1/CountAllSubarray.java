public class CountAllSubarray {
    public static void main (String [] args) {
        int [] arr = {3, 4, 5};
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                for(int k = i; k <= j; k++){
                    System.out.print(arr[k] + " ");
                }
                count++;
                System.out.println();
           }
        }
        System.out.println("Total Subarray = " +count);
    }
}
