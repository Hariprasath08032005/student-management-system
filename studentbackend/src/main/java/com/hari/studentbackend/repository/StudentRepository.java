package com.hari.studentbackend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.hari.studentbackend.model.Student;

public interface StudentRepository extends MongoRepository<Student, String> {

}
