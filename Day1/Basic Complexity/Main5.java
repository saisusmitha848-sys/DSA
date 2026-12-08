public class Main5 {
 
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int search = 30;
        int found = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == search) {
                System.out.println("Element Found at Index: " + i);
                found = 1;
                break;
            }
        }

        if (found == 0) {
            System.out.println("Element Not Found");
        }
    }
}

