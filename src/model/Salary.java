
package model;

public class Salary {

    private int salaryId;
    private int employeeId;
    private int payMonth;
    private int payYear;

    private double basicSalary;
    private double allowances;
    private double deductions;
    private double grossSalary;
    private double netSalary;

    private String generatedDate;

    public Salary(int employeeId, int payMonth, int payYear,
                  double basicSalary, double allowances,
                  double deductions, double grossSalary,
                  double netSalary, String generatedDate) {

        this.employeeId = employeeId;
        this.payMonth = payMonth;
        this.payYear = payYear;
        this.basicSalary = basicSalary;
        this.allowances = allowances;
        this.deductions = deductions;
        this.grossSalary = grossSalary;
        this.netSalary = netSalary;
        this.generatedDate = generatedDate;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getPayMonth() {
        return payMonth;
    }

    public int getPayYear() {
        return payYear;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getAllowances() {
        return allowances;
    }

    public double getDeductions() {
        return deductions;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public String getGeneratedDate() {
        return generatedDate;
    }
}
