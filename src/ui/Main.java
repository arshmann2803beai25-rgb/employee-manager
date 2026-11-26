
package ui;

import java.util.Scanner;
import java.util.ArrayList;

import model.Employee;
import model.Salary;

import service.AddEmployeeService;
import service.DeleteEmployeeService;
import service.UpdateEmployeeService;
import service.GenerateSalaryService;
import service.ViewSalaryRecordsService;
import service.GenerateSalarySlipService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AddEmployeeService addService = new AddEmployeeService();
        DeleteEmployeeService deleteService = new DeleteEmployeeService();
        UpdateEmployeeService updateService = new UpdateEmployeeService();
        GenerateSalaryService salaryService = new GenerateSalaryService();

        ViewSalaryRecordsService viewSalaryService =
                new ViewSalaryRecordsService();

        GenerateSalarySlipService salarySlipService =
                new GenerateSalarySlipService();

        while (true) {

            System.out.println("\n===== EMPLOYEE PAYROLL SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Delete Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Generate Salary");
            System.out.println("5. View Salary Records");
            System.out.println("6. Generate Salary Slip");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n--- ADD EMPLOYEE ---");

                    System.out.print("Enter employee name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Enter joining date (YYYY-MM-DD): ");
                    String joiningDate = sc.nextLine();

                    System.out.print("Enter basic salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    Employee employee = new Employee(
                        0,
                        name,
                        email,
                        phone,
                        department,
                        designation,
                        joiningDate,
                        salary
                    );

                    boolean added = addService.addEmployee(employee);

                    if (added) {
                        System.out.println("Employee added successfully!");
                    } else {
                        System.out.println("Failed to add employee.");
                    }

                    break;

                case 2:

                    System.out.println("\n--- DELETE EMPLOYEE ---");

                    System.out.print("Enter employee ID to delete: ");
                    int employeeId = sc.nextInt();
                    sc.nextLine();

                    boolean deleted = deleteService.deleteEmployee(employeeId);

                    if (deleted) {
                        System.out.println("Employee deleted successfully!");
                    } else {
                        System.out.println("Employee not found or deletion failed.");
                    }

                    break;

                case 3:

                    System.out.println("\n--- UPDATE EMPLOYEE ---");

                    System.out.print("Enter employee ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new employee name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("Enter new phone: ");
                    String newPhone = sc.nextLine();

                    System.out.print("Enter new department: ");
                    String newDepartment = sc.nextLine();

                    System.out.print("Enter new designation: ");
                    String newDesignation = sc.nextLine();

                    System.out.print("Enter new joining date (YYYY-MM-DD): ");
                    String newJoiningDate = sc.nextLine();

                    System.out.print("Enter new basic salary: ");
                    double newSalary = sc.nextDouble();
                    sc.nextLine();

                    Employee updatedEmployee = new Employee(
                        updateId,
                        newName,
                        newEmail,
                        newPhone,
                        newDepartment,
                        newDesignation,
                        newJoiningDate,
                        newSalary
                    );

                    boolean updated = updateService.updateEmployee(updatedEmployee);

                    if (updated) {
                        System.out.println("Employee updated successfully!");
                    } else {
                        System.out.println("Employee not found or update failed.");
                    }

                    break;

                case 4: {

                    System.out.println("\n--- GENERATE EMPLOYEE SALARY ---");

                    System.out.print("Enter employee ID: ");
                    int salaryEmployeeId = sc.nextInt();

                    System.out.print("Enter salary month (1-12): ");
                    int month = sc.nextInt();

                    System.out.print("Enter salary year: ");
                    int year = sc.nextInt();

                    System.out.print("Enter allowances: ");
                    double allowances = sc.nextDouble();

                    System.out.print("Enter deductions: ");
                    double deductions = sc.nextDouble();

                    sc.nextLine();

                    boolean salaryGenerated = salaryService.generateSalary(
                        salaryEmployeeId,
                        month,
                        year,
                        allowances,
                        deductions
                    );

                    if (salaryGenerated) {
                        System.out.println("Salary generated successfully!");
                    } else {
                        System.out.println("Salary generation failed!");
                    }

                    break;
                }

                case 5:

                    System.out.println("\n--- ALL SALARY RECORDS ---");

                    ArrayList<Salary> salaries =
                            viewSalaryService.getAllSalaryRecords();

                    if (salaries.isEmpty()) {

                        System.out.println("No salary records found.");

                    } else {

                        for (Salary s : salaries) {

                            System.out.println("\n----------------------------");

                            System.out.println("Employee ID: " + s.getEmployeeId());
                            System.out.println("Salary Month: " + s.getPayMonth());
                            System.out.println("Salary Year: " + s.getPayYear());
                            System.out.println("Basic Salary: " + s.getBasicSalary());
                            System.out.println("Allowances: " + s.getAllowances());
                            System.out.println("Deductions: " + s.getDeductions());
                            System.out.println("Gross Salary: " + s.getGrossSalary());
                            System.out.println("Net Salary: " + s.getNetSalary());
                            System.out.println("Generated Date: " + s.getGeneratedDate());
                        }

                        System.out.println("\n----------------------------");
                    }

                    break;

                case 6:

                    System.out.println("\n--- GENERATE SALARY SLIP ---");

                    System.out.print("Enter employee ID: ");
                    int slipEmployeeId = sc.nextInt();

                    System.out.print("Enter salary month (1-12): ");
                    int slipMonth = sc.nextInt();

                    System.out.print("Enter salary year: ");
                    int slipYear = sc.nextInt();

                    sc.nextLine();

                    Salary slip = salarySlipService.generateSalarySlip(
                        slipEmployeeId,
                        slipMonth,
                        slipYear
                    );

                    if (slip != null) {

                        System.out.println("\n========================================");
                        System.out.println("             EMPLOYEE PAYSLIP");
                        System.out.println("========================================");

                        System.out.println("Employee ID    : " + slip.getEmployeeId());
                        System.out.println("Salary Month   : " + slip.getPayMonth());
                        System.out.println("Salary Year    : " + slip.getPayYear());

                        System.out.println("----------------------------------------");

                        System.out.printf("%-22s Rs. %.2f%n",
                                "Basic Salary", slip.getBasicSalary());

                        System.out.printf("%-22s Rs. %.2f%n",
                                "Allowances", slip.getAllowances());

                        System.out.println("----------------------------------------");

                        System.out.printf("%-22s Rs. %.2f%n",
                                "Gross Salary", slip.getGrossSalary());

                        System.out.printf("%-22s Rs. %.2f%n",
                                "Deductions", slip.getDeductions());

                        System.out.println("----------------------------------------");

                        System.out.printf("%-22s Rs. %.2f%n",
                                "NET SALARY", slip.getNetSalary());

                        System.out.println("----------------------------------------");

                        System.out.println("Generated Date: " + slip.getGeneratedDate());

                        System.out.println("========================================");

                    } else {

                        System.out.println("Unable to generate salary slip.");
                    }

                    break;

                case 7:

                    System.out.println("Exiting Employee Payroll System...");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
