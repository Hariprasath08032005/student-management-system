package com.hari.studentbackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hari.studentbackend.model.Student;
import com.hari.studentbackend.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    // Add Student
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Delete Student
    public void deleteStudent(String id) {
        repository.deleteById(id);
    }
    public Student updateStudent(String id, Student student) {
    student.setId(id);
    return repository.save(student);
}


}
