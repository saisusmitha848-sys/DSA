import java.util.HashMap;

class RepeatingOptimized {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 20, 10};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int x : a) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        boolean found = false;

        for (int x : a) {
            if (map.get(x) > 1) {
                System.out.println("First Repeating = " + x);
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("No Repeating Element");
    }
}
