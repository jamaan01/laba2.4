package ad241.pinyazenko.laba24.repository;

import ad241.pinyazenko.laba24.model.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {
}