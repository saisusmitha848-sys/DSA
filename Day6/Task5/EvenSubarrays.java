
public class EvenSubarrays {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 3, 8};
        int count = 0;

        for(int i = 0; i < arr.length; i++){

            for(int j = i; j < arr.length; j++){

                if(arr[j] % 2 != 0){
                    break;
                }

                count++;
            }
        }

        System.out.println("Even Subarrays = " + count);
    }
}
