package com.example.BasicMockito.service;

import com.example.BasicMockito.entity.Student;
import com.example.BasicMockito.repository.StudentRepository;

public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student addStudent(Student student) {
        return repo.save(student);
    }

    public String getStudentName(Long id) {
        Student s = repo.findById(id);
        return s.getName();
    }
}