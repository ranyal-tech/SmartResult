package com.smartresult.service;

import com.smartresult.entities.Mark;
import com.smartresult.entities.Student;
import com.smartresult.payload.StudentForm;
import com.smartresult.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ResultService {

    @Autowired
    private StudentRepo studentRepo;
    public String save(StudentForm studentForm){

        Student student=new Student();
        student.setId(UUID.randomUUID().toString());
        student.setName(studentForm.getName());
        student.setEmail(studentForm.getEmail());
        student.setRollNumber(studentForm.getRollNumber());
        student.setSchoolName(studentForm.getSchoolName());
        student.setDob(studentForm.getDob());
        student.setGender(studentForm.getGender());

       List<Mark> marksList= studentForm.getMarks().stream().map(markForm->
        {
            Mark mark =new Mark();
        mark.setMarks(markForm.getMarks());
        mark.setMaxMarks(markForm.getMaxMarks());
        mark.setGrade(markForm.getGrade());
        mark.setSubject(markForm.getSubject());
        mark.setRemarks(markForm.getRemark());
        mark.setStudent(student);
        return mark;
        }).toList();


       student.setMarkList(marksList);

     Student savedStudent=  studentRepo.save(student);
        System.out.println("Student add with id:"+ savedStudent.getId());

        return savedStudent.getId();
    }

    public Student getResultByRollNumber(String rollNumber){
        return studentRepo.findByRollNumber(rollNumber);
    }
}
