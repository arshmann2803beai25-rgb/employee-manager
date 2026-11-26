package service;

import dao.DeleteEmployeeDAO;

public class DeleteEmployeeService {

    private DeleteEmployeeDAO deleteEmployeeDAO;

    public DeleteEmployeeService() {
        deleteEmployeeDAO = new DeleteEmployeeDAO();
    }

    public boolean deleteEmployee(int employeeId) {

        if (employeeId <= 0) {
            System.out.println("Invalid employee ID!");
            return false;
        }

        return deleteEmployeeDAO.deleteEmployee(employeeId);
    }
}