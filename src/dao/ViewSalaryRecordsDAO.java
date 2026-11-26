
package dao;

import model.Salary;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ViewSalaryRecordsDAO {

    public ArrayList<Salary> getAllSalaryRecords() {

        ArrayList<Salary> salaries = new ArrayList<>();

        String sql = "SELECT * FROM salary_records ORDER BY salary_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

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

                salaries.add(salary);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving salary records!");
            e.printStackTrace();
        }

        return salaries;
    }
}
