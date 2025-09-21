package gui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {
    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel header = new JLabel("Welcome, Admin", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(Color.WHITE);
        header.setOpaque(true);
        header.setBackground(new Color(0, 102, 204));
        add(header, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        buttonPanel.setBackground(new Color(240, 248, 255));

        JButton addEmpBtn = new JButton("Add Employee");
        JButton genPayslipBtn = new JButton("Generate Payslip");
        JButton viewEmpBtn = new JButton("View Employees");
        JButton logoutBtn = new JButton("Logout");
        viewEmpBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        viewEmpBtn.setForeground(Color.BLACK);
        viewEmpBtn.setBackground(new Color(173, 216, 230)); // Light blue
        viewEmpBtn.setFocusPainted(false);
        viewEmpBtn.setEnabled(true);
        buttonPanel.add(viewEmpBtn);
        viewEmpBtn.addActionListener(e -> new EmployeeListFrame());
        for (JButton btn : new JButton[]{addEmpBtn, genPayslipBtn, viewEmpBtn, logoutBtn}) {
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            btn.setBackground(new Color(224, 255, 255));
            btn.setFocusPainted(false);
            buttonPanel.add(btn);
        }

        addEmpBtn.addActionListener(e -> new AddEmployeeForm());
        genPayslipBtn.addActionListener(e -> new GeneratePayslipForm());
        viewEmpBtn.addActionListener(e -> new EmployeeListFrame());
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}