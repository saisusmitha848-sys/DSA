import java.util.HashSet;

class DuplicateOptimized {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4, 2};
        HashSet<Integer> set = new HashSet<>();
        boolean found = false;

        for (int x : a) {
            if (!set.add(x)) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Duplicates Found");
        else
            System.out.println("No Duplicates");
    }
}
