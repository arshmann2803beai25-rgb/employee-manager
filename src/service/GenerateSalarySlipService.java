
package service;

import dao.GenerateSalarySlipDAO;
import model.Salary;

public class GenerateSalarySlipService {

    private GenerateSalarySlipDAO salarySlipDAO;

    public GenerateSalarySlipService() {
        salarySlipDAO = new GenerateSalarySlipDAO();
    }

    public Salary generateSalarySlip(int employeeId, int month, int year) {

        if (employeeId <= 0) {
            System.out.println("Invalid employee ID!");
            return null;
        }

        if (month < 1 || month > 12) {
            System.out.println("Invalid month!");
            return null;
        }

        if (year < 2000 || year > 2100) {
            System.out.println("Invalid year!");
            return null;
        }

        Salary salary = salarySlipDAO.getSalarySlip(
            employeeId,
            month,
            year
        );

        if (salary == null) {
            System.out.println("No salary record found for this employee and period!");
            return null;
        }

        return salary;
    }
}
