package in.strike.FilterDemoApplication.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.strike.FilterDemoApplication.Student;
import in.strike.FilterDemoApplication.service.FilterService;

@RestController
@RequestMapping("/api/filter")
public class FilterController {
    public FilterController(FilterService filterService){
        this.filterService=filterService;
    }

    private FilterService filterService;

    @PostMapping
    public ResponseEntity<String> createStudennt(@RequestBody Student student){
        System.out.println("Hello entering in  controller");
        String message=filterService.create(student);
        System.out.println("Hello exiting from controller");
        return ResponseEntity.ok(message);
    }
    
}
