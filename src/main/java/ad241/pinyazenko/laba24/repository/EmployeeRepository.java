package ad241.pinyazenko.laba24.repository;
import ad241.pinyazenko.laba24.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {}