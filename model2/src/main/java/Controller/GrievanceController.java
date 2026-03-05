package Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Entity.Grievance;
import Service.GrievanceService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/grievances")
public class GrievanceController {
    @Autowired
    GrievanceService grievanceService;

    @PostMapping
    public Grievance save(@RequestBody Grievance grievance) {
        //TODO: process POST request
        
        return grievanceService.save(grievance);
    }

    @GetMapping("/{id}")
    public Grievance getById(@PathVariable Long id) {
        return grievanceService.getById(id);
    }
    @PutMapping("/{id}")
    public Grievance update(@PathVariable Long id, @RequestBody Grievance grievance) {
        //TODO: process PUT request
        
        return grievanceService.update(id, grievance);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        grievanceService.delete(id);
    }
    @GetMapping("/getByCategory/{category}")
    public List <Grievance> getByCategory(@RequestParam String category) {
        return grievanceService.getByCategory(category);
    }
    @GetMapping("/getByEmployee/{employeeName}")
    public List<Grievance> getByEmployeeName(@RequestParam String employeeName) {
        return grievanceService.getByEmployee(employeeName);
    }
    
    
    
    
    
}
