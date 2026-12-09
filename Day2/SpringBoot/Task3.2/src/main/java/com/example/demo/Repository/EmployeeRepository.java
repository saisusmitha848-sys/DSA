
package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.Employee;
import java.util.List;

public interface EmployeeRepository
        extends JpaRepository<Employee, Integer> {

    boolean existsByEmail(String email);

    List<Employee> findByDepartment(String department);

    List<Employee> findBySalaryGreaterThan(double salary);
}

