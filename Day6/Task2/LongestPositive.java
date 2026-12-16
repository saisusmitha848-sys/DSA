
public class LongestPositive {
    public static void main(String[] args) {
        int[] arr = {2, 3, -1, 4, 5, 6, -2, 7};
        int maxLength = 0;
        int start = 0;
        int end = 0;

        for(int i = 0; i < arr.length; i++){

            for(int j = i; j < arr.length; j++){

                boolean positive = true;

                for(int k = i; k <= j; k++){
                    if(arr[k] <= 0){
                        positive = false;
                        break;
                    }
                }

                if(positive && j - i + 1 > maxLength){
                    maxLength = j - i + 1;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Longest Length = " + maxLength);
        System.out.println("Starting Index = " + start);
        System.out.println("Ending Index = " + end);
    }
}

