
class Main7 {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 40, 50};
        int k = 30;
        boolean found = false;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == k) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Element Found");
        } else {
            System.out.println("Element Not Found");
        }
    }
}
