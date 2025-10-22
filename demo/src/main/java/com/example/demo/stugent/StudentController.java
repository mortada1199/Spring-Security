package com.example.demo.stugent;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("api/v1/students")
public class StudentController {

    private static final List<Student> STUDENTS = Arrays.asList(
            new Student(1,"ali"),
            new Student(2,"mohamed"),
            new Student(3,"khalid")
    );

    @GetMapping(path = "{studentId}")
    public Student getStudent(@PathVariable("studentId") Integer studentId){
      return STUDENTS.stream().filter(student -> studentId.equals(student.getStudentId())).findFirst()
              .orElseThrow(()->new IllegalStateException("Student"+ studentId +"does not exist"));
    }
}
