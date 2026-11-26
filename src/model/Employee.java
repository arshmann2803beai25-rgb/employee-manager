package model;

public class Employee {

    private int employeeId;
    private String employeeName;
    private String email;
    private String phone;
    private String department;
    private String designation;
    private String joiningDate;
    private double basicSalary;

    public Employee(int employeeId, String employeeName,
                    String email, String phone,
                    String department, String designation,
                    String joiningDate, double basicSalary) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.designation = designation;
        this.joiningDate = joiningDate;
        this.basicSalary = basicSalary;
    }
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public String getJoiningDate() {
        return joiningDate;
    }

    public double getBasicSalary() {
        return basicSalary;
    }
}
