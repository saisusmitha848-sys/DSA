
class VotingOptimized {
    public static void main(String[] args) {
        int a[] = {2, 2, 1, 2, 3, 2, 2};
        int n = a.length;

        int candidate = 0, count = 0;

       
        for (int i = 0; i < n; i++) {
            if (count == 0) {
                candidate = a[i];
            }

            if (a[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

       
        count = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] == candidate) {
                count++;
            }
        }

        if (count > n / 2) {
            System.out.println("Majority Candidate: " + candidate);
        } else {
            System.out.println("No Majority Candidate");
        }
    }
}


//TC = O(N)
//SC = O(1)
