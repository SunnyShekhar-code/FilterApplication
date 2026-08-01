package in.strike.FilterDemoApplication.service;

import org.springframework.stereotype.Component;

import in.strike.FilterDemoApplication.model.Student;

@Component
public class StudentService {

    public String registerStudent(Student student){
        System.out.println(student.getName());
        System.out.println(student.getEmail());
        return "Student record created";
    }
    
}
