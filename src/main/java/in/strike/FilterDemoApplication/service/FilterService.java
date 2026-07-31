package in.strike.FilterDemoApplication.service;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import in.strike.FilterDemoApplication.Student;

@Service
public class FilterService {

    public String create(Student student){
        System.out.println("Hello from Service class");
        System.out.println(student.getName());
        System.out.println(student.getEmail());

        try{
            Thread.sleep(2000);
        }catch(Exception e){}

        // throw new RuntimeErrorException(new InternalError("Some went wrong in service class"));
        return "Wow!! Student Created";
    }
    
}
