
public class AlternatingSubarray {
    public static void main(String[] args) {

        int[] arr = {2, 3, 4, 5, 7, 8, 9};

        int maxLength = 0;
        int start = 0;
        int end = 0;

        for(int i = 0; i < arr.length; i++){

            for(int j = i; j < arr.length; j++){

                if(j > i && arr[j] % 2 == arr[j-1] % 2){
                    break;
                }

                int length = j - i + 1;

                if(length > maxLength){
                    maxLength = length;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Longest Length = " + maxLength);
        System.out.println("Starting Index = " + start);
        System.out.println("Ending Index = " + end);

        System.out.print("Subarray = ");

        for(int i = start; i <= end; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

