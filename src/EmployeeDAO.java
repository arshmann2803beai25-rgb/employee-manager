import model.Employee;
import util.DBConnection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Employee;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;

public class EmployeeDAO {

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

public List<Employee> getAllEmployees() {

    List<Employee> employees = new ArrayList<>();

    String sql = "SELECT * FROM employees";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Employee employee = new Employee(
                rs.getInt("employee_id"),
                rs.getString("employee_name"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("department"),
                rs.getString("designation"),
                rs.getDate("joining_date").toString(),
                rs.getDouble("basic_salary")
            );

            employees.add(employee);
        }

    } catch (SQLException e) {
        System.out.println("Error retrieving employees!");
        e.printStackTrace();
    }

    return employees;
}

public Employee searchEmployee(int employeeId) {

    String sql = "SELECT * FROM employees WHERE employee_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        // Set the employee ID in the query
        ps.setInt(1, employeeId);

        // Execute the SELECT query
        try (ResultSet rs = ps.executeQuery()) {

            // Check whether an employee was found
            if (rs.next()) {

                Employee employee = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("department"),
                    rs.getString("designation"),
                    rs.getDate("joining_date").toString(),
                    rs.getDouble("basic_salary")
                );

                return employee;
            }
        }

    } catch (SQLException e) {

        System.out.println("Error searching for employee!");
        e.printStackTrace();
    }

    return null;
}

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
        ps.setDate(6, java.sql.Date.valueOf(employee.getJoiningDate()));
        ps.setDouble(7, employee.getBasicSalary());

        // Employee ID identifies which record to update
        ps.setInt(8, employee.getEmployeeId());

        int rowsUpdated = ps.executeUpdate();

        return rowsUpdated > 0;

    } catch (SQLException e) {

        System.out.println("Error updating employee!");
        e.printStackTrace();

        return false;
    }
}
public boolean deleteEmployee(int employeeId) {

    String sql = "DELETE FROM employees WHERE employee_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, employeeId);

        int rowsDeleted = ps.executeUpdate();

        return rowsDeleted > 0;

    } catch (SQLException e) {
        System.out.println("Error deleting employee!");
        e.printStackTrace();
        return false;
    }
}
}
