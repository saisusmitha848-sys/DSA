
import java.util.*;

class App5 {
    public static void main(String[] args) {

       HashMap<Integer, String> emp = new HashMap<>();

        emp.put(101, "Sai-60000");
        emp.put(102, "Ravi-40000");
        emp.put(103, "Ram-70000");

        int id = 101;

        System.out.println("Employee: " + emp.get(id));

        emp.put(102, "Ravi-55000");

        emp.remove(103);

        System.out.println("Employees earning above 50000:");

        for (Map.Entry<Integer, String> e : emp.entrySet()) {
            String value = e.getValue();
            String name = value.split("-")[0];
            int salary = Integer.parseInt(value.split("-")[1]);

            if (salary > 50000) {
                System.out.println(e.getKey() + " " + name + " " + salary);
            }
        }
    }
}
