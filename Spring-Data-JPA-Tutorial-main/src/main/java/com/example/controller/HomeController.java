package com.example.controller;


import com.example.entity.Course;
import com.example.entity.Student;
import com.example.repository.CourseRepository;
import com.example.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HomeController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping("/findByFirstNameContains/{value}")
    public List<Student> findByFirstNameContains(@PathVariable
                                                     String value) {
        return studentRepository.findByFirstNameContaining(value);
    }

    @GetMapping("/findByFirstName/{firstName}")
    public List<Student> findByFirstName(@PathVariable String firstName) {
        return studentRepository.findByFirstName(firstName);
    }

    @GetMapping("/getAll")
    public List<Student> getStudents() {

        return studentRepository.findAll();
    }

    @GetMapping("/get/{id}")
    public Student getStudent(@PathVariable Long id) {

        return studentRepository.findById(id).get();
    }

    @PostMapping("/save")
    public Student saveStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @PutMapping("/update")
    public Student updateStudent(@RequestBody Student student) {

        return studentRepository.save(student);
    }

    @DeleteMapping("/deleteStudent/{id}")
    public void deleteStudent(@PathVariable Long id) {

        studentRepository.deleteById(id);
    }

    @DeleteMapping("/deleteAll")
    public void deleteAllStudents() {

        studentRepository.deleteAll();
    }

    @GetMapping("/getAllCourses")
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
}
