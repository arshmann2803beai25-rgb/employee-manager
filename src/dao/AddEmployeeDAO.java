package dao;

import model.Employee;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;

public class AddEmployeeDAO {

    public boolean addEmployee(Employee employee) {

        String sql = "INSERT INTO employees "
                   + "(employee_name, email, phone, department, "
                   + "designation, joining_date, basic_salary) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getEmployeeName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getPhone());
            ps.setString(4, employee.getDepartment());
            ps.setString(5, employee.getDesignation());
            ps.setDate(6, Date.valueOf(employee.getJoiningDate()));
            ps.setDouble(7, employee.getBasicSalary());

            int rowsInserted = ps.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.out.println("Error adding employee!");
            e.printStackTrace();

            return false;
        }
    }
}