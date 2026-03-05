package Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import Entity.Grievance;

public interface GrievanceRepository extends JpaRepository<Grievance,Long>{

    @Query("SELECT g from Grievance g GROUP BY g.category")
    public List<Grievance> getByCategory(String category);

    @Query("SELECT g from Grievance g WHERE g.employee.employeeName = :employeeName")
    public List<Grievance>getByEmployee(@Param(value = "employeeName") String employeeName);
    
}
