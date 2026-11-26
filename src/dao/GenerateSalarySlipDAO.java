
package dao;

import model.Salary;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GenerateSalarySlipDAO {

    public Salary getSalarySlip(int employeeId, int month, int year) {

        String sql = "SELECT * FROM salary_records "
                   + "WHERE employee_id = ? "
                   + "AND pay_month = ? "
                   + "AND pay_year = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);
            ps.setInt(2, month);
            ps.setInt(3, year);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Salary salary = new Salary(
                    rs.getInt("employee_id"),
                    rs.getInt("pay_month"),
                    rs.getInt("pay_year"),
                    rs.getDouble("basic_salary"),
                    rs.getDouble("allowances"),
                    rs.getDouble("deductions"),
                    rs.getDouble("gross_salary"),
                    rs.getDouble("net_salary"),
                    rs.getDate("generated_date").toString()
                );

                return salary;
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving salary slip!");
            e.printStackTrace();
        }

        return null;
    }
}
