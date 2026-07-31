package in.strike.FilterDemoApplication.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.strike.FilterDemoApplication.service.FilterService;

@RestController
@RequestMapping("/api/filter")
public class FilterController {
    public FilterController(FilterService filterService){
        this.filterService=filterService;
    }

    private FilterService filterService;

    @PostMapping
    public ResponseEntity<String> createStudennt(){
        System.out.println("Hello entering in  controller");
        String message=filterService.create();
        System.out.println("Hello exiting from controller");
        return ResponseEntity.ok(message);
    }
    
}
