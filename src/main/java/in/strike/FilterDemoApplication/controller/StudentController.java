package in.strike.FilterDemoApplication.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.strike.FilterDemoApplication.dto.ResponseDto;
import in.strike.FilterDemoApplication.model.Student;
import in.strike.FilterDemoApplication.service.StudentService;

@RestController
@RequestMapping("/api/filter")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping
    public ResponseEntity<ResponseDto> createStudent(@RequestBody Student student){
        ResponseDto response= studentService.registerStudent(student);
        return ResponseEntity.ok(response);
    }


    

    
    
}
