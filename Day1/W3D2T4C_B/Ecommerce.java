import java.util.*;
class Ecommerce {
    public static void main(String[] args) {

        int a[] = {101, 102, 103, 104, 102, 105, 103, 106};

        HashSet<Integer> hs = new HashSet<>();
        HashSet<Integer> dup = new HashSet<>();

        for (int i = 0; i < a.length; i++) {

            if (!hs.add(a[i])) {
                dup.add(a[i]);
            }
        }

        if (dup.isEmpty()) {
            System.out.println("No Duplicate Order IDs");
        }
        else {
            System.out.println("Duplicate Order IDs: " + dup);
        }
    }
}

