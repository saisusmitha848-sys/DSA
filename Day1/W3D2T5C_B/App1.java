
import java.util.*;

class Student {
    int id;
    String name, dept;
    int marks;

    Student(int id, String name, String dept, int marks) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " " + name + " " + dept + " " + marks);
    }
}

class App1 {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        
        list.add(new Student(101, "Sai", "CSE", 90));
        list.add(new Student(102, "Ravi", "ECE", 75));
        list.add(new Student(103, "Ram", "AIDS", 85));

        
        System.out.println("All Students:");
        for (Student s : list) {
            s.display();
        }

       
        int searchId = 102;
        for (Student s : list) {
            if (s.id == searchId) {
                System.out.println("\nStudent Found:");
                s.display();
            }
        }

       
        for (Student s : list) {
            if (s.id == 102) {
                s.marks = 95;
                System.out.println("\nMarks Updated Successfully");
            }
        }

       
        list.removeIf(s -> s.id == 103);
        System.out.println("\nStudent Deleted Successfully");

       
        System.out.println("\nStudents Scoring Above 80:");
        for (Student s : list) {
            if (s.marks > 80) {
                s.display();
            }
        }
    }
}

