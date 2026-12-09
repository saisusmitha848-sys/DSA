
package com.example.demo.DAO;

import org.springframework.stereotype.Repository;
import com.example.demo.Model.Employee;
import com.example.demo.Repository.EmployeeRepository;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDAO {

    private final EmployeeRepository repo;

    public EmployeeDAO(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee save(Employee e) {
        return repo.save(e);
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Optional<Employee> getById(int id) {
        return repo.findById(id);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

    public boolean emailExists(String email) {
        return repo.existsByEmail(email);
    }

    public List<Employee> getByDepartment(String dept) {
        return repo.findByDepartment(dept);
    }

    public List<Employee> getAbove50000() {
        return repo.findBySalaryGreaterThan(50000);
    }
}

