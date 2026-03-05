package Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Entity.LnTEmployee;
import Exception.ResourceNotFoundException;
import Repository.LnTEmployeeRepository;

@Service
public class LnTEmployeeService {

    @Autowired
    LnTEmployeeRepository lnTEmployeeRepository;

    public LnTEmployee save(LnTEmployee employee){
        return lnTEmployeeRepository.save(employee);
    }
    public LnTEmployee getById(Long id){
        return lnTEmployeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found"));
    }
    public LnTEmployee update(Long id, LnTEmployee updated){
        LnTEmployee emp=lnTEmployeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found"));
        emp.setContactNumber(updated.getContactNumber());
        emp.setEmployeeName(updated.getEmployeeName());
        emp.setGrievance(updated.getGrievance());
        emp.setManagerName(updated.getManagerName());
        return lnTEmployeeRepository.save(emp);
    }
    public void delete(Long id){
        lnTEmployeeRepository.deleteById(id);
    }
    
}
