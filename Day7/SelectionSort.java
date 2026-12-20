public class SelectionSort {
    public static void main (String [] args) {
        int [] arr = {64,25,12,22,11};
         
        int n = arr.length;

        for(int i = 0; i < n - 1; i++){
            int minindex = 1;

            for(int j = i + 1; j < n; j++) {
                if(arr[j] < arr[minindex]) {
                    minindex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minindex];
            arr[minindex] = temp;
        }
        for(int num : arr) {
            System.out.println(num + " ");
        }

    }
}
