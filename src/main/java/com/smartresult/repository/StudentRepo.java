package com.smartresult.repository;

import com.smartresult.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,String> {

    Student findByRollNumber(String rollNumber);
}
