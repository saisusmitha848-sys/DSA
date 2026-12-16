
public class MinAverage {
    public static void main(String[] args) {

        int[] arr = {1, 12, -5, -6, 50, 3};

        double minAvg = Double.POSITIVE_INFINITY;
        int start = 0;
        int end = 0;

        for(int i = 0; i < arr.length; i++){

            int sum = 0;

            for(int j = i; j < arr.length; j++){

                sum = sum + arr[j];

                double avg = (double) sum / (j - i + 1);

                if(avg < minAvg){
                    minAvg = avg;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Minimum Average = " + minAvg);
        System.out.println("Starting Index = " + start);
        System.out.println("Ending Index = " + end);
    }
}
