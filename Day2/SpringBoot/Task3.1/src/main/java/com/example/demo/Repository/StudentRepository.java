
package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.Student;
import java.util.List;

public interface StudentRepository
        extends JpaRepository<Student, Integer> {

    boolean existsByEmail(String email);

    List<Student> findByDepartment(String department);

    List<Student> findByPercentageGreaterThan(double percentage);
}
