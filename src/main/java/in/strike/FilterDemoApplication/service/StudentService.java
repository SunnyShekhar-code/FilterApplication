package in.strike.FilterDemoApplication.service;

import org.springframework.stereotype.Component;

import in.strike.FilterDemoApplication.dto.ResponseDto;
import in.strike.FilterDemoApplication.model.Student;

@Component
public class StudentService {

    public ResponseDto registerStudent(Student student){

        ResponseDto response= new ResponseDto();
        response.setName(student.getName());
        response.setEmail(student.getEmail());
        return response;
    }
    
}
