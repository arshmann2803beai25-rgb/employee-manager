
import java.util.Scanner;

import model.Employee;

public class TestUpdateEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        // First, check whether employee exists
        Employee existingEmployee = dao.searchEmployee(id);

        if (existingEmployee == null) {

            System.out.println("Employee not found!");

        } else {

            System.out.println("\nEnter updated employee details:");

            System.out.print("Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Phone: ");
            String phone = sc.nextLine();

            System.out.print("Department: ");
            String department = sc.nextLine();

            System.out.print("Designation: ");
            String designation = sc.nextLine();

            System.out.print("Joining Date (YYYY-MM-DD): ");
            String joiningDate = sc.nextLine();

            System.out.print("Basic Salary: ");
            double salary = sc.nextDouble();

            // Create updated Employee object
            Employee updatedEmployee = new Employee(
                id,
                name,
                email,
                phone,
                department,
                designation,
                joiningDate,
                salary
            );

            // Update database
            boolean result = dao.updateEmployee(updatedEmployee);

            if (result) {
                System.out.println("\nEmployee updated successfully!");
            } else {
                System.out.println("\nEmployee update failed!");
            }
        }

        sc.close();
    }
}
