class Hospital {
    public static void main(String[] args) {

        int a[] = {101, 105, 110, 115, 120, 125};
        int key = 115;

        int low = 0;
        int high = a.length - 1;
        int found = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (a[mid] == key) {
                found = mid;
                break;
            }
            else if (key > a[mid]) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        if (found != -1) {
            System.out.println("Patient ID Found");
            System.out.println("Index: " + found);
        }
        else {
            System.out.println("Patient ID Not Found");
        }
    }
}
