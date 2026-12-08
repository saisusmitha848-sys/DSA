class DuplicateBrute {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4, 2};
        boolean found = false;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    found = true;
                    break;
                }
            }
        }

        if (found)
            System.out.println("Duplicates Found");
        else
            System.out.println("No Duplicates");
    }
}
