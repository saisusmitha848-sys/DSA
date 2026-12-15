
public class SmallestLength {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 2, 4, 3};
        int target = 7;
        int minLength = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){

                int sum = 0;

                for(int k = i; k <= j; k++){
                    sum = sum + arr[k];
                }

                if(sum > target){
                    int length = j - i + 1;

                    if(length < minLength){
                        minLength = length;
                    }
                }
            }
        }

        if(minLength == Integer.MAX_VALUE){
            System.out.println("No Subarray Found");
        }
        else{
            System.out.println("Smallest Subarray Length = " + minLength);
        }
    }
}
