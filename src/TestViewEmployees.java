
import java.util.List;

import model.Employee;

public class TestViewEmployees {

    public static void main(String[] args) {

        // Create EmployeeDAO object
        EmployeeDAO dao = new EmployeeDAO();

        // Retrieve all employees from database
        List<Employee> employees = dao.getAllEmployees();

        // Check if employee list is empty
        if (employees.isEmpty()) {

            System.out.println("No employees found.");

        } else {

            System.out.println("========== EMPLOYEE RECORDS ==========");

            // Display every employee
            for (Employee employee : employees) {

                System.out.println("Employee ID: " + employee.getEmployeeId());
                System.out.println("Name: " + employee.getEmployeeName());
                System.out.println("Email: " + employee.getEmail());
                System.out.println("Phone: " + employee.getPhone());
                System.out.println("Department: " + employee.getDepartment());
                System.out.println("Designation: " + employee.getDesignation());
                System.out.println("Joining Date: " + employee.getJoiningDate());
                System.out.println("Basic Salary: " + employee.getBasicSalary());

                System.out.println("--------------------------------------");
            }
        }
    }
}
