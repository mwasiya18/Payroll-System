package gui;

import javax.swing.*;
import java.awt.*;

public class EmployeeDashboard extends JFrame {
    public EmployeeDashboard(String employeeName) {
        setTitle("Employee Dashboard");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JLabel header = new JLabel("Welcome, " + employeeName, SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setForeground(Color.WHITE);
        header.setOpaque(true);
        header.setBackground(new Color(34, 139, 34)); // Forest green
        header.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        buttonPanel.setBackground(new Color(245, 255, 250)); // Mint cream

        JButton viewProfileBtn = new JButton("View Profile");
        JButton viewAttendanceBtn = new JButton("Check Attendance");
        JButton downloadPayslipBtn = new JButton("Download Payslip");
        JButton logoutBtn = new JButton("Logout");

        for (JButton btn : new JButton[]{viewProfileBtn, viewAttendanceBtn, downloadPayslipBtn, logoutBtn}) {
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            btn.setBackground(new Color(255, 250, 240)); // Floral white
            btn.setFocusPainted(false);
            buttonPanel.add(btn);
        }

        // View Profile - Styled Pop-up
        viewProfileBtn.addActionListener(e -> {
            JPanel messagePanel = new JPanel(new GridLayout(3, 1, 5, 5));
            messagePanel.setBackground(new Color(245, 250, 255));

            JLabel nameLabel = new JLabel("Name: " + employeeName);
            JLabel emailLabel = new JLabel("Email: employee@example.com");
            JLabel deptLabel = new JLabel("Department: HR");

            Font font = new Font("Segoe UI", Font.PLAIN, 14);
            Color textColor = new Color(0, 51, 102);

            for (JLabel label : new JLabel[]{nameLabel, emailLabel, deptLabel}) {
                label.setFont(font);
                label.setForeground(textColor);
                messagePanel.add(label);
            }

            JOptionPane.showMessageDialog(this, messagePanel, "Employee Profile", JOptionPane.INFORMATION_MESSAGE);
        });

        // Check Attendance - Styled Pop-up
        viewAttendanceBtn.addActionListener(e -> {
            JPanel attendancePanel = new JPanel(new GridLayout(4, 1, 5, 5));
            attendancePanel.setBackground(new Color(245, 250, 255));

            JLabel title = new JLabel("Attendance for September:");
            JLabel present = new JLabel("Present: 20 days");
            JLabel leave = new JLabel("Leave: 2 days");
            JLabel absent = new JLabel("Absent: 1 day");

            Font font = new Font("Segoe UI", Font.PLAIN, 14);
            Color textColor = new Color(0, 51, 102);

            for (JLabel label : new JLabel[]{title, present, leave, absent}) {
                label.setFont(font);
                label.setForeground(textColor);
                attendancePanel.add(label);
            }

            JOptionPane.showMessageDialog(this, attendancePanel, "Attendance Summary", JOptionPane.INFORMATION_MESSAGE);
        });

        // Download Payslip - Styled Pop-up
        downloadPayslipBtn.addActionListener(e -> {
            JPanel payslipPanel = new JPanel(new GridLayout(2, 1, 5, 5));
            payslipPanel.setBackground(new Color(245, 250, 255));

            JLabel message = new JLabel("Payslip for September downloaded (mock)", SwingConstants.CENTER);
            message.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            message.setForeground(new Color(0, 51, 102));

            JLabel note = new JLabel("File saved to your system", SwingConstants.CENTER);
            note.setFont(new Font("Segoe UI", Font.ITALIC, 12));
            note.setForeground(new Color(102, 102, 102));

            payslipPanel.add(message);
            payslipPanel.add(note);

            JOptionPane.showMessageDialog(this, payslipPanel, "Payslip Downloaded", JOptionPane.INFORMATION_MESSAGE);
        });

        // Logout
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}