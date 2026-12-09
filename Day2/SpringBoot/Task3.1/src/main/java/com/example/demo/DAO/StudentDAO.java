
package com.example.demo.DAO;

import org.springframework.stereotype.Repository;
import com.example.demo.Model.Student;
import com.example.demo.Repository.StudentRepository;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentDAO {

    private final StudentRepository repo;

    public StudentDAO(StudentRepository repo) {
        this.repo = repo;
    }

    public Student save(Student s) {
        return repo.save(s);
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Optional<Student> getById(int id) {
        return repo.findById(id);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

    public boolean emailExists(String email) {
        return repo.existsByEmail(email);
    }

    public List<Student> getByDepartment(String dept) {
        return repo.findByDepartment(dept);
    }

    public List<Student> getAbove75() {
        return repo.findByPercentageGreaterThan(75);
    }
}

