
public class OddSubarrays {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 2, 7};
        int count = 0;

        for(int i = 0; i < arr.length; i++){

            for(int j = i; j < arr.length; j++){

                if(arr[j] % 2 == 0){
                    break;
                }

                count++;
            }
        }

        System.out.println("Odd Subarrays = " + count);
    }
}
