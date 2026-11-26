
package service;

import dao.ViewSalaryRecordsDAO;
import model.Salary;

import java.util.ArrayList;

public class ViewSalaryRecordsService {

    private ViewSalaryRecordsDAO salaryDAO;

    public ViewSalaryRecordsService() {
        salaryDAO = new ViewSalaryRecordsDAO();
    }

    public ArrayList<Salary> getAllSalaryRecords() {

        return salaryDAO.getAllSalaryRecords();
    }
}
