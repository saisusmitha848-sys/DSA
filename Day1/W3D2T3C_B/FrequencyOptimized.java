import java.util.HashMap;

class FrequencyOptimized {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 2, 4, 2};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Preprocessing
        for (int x : a) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        // Query
        int key = 2;

        System.out.println("Frequency = " +
            map.getOrDefault(key, 0));
    }
}
