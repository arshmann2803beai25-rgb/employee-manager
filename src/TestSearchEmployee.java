
import java.util.Scanner;

import model.Employee;

public class TestSearchEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();

        // Create EmployeeDAO object
        EmployeeDAO dao = new EmployeeDAO();

        // Search for the employee
        Employee employee = dao.searchEmployee(id);

        // Display the result
        if (employee != null) {

            System.out.println("\n========== EMPLOYEE FOUND ==========");

            System.out.println("Employee ID: " + employee.getEmployeeId());
            System.out.println("Name: " + employee.getEmployeeName());
            System.out.println("Email: " + employee.getEmail());
            System.out.println("Phone: " + employee.getPhone());
            System.out.println("Department: " + employee.getDepartment());
            System.out.println("Designation: " + employee.getDesignation());
            System.out.println("Joining Date: " + employee.getJoiningDate());
            System.out.println("Basic Salary: " + employee.getBasicSalary());

        } else {

            System.out.println("No employee found with ID: " + id);
        }

        sc.close();
    }
}
