
import java.util.*;

class App6 {
    public static void main(String[] args) {

        HashMap<String, Integer> marks = new HashMap<>();
        marks.put("Sai", 90);
        marks.put("Ravi", 75);
        marks.put("Ram", 85);
        marks.put("Sita", 60);

        marks.put("Ravi", 80);

        System.out.println("Sai Marks: " + marks.get("Sai"));

        int max = 0;
        String topper = "";

        int total = 0;

        for (Map.Entry<String, Integer> e : marks.entrySet()) {

            int m = e.getValue();
            total += m;

            if (m > max) {
                max = m;
                topper = e.getKey();
            }
        }

        System.out.println("Topper: " + topper);
        System.out.println("Highest Marks: " + max);
        System.out.println("Average: " + (total / marks.size()));
        System.out.println("Passed Students:");

        for (Map.Entry<String, Integer> e : marks.entrySet()) {
            if (e.getValue() >= 35) {
                System.out.println(e.getKey() + " " + e.getValue());
            }
        }
    }
}

