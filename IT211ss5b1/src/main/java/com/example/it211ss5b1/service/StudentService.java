package com.example.it211ss5b1.service;

import com.example.it211ss5b1.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public StudentService() {
        students.add(new Student(1L, "Nguyen Van A", 20));
        students.add(new Student(2L, "Tran Thi B", 21));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }
}