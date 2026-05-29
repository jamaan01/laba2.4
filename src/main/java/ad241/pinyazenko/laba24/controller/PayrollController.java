package ad241.pinyazenko.laba24.controller;
import ad241.pinyazenko.laba24.model.*;
import ad241.pinyazenko.laba24.repository.EmployeeRepository;
import ad241.pinyazenko.laba24.service.PayrollService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payroll")
public class PayrollController {
    private final PayrollService payrollService;
    private final EmployeeRepository employeeRepository;

    public PayrollController(PayrollService payrollService, EmployeeRepository employeeRepository) {
        this.payrollService = payrollService;
        this.employeeRepository = employeeRepository;
    }

    @PostMapping("/calculate/{employeeId}")
    public Payroll calculate(@PathVariable Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow();
        return payrollService.calculateSalary(employee);
    }

    @GetMapping(value = "/export", produces = "text/csv")
    public ResponseEntity<String> exportCsv() {
        String csvData = payrollService.exportPayrollsToCsv();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"payrolls.csv\"")
                .body(csvData);
    }
}