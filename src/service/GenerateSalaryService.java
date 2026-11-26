
package service;

import dao.GenerateSalaryDAO;
import model.Salary;

import java.time.LocalDate;

public class GenerateSalaryService {

    private GenerateSalaryDAO salaryDAO;

    public GenerateSalaryService() {
        salaryDAO = new GenerateSalaryDAO();
    }

    public boolean generateSalary(int employeeId, int month,
                                  int year, double allowances,
                                  double deductions) {

        if (employeeId <= 0) {
            System.out.println("Invalid employee ID!");
            return false;
        }

        if (month < 1 || month > 12) {
            System.out.println("Invalid month!");
            return false;
        }

        if (year < 2000 || year > 2100) {
            System.out.println("Invalid year!");
            return false;
        }

        if (allowances < 0 || deductions < 0) {
            System.out.println("Allowances and deductions cannot be negative!");
            return false;
        }

        double basicSalary = salaryDAO.getBasicSalary(employeeId);

        if (basicSalary < 0) {
            System.out.println("Employee not found or salary retrieval failed!");
            return false;
        }

        double grossSalary = basicSalary + allowances;
        double netSalary = grossSalary - deductions;

        if (netSalary < 0) {
            System.out.println("Deductions cannot exceed gross salary!");
            return false;
        }

        Salary salary = new Salary(
            employeeId,
            month,
            year,
            basicSalary,
            allowances,
            deductions,
            grossSalary,
            netSalary,
            LocalDate.now().toString()
        );

        return salaryDAO.saveSalary(salary);
    }
}
