public class Salary1 {
    public static void main(String[] args) {
        int[] arr = {45000, 65000, 35000, 90000, 65000, 80000};

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int salary : arr) {
            if (salary > highest) {
                secondHighest = highest;
                highest = salary;
            } else if (salary < highest && salary > secondHighest) {
                secondHighest = salary;
            }
        }

        if (secondHighest == Integer.MIN_VALUE) {
            System.out.println("No second highest distinct salary");
        } else {
            System.out.println("Second Highest Salary: " + secondHighest);
        }
    }
}
// Time Complexity: O(N)
// Auxiliary Space: O(1)
