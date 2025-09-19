package com.example.test.controller;

import com.example.test.entity.Student;
import com.example.test.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public Student create(@RequestBody Student student) {
        return repository.save(student);
    }

    // READ (all)
    @GetMapping
    public List<Student> getAll() {
        return repository.findAll();
    }

    // READ (by id)
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student student) {
        return repository.findById(id)
                .map(s -> {
                    s.setName(student.getName());
                    s.setAge(student.getAge());
                    return repository.save(s);
                })
                .orElse(null);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}