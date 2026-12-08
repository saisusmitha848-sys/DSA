import java.util.HashSet;

class IntersectionOptimized {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4};
        int b[] = {3, 4, 5, 6};

        HashSet<Integer> set = new HashSet<>();

        for (int x : a) {
            set.add(x);
        }

        HashSet<Integer> result = new HashSet<>();

        for (int x : b) {
            if (set.contains(x)) {
                result.add(x);
            }
        }

        System.out.println("Intersection: " + result);
    }
}
