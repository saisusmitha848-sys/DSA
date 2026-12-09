
package com.example.demo.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Model.Student;
import java.util.List;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    // Add student
    public Student addStudent(Student s) {
        if (dao.emailExists(s.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already registered");
        }
        return dao.save(s);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return dao.getAll();
    }

    // Get student by ID
    public Student getStudent(int id) {
        return dao.getById(id).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Student ID not found"));
    }

    // Update student
    public Student updateStudent(int id, Student s) {
        Student old = getStudent(id);

        if (!old.getEmail().equals(s.getEmail())
                && dao.emailExists(s.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already registered");
        }

        s.setStudentId(id);
        return dao.save(s);
    }

    // Delete student
    public String deleteStudent(int id) {
        getStudent(id);
        dao.delete(id);
        return "Student deleted successfully";
    }

    // Search by department
    public List<Student> getByDepartment(String dept) {
        return dao.getByDepartment(dept);
    }

    // Percentage greater than 75
    public List<Student> getAbove75() {
        return dao.getAbove75();
    }
}
