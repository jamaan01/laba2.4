package ad241.pinyazenko.laba24;

import ad241.pinyazenko.laba24.model.Employee;
import ad241.pinyazenko.laba24.model.Payroll;
import ad241.pinyazenko.laba24.repository.PayrollRepository;
import ad241.pinyazenko.laba24.service.PayrollService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class PayrollExportTest {

    @MockBean
    private PayrollRepository payrollRepository;

    @Autowired
    private PayrollService payrollService;

    @Autowired
    private MockMvc mockMvc;


    @Test
    void testCsvContainsCorrectHeaders() {
        when(payrollRepository.findAll()).thenReturn(Collections.emptyList());
        String csv = payrollService.exportPayrollsToCsv();
        assertTrue(csv.startsWith("EmployeeName,GrossSalary,TaxAmount,NetSalary,PaymentDate"));
    }

    @Test
    void testAllRecordsMappedCorrectly() {
        Payroll payroll = createMockPayroll();
        when(payrollRepository.findAll()).thenReturn(List.of(payroll));

        String csv = payrollService.exportPayrollsToCsv();

        assertTrue(csv.contains("John Doe"), "CSV does not contain John Doe. Actual: " + csv);
        assertTrue(csv.contains("1000.00"));
    }

    @Test
    void testNumericValuesFormatting() {
        Payroll payroll = createMockPayroll();
        when(payrollRepository.findAll()).thenReturn(List.of(payroll));

        String csv = payrollService.exportPayrollsToCsv();
        assertTrue(csv.contains("1000.00,200.00,800.00"));
    }

    @Test
    void testEmptyListReturnsValidCsv() {
        when(payrollRepository.findAll()).thenReturn(Collections.emptyList());
        String csv = payrollService.exportPayrollsToCsv();
        assertEquals("EmployeeName,GrossSalary,TaxAmount,NetSalary,PaymentDate\n", csv);
    }

    @Test
    void testAccessDeniedForUnauthorizedUsers() throws Exception {
        mockMvc.perform(get("/api/payroll/export"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testAccessGrantedForAdmin() throws Exception {
        mockMvc.perform(get("/api/payroll/export"))
                .andExpect(status().isOk());
    }

    private Payroll createMockPayroll() {
        Employee emp = new Employee();
        emp.setFirstName("John");
        emp.setLastName("Doe");

        Payroll payroll = new Payroll();
        payroll.setEmployee(emp);
        payroll.setGrossSalary(1000.0);
        payroll.setTaxAmount(200.0);
        payroll.setNetSalary(800.0);
        payroll.setPaymentDate(LocalDate.now());
        return payroll;
    }
}