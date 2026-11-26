import model.Employee;

public class TestEmployee {

    public static void main(String[] args) {

        // Creating an Employee object
      Employee employee = new Employee(
    0,
    "Aman Verma",
    "aman@gmail.com",
    "9876543211",
    "HR",
    "HR Manager",
    "2026-11-24",
    55000.00
);

        // Creating an EmployeeDAO object
        EmployeeDAO dao = new EmployeeDAO();

        // Calling the method to insert employee
        boolean result = dao.addEmployee(employee);

        // Checking whether insertion was successful
        if (result) {
            System.out.println("Employee added successfully!");
        } else {
            System.out.println("Failed to add employee.");
        }
    }
}
