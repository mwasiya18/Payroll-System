package dao;

import utils.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.Vector;

public class PayslipDAO {

    // Insert a new payslip record
    public static void insertPayslip(int empId, String month, double netSalary, LocalDate generatedOn) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO payslips (emp_id, month, net_salary, generated_on) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, empId);
            ps.setString(2, month);
            ps.setDouble(3, netSalary);
            ps.setDate(4, java.sql.Date.valueOf(generatedOn));
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Fetch all payslip records for table display
    public static Vector<Vector<Object>> getAllPayslips() {
        Vector<Vector<Object>> data = new Vector<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM payslips";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("slip_id"));
                row.add(rs.getInt("emp_id"));
                row.add(rs.getString("month"));
                row.add(rs.getDouble("net_salary"));
                row.add(rs.getDate("generated_on"));
                data.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

    // Optional: Fetch payslip summary for a specific employee and month
    public static Vector<Object> getPayslipSummary(int empId, String month) {
        Vector<Object> summary = new Vector<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM payslips WHERE emp_id = ? AND month = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, empId);
            ps.setString(2, month);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                summary.add(rs.getInt("slip_id"));
                summary.add(rs.getInt("emp_id"));
                summary.add(rs.getString("month"));
                summary.add(rs.getDouble("net_salary"));
                summary.add(rs.getDate("generated_on"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return summary;
    }
}