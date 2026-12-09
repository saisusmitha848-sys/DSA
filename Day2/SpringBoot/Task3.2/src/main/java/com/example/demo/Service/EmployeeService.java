
package com.example.demo.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.example.demo.DAO.EmployeeDAO;
import com.example.demo.Model.Employee;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    // Add employee
    public Employee addEmployee(Employee e) {
        if (dao.emailExists(e.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }
        return dao.save(e);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return dao.getAll();
    }

    // Get employee by ID
    public Employee getEmployee(int id) {
        return dao.getById(id).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Employee ID not found"));
    }

    // Update employee
    public Employee updateEmployee(int id, Employee e) {
        Employee old = getEmployee(id);

        if (!old.getEmail().equals(e.getEmail())
                && dao.emailExists(e.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        e.setEmployeeId(id);
        return dao.save(e);
    }

    // Delete employee
    public String deleteEmployee(int id) {
        getEmployee(id);
        dao.delete(id);
        return "Employee deleted successfully";
    }

    // Search by department
    public List<Employee> getByDepartment(String dept) {
        return dao.getByDepartment(dept);
    }

    // Salary greater than 50000
    public List<Employee> getAbove50000() {
        return dao.getAbove50000();
    }

    // Update salary only
    public Employee updateSalary(int id, double salary) {
        Employee e = getEmployee(id);
        e.setSalary(salary);
        return dao.save(e);
    }
}

