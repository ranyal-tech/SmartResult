package com.smartresult.controller;

import com.smartresult.entities.Mark;
import com.smartresult.entities.Student;
import com.smartresult.payload.StudentForm;
import com.smartresult.service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/results")
public class ResultController {

    @Autowired
    private ResultService resultService;
    @RequestMapping("/input")
    public String viewResult(){

        return "view_result";

    }

    @RequestMapping("/view")
    public String getResult(){

        return "result_data";
    }

    @RequestMapping("/add")
    public String addResult(Model model){

        StudentForm studentForm=new StudentForm();
        model.addAttribute("studentForm", studentForm);
        return "add_result";

    }

    @RequestMapping(value="/process-form", method = RequestMethod.POST)
    public String saveResult(@ModelAttribute StudentForm studentForm,
                             Model model){

       String studentId=resultService.save(studentForm);
       model.addAttribute("studentId",studentId);
        return "result_success";
    }

    @RequestMapping(value= "/view-result", method=RequestMethod.POST)
    public String viewResultByRollNumber(@RequestParam("rollNumber" )String rollNumber, Model model){

        Student student=resultService.getResultByRollNumber(rollNumber);

        if(student == null){
            return "result_not_found";
        }
        else{

            double totalMarks=0;
            double totalMaxMarks=0;

            for(Mark mark:student.getMarkList()){
                totalMarks+=mark.getMarks();
                totalMaxMarks+=mark.getMaxMarks();
            }

            double percentage=(totalMarks / totalMaxMarks) * 100;
            String overallGrade;
            if (percentage >= 90) overallGrade = "A+";
            else if (percentage >= 80) overallGrade = "A";
            else if (percentage >= 70) overallGrade = "B";
            else if (percentage >= 60) overallGrade = "C";
            else if (percentage >= 50) overallGrade = "D";
            else if (percentage >= 40) overallGrade = "E";
            else overallGrade = "F";

            model.addAttribute("student", student);
            model.addAttribute("marks", student.getMarkList());
            model.addAttribute("total",Double.valueOf(totalMarks).intValue());
            model.addAttribute("maxTotal", Double.valueOf(totalMaxMarks).intValue());
            model.addAttribute("percentage", String.format("%.2f",percentage));
            model.addAttribute("overallGrade",overallGrade);
            return "result_data";
        }

    }
}
