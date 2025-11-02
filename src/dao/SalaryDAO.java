package dao;

import java.sql.*;
import java.util.Vector;
import utils.DBConnection;

public class SalaryDAO {
    public static Vector<Vector<Object>> getAllSalaries() {
        Vector<Vector<Object>> data = new Vector<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM salary";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("emp_id"));
                row.add(rs.getDouble("hra"));
                row.add(rs.getDouble("da"));
                row.add(rs.getDouble("deductions"));
                data.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
}