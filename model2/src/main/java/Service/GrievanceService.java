package Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Entity.Grievance;
import Exception.ResourceNotFoundException;
import Repository.GrievanceRepository;

@Service
public class GrievanceService {
    @Autowired
    GrievanceRepository grievanceRepository;

    public Grievance save(Grievance grievance){
        return grievanceRepository.save(grievance);
    }
    public Grievance getById(Long id){
        return grievanceRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Grievance not Found"));
    }
    public Grievance update(Long id, Grievance updated){
        Grievance g=grievanceRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Grievance not Found"));
        g.setCategory(updated.getCategory());
        g.setDescription(updated.getDescription());
        g.setEmployee(updated.getEmployee());
        g.setRaisedDate(updated.getRaisedDate());
        g.setTitle(updated.getTitle());
        return grievanceRepository.save(g);
    }
    public void delete (Long id){
        grievanceRepository.deleteById(id);
    }
    public List<Grievance> getByCategory(String category){
        return grievanceRepository.getByCategory(category);
    }
    public List<Grievance> getByEmployee(String employeeName){
        return grievanceRepository.getByEmployee(employeeName);
    }
    
}
