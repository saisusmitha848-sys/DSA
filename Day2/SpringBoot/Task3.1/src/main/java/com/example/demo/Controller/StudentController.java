
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.Model.Student;
import com.example.demo.Service.StudentService;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // POST - Add student
    @PostMapping
    public Student addStudent(@RequestBody Student s) {
        return service.addStudent(s);
    }

    // GET - All students
    @GetMapping
    public List<Student> getAll() {
        return service.getAllStudents();
    }

    // GET - Student by ID
    @GetMapping("/{id}")
    public Student getById(@PathVariable int id) {
        return service.getStudent(id);
    }

    // PUT - Update student
    @PutMapping("/{id}")
    public Student update(@PathVariable int id,
                          @RequestBody Student s) {
        return service.updateStudent(id, s);
    }

    // DELETE - Delete student
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return service.deleteStudent(id);
    }

    // Search by department
    @GetMapping("/department/{dept}")
    public List<Student> getByDepartment(
            @PathVariable String dept) {
        return service.getByDepartment(dept);
    }

    // Students percentage above 75
    @GetMapping("/above75")
    public List<Student> getAbove75() {
        return service.getAbove75();
    }
}

