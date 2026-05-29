package ad241.pinyazenko.laba24.service;

import ad241.pinyazenko.laba24.model.*;
import ad241.pinyazenko.laba24.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

@Service
public class PayrollService {

    private final PayrollRepository payrollRepository;
    private final TaxRateRepository taxRateRepository;

    public PayrollService(PayrollRepository payrollRepository, TaxRateRepository taxRateRepository) {
        this.payrollRepository = payrollRepository;
        this.taxRateRepository = taxRateRepository;
    }

    public Payroll calculateSalary(Employee employee) {
        Double gross = employee.getBaseSalary();
        TaxRate taxRate = taxRateRepository.findAll().get(0);
        Double tax = gross * taxRate.getRate();
        Double net = gross - tax;

        Payroll payroll = new Payroll();
        payroll.setEmployee(employee);
        payroll.setGrossSalary(gross);
        payroll.setTaxAmount(tax);
        payroll.setNetSalary(net);
        payroll.setPaymentDate(LocalDate.now());

        return payrollRepository.save(payroll);
    }

    public String exportPayrollsToCsv() {
        List<Payroll> payrolls = payrollRepository.findAll();
        StringBuilder csvBuilder = new StringBuilder();

        csvBuilder.append("EmployeeName,GrossSalary,TaxAmount,NetSalary,PaymentDate\n");

        if (payrolls.isEmpty()) {
            return csvBuilder.toString();
        }

        for (Payroll p : payrolls) {
            String employeeName = p.getEmployee().getFirstName() + " " + p.getEmployee().getLastName();

            csvBuilder.append(String.format(Locale.US, "%s,%.2f,%.2f,%.2f,%s\n",
                    employeeName,
                    p.getGrossSalary(),
                    p.getTaxAmount(),
                    p.getNetSalary(),
                    p.getPaymentDate().toString()
            ));
        }
        return csvBuilder.toString();
    }
}