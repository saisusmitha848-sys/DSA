
public class EvenSubarray {
    public static void main(String[] args) {
        int[] arr = {3, 4, 5};

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){

                int sum = 0;

                for(int k = i; k <= j; k++){
                    sum = sum + arr[k];
                }

                if(sum % 2 == 0){
                    for(int k = i; k <= j; k++){
                        System.out.print(arr[k] + " ");
                    }
                    System.out.println(" Sum = " + sum);
                }
            }
        }
    }
}
