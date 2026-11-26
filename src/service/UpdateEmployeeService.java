package service;

import model.Employee;
import dao.UpdateEmployeeDAO;

public class UpdateEmployeeService {

    private UpdateEmployeeDAO updateEmployeeDAO;

    public UpdateEmployeeService() {
        updateEmployeeDAO = new UpdateEmployeeDAO();
    }

    public boolean updateEmployee(Employee employee) {

        if (employee.getEmployeeId() <= 0) {
            System.out.println("Invalid employee ID!");
            return false;
        }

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

        return updateEmployeeDAO.updateEmployee(employee);
    }
}