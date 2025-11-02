package gui;

import dao.EmployeeDAO;
import model.Employee;
import utils.EmployeeData;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeListFrame extends JFrame {
    public EmployeeListFrame() {
        setTitle("Employee List");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel header = new JLabel("Employee Directory", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(Color.WHITE);
        header.setOpaque(true);
        header.setBackground(new Color(0, 102, 204));
        add(header, BorderLayout.NORTH);

        String[] columns = {"ID", "Name", "Email", "Department", "Salary"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<Employee> employees = EmployeeDAO.getAllEmployees();
        for (Employee emp : employees) {
            model.addRow(new Object[]{emp.id, emp.name, emp.email, emp.department, emp.salary});
        }

        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.setSelectionBackground(new Color(173, 216, 230));
        table.setSelectionForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}
