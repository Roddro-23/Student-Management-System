//package com.example.demo.service;
//
//public class StudentService {
//}
package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Student createStudent(Student student) {
        return repository.save(student);
    }

    // READ ALL
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // READ BY ID
    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    public Student updateStudent(Long id, Student updatedStudent) {
        return repository.findById(id).map(student -> {
            student.setName(updatedStudent.getName());
            student.setEmail(updatedStudent.getEmail());
            student.setAge(updatedStudent.getAge());
            return repository.save(student);
        }).orElse(null);
    }

    // DELETE
    public String deleteStudent(Long id) {
        repository.deleteById(id);
        return "Student deleted with id: " + id;
    }

    // DOUBLE AGE
    public Map<String, Object> getDoubleAge(Long id) {
        Student student = repository.findById(id).orElse(null);
        if (student == null) return null;

        Map<String, Object> result = new HashMap<>();
        result.put("name", student.getName());
        result.put("age", student.getAge());
        result.put("doubleAge", student.getAge() * 2);

        return result;
    }
}
