package com.example.BasicMockito.repository;

import com.example.BasicMockito.entity.Student;

public interface StudentRepository {
    Student save(Student student);
    Student findById(Long id);
}