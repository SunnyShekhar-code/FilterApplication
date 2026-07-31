package in.strike.FilterDemoApplication.service;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

@Service
public class FilterService {

    public String create(){
        System.out.println("Hello from Service class");

        // throw new RuntimeErrorException(new InternalError("Some went wrong in service class"));
        return "Wow!! Student Created";
    }
    
}
