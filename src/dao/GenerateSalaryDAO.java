
package dao;

import util.DBConnection;
import model.Salary;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class GenerateSalaryDAO {

    public double getBasicSalary(int employeeId) {

        String sql = "SELECT basic_salary FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("basic_salary");
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving employee salary!");
            e.printStackTrace();
        }

        return -1;
    }

    public boolean saveSalary(Salary salary) {

        String sql = "INSERT INTO salary_records "
                   + "(employee_id, pay_month, pay_year, basic_salary, "
                   + "allowances, deductions, gross_salary, net_salary, "
                   + "generated_date) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, salary.getEmployeeId());
            ps.setInt(2, salary.getPayMonth());
            ps.setInt(3, salary.getPayYear());
            ps.setDouble(4, salary.getBasicSalary());
            ps.setDouble(5, salary.getAllowances());
            ps.setDouble(6, salary.getDeductions());
            ps.setDouble(7, salary.getGrossSalary());
            ps.setDouble(8, salary.getNetSalary());
            ps.setDate(9, Date.valueOf(salary.getGeneratedDate()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error saving salary record!");
            e.printStackTrace();
            return false;
        }
    }
}
