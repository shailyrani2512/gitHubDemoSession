package Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Entity.LnTEmployee;

public interface LnTEmployeeRepository extends JpaRepository<LnTEmployee,Long>{
    
}
