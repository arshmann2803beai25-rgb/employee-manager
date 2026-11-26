package service;

import model.Employee;
import dao.AddEmployeeDAO;

public class AddEmployeeService {

    private AddEmployeeDAO addEmployeeDAO;

    public AddEmployeeService() {
        addEmployeeDAO = new AddEmployeeDAO();
    }

    public boolean addEmployee(Employee employee) {

        if (employee.getEmployeeName() == null ||
            employee.getEmployeeName().trim().isEmpty()) {

            System.out.println("Employee name cannot be empty!");
            return false;
        }

        if (employee.getEmail() == null ||
            !employee.getEmail().contains("@")) {

            System.out.println("Invalid email address!");
            return false;
        }

        if (employee.getBasicSalary() <= 0) {

            System.out.println("Salary must be greater than zero!");
            return false;
        }

        return addEmployeeDAO.addEmployee(employee);
    }
}