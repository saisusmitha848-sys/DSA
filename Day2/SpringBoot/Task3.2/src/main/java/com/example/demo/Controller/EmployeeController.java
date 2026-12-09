
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.Model.Employee;
import com.example.demo.Service.EmployeeService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // POST - Add employee
    @PostMapping
    public Employee add(@RequestBody Employee e) {
        return service.addEmployee(e);
    }

    // GET - All employees
    @GetMapping
    public List<Employee> getAll() {
        return service.getAllEmployees();
    }

    // GET - Employee by ID
    @GetMapping("/{id}")
    public Employee getById(@PathVariable int id) {
        return service.getEmployee(id);
    }

    // PUT - Update employee
    @PutMapping("/{id}")
    public Employee update(@PathVariable int id,
                           @RequestBody Employee e) {
        return service.updateEmployee(id, e);
    }

    // DELETE - Employee
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return service.deleteEmployee(id);
    }

    // Search by department
    @GetMapping("/department/{dept}")
    public List<Employee> getByDepartment(
            @PathVariable String dept) {
        return service.getByDepartment(dept);
    }

    // Salary above 50000
    @GetMapping("/above50000")
    public List<Employee> getAbove50000() {
        return service.getAbove50000();
    }

    // Update salary
    @PatchMapping("/{id}/salary")
    public Employee updateSalary(@PathVariable int id,
                                 @RequestBody Map<String, Double> data) {
        return service.updateSalary(id, data.get("salary"));
    }
}

