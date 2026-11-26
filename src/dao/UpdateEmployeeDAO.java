package dao;

import model.Employee;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;

public class UpdateEmployeeDAO {

    public boolean updateEmployee(Employee employee) {

        String sql = "UPDATE employees SET "
                   + "employee_name = ?, "
                   + "email = ?, "
                   + "phone = ?, "
                   + "department = ?, "
                   + "designation = ?, "
                   + "joining_date = ?, "
                   + "basic_salary = ? "
                   + "WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getEmployeeName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getPhone());
            ps.setString(4, employee.getDepartment());
            ps.setString(5, employee.getDesignation());
            ps.setDate(6, Date.valueOf(employee.getJoiningDate()));
            ps.setDouble(7, employee.getBasicSalary());
            ps.setInt(8, employee.getEmployeeId());

            int rowsUpdated = ps.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println("Error updating employee!");
            e.printStackTrace();

            return false;
        }
    }
}