package com.learning.aws_rds.controllers;

import com.learning.aws_rds.dtos.Student;
import com.learning.aws_rds.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/students")
    public List<Student> getAllStudents(){

        // fetch all the students
        return studentRepository.getAllStudents();
    }

    @PostMapping("/students")
    public String saveStudents(@RequestBody Student student){
        int i = studentRepository.saveStudent(student.id(), student.name());
        return i==1? "Student saved" : "Student not saved ";
    }
}
