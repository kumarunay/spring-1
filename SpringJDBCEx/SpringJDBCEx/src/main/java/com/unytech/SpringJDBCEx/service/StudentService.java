package com.unytech.SpringJDBCEx.service;

import com.unytech.SpringJDBCEx.repo.StudentRepo;
import com.unytech.SpringJDBCEx.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepo repo;

    public StudentRepo getRepo() {
        return repo;
    }

    @Autowired
    public void setRepo(StudentRepo repo) {
        this.repo = repo;
    }

    public void addStudent(Student st) {
        repo.save(st);
    }

    public List<Student> getStudent() {
        return repo.findAll();
    }
}
