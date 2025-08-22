package com.preet.basic.dao;

import com.preet.basic.model.Employee;
import com.preet.basic.model.Response;
import com.preet.basic.util.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao {

    @Override
    public Response<List<Employee>> showAllRecords() {
        String sql = "SELECT * FROM employee";

        try (
            Connection con = DB.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {
            List<Employee> result = new ArrayList<>();
            while (rs.next()) {
                Employee emp = new Employee();
                emp.setEmpNo(rs.getInt("emp_id"));
                emp.setEmpName(rs.getString("emp_name"));
                emp.setEmpSal(rs.getDouble("salary"));
                result.add(emp);
            }
            return new Response<>(result, null, true);

        } catch (SQLException e) {
            return new Response<>(null, "Error: " + e.getMessage(), false);
        }
    }

    @Override
    public Response<Employee> searchRecord(Integer empId) {
        String sql = "SELECT * FROM employee WHERE emp_id = ?";

        try (
            Connection con = DB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, empId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Employee emp = new Employee();
                    emp.setEmpNo(rs.getInt("emp_id"));
                    emp.setEmpName(rs.getString("emp_name"));
                    emp.setEmpSal(rs.getDouble("salary"));
                    return new Response<>(emp, null, true);
                }
                return new Response<>(null, "Employee not found", false);
            }
        } catch (SQLException e) {
            return new Response<>(null, "Error: " + e.getMessage(), false);
        }
    }

    @Override
    public Response<List<Employee>> searchAllRecord(String empName) {
        String sql = "SELECT * FROM employee WHERE emp_name LIKE ?";

        try (
            Connection con = DB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, empName + "%");
            try (ResultSet rs = ps.executeQuery()) {
                List<Employee> result = new ArrayList<>();
                while (rs.next()) {
                    Employee emp = new Employee();
                    emp.setEmpNo(rs.getInt("emp_id"));
                    emp.setEmpName(rs.getString("emp_name"));
                    emp.setEmpSal(rs.getDouble("salary"));
                    result.add(emp);
                }
                return new Response<>(result, null, true);
            }
        } catch (SQLException e) {
            return new Response<>(null, "Error: " + e.getMessage(), false);
        }
    }

    @Override
    public Response<Employee> updateRecord(Employee employee)  {
        String sql = "UPDATE employee SET emp_name = ?, salary = ? WHERE emp_id = ?";

        try (
        		Connection con = DB.getConnection();
        		PreparedStatement preparedStatement = con.prepareStatement(sql)) {
            preparedStatement.setString(1, employee.getEmpName());
            preparedStatement.setDouble(2, employee.getEmpSal());
            preparedStatement.setInt(3, employee.getEmpNo());

            int count = preparedStatement.executeUpdate();

            if (count > 0) {
                return new Response<Employee>( employee, null , true);
            } else {
                return new Response<Employee>(null , "Employee not found with ID: " + employee.getEmpNo() , false);
            }
        } catch (SQLException e) {
            return new Response<Employee>(null, "Error while updating: " + e.getMessage() , false);
        }
    }


    @Override
    public Response<Integer> deleteRecord(Integer empId) {
        String sql = "DELETE FROM employee WHERE emp_id = ?";

        try (
            Connection con = DB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, empId);
            int count = ps.executeUpdate();

            if (count > 0) {
                return new Response<>(empId, null, true);
            } else {
                return new Response<>(null, "Failed to delete employee", false);
            }
        } catch (SQLException e) {
            return new Response<>(null, "Error: " + e.getMessage(), false);
        }
    }

    @Override
    public Response<Employee> addRecord(Employee employee) {
        String sql = "INSERT INTO employee (emp_id, emp_name, salary) VALUES (?, ?, ?)";

        try (
            Connection con = DB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, employee.getEmpNo());
            ps.setString(2, employee.getEmpName());
            ps.setDouble(3, employee.getEmpSal());

            int count = ps.executeUpdate();
            if (count > 0) {
                return new Response<>(employee, null, true);
            } else {
                return new Response<>(null, "Failed to insert employee", false);
            }
        } catch (SQLException e) {
            return new Response<>(null, "Error: " + e.getMessage(), false);
        }
    }
}
