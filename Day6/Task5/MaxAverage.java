
public class MaxAverage {
    public static void main(String[] args) {

        int[] arr = {1, 12, -5, -6, 50, 3};

        double maxAvg = Double.NEGATIVE_INFINITY;
        int start = 0;
        int end = 0;

        for(int i = 0; i < arr.length; i++){

            int sum = 0;

            for(int j = i; j < arr.length; j++){

                sum = sum + arr[j];

                double avg = (double) sum / (j - i + 1);

                if(avg > maxAvg){
                    maxAvg = avg;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Average = " + maxAvg);
        System.out.println("Starting Index = " + start);
        System.out.println("Ending Index = " + end);
    }
}
