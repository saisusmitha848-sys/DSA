import java.util.HashSet;

public class Duplicate1 {
    public static void main(String[] args) {
        int[] arr = {101, 205, 301, 205, 405, 101, 501};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int id : arr) {
            if (!seen.add(id)) {
                duplicates.add(id);
            }
        }

        System.out.println("Duplicate IDs: " + duplicates);
    }
}

// Average Time Complexity: O(N)
// Auxiliary Space: O(N)