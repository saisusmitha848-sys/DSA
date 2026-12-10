public class Equilibrium1 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 2, 2};
        int totalsum = 0;
        for(int num:arr){
            totalsum += num;
        }
        int leftsum = 0;
        for(int i=0;i<arr.length;i++){
            int rightsum = totalsum-leftsum-arr[i];
            if(leftsum == rightsum){
                System.out.println(i);
                return;
            }

            leftsum+=arr[i];
        }
        System.out.println("No equilibrium index");

        }
    }