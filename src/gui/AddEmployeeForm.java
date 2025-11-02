package gui;

import dao.EmployeeDAO;
import model.Employee;
import utils.EmployeeData;

import javax.swing.*;
import java.awt.*;

public class AddEmployeeForm extends JFrame {
    public AddEmployeeForm() {
        setTitle("Add New Employee");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel header = new JLabel("Add New Employee", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setForeground(Color.WHITE);
        header.setOpaque(true);
        header.setBackground(new Color(0, 102, 204));
        add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        formPanel.setBackground(new Color(245, 250, 255));

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField deptField = new JTextField();
        JTextField salaryField = new JTextField();

        formPanel.add(new JLabel("Name:")); formPanel.add(nameField);
        formPanel.add(new JLabel("Email:")); formPanel.add(emailField);
        formPanel.add(new JLabel("Department:")); formPanel.add(deptField);
        formPanel.add(new JLabel("Basic Salary:")); formPanel.add(salaryField);

        JButton saveBtn = new JButton("Save");
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveBtn.setBackground(new Color(0, 153, 76));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);

        saveBtn.addActionListener(e -> {
            try {
                int id = EmployeeData.getEmployees().size() + 101;
                String name = nameField.getText();
                String email = emailField.getText();
                String dept = deptField.getText();
                double salary = Double.parseDouble(salaryField.getText());

                Employee emp = new Employee(id, name, email, dept, salary);
                EmployeeDAO.addEmployee(emp);
                JOptionPane.showMessageDialog(this, "Employee added successfully!");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid data.");
            }
        });

        formPanel.add(new JLabel()); formPanel.add(saveBtn);
        add(formPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}