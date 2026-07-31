package in.strike.FilterDemoApplication.service;

import org.springframework.stereotype.Service;

@Service
public class FilterService {

    public String create(){
        System.out.println("Hello from Service class");
        return "Wow!! Student Created";
    }
    
}
