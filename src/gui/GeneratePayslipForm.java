package gui;

import dao.EmployeeDAO;
import model.Employee;
import utils.EmployeeData;

import javax.swing.*;
import java.awt.*;

public class GeneratePayslipForm extends JFrame {
    public GeneratePayslipForm() {
        setTitle("Generate Payslip");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel header = new JLabel("Generate Payslip", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setForeground(Color.WHITE);
        header.setOpaque(true);
        header.setBackground(new Color(0, 102, 204));
        add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        formPanel.setBackground(new Color(245, 250, 255));

        JTextField idField = new JTextField();
        JTextField hraField = new JTextField();
        JTextField daField = new JTextField();
        JTextField deductField = new JTextField();

        formPanel.add(new JLabel("Emp ID:")); formPanel.add(idField);
        formPanel.add(new JLabel("HRA:")); formPanel.add(hraField);
        formPanel.add(new JLabel("DA:")); formPanel.add(daField);
        formPanel.add(new JLabel("Deductions:")); formPanel.add(deductField);

        JButton genBtn = new JButton("Generate");
        genBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        genBtn.setBackground(new Color(0, 153, 76));
        genBtn.setForeground(Color.WHITE);
        genBtn.setFocusPainted(false);

        genBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                double hra = Double.parseDouble(hraField.getText());
                double da = Double.parseDouble(daField.getText());
                double deduct = Double.parseDouble(deductField.getText());

                Employee emp = EmployeeDAO.getEmployeeById(id);
                if (emp == null) {
                    JOptionPane.showMessageDialog(this, "Employee not found.");
                    return;
                }

                double net = emp.salary + hra + da - deduct;

                JPanel resultPanel = new JPanel(new GridLayout(6, 1, 5, 5));
                resultPanel.setBackground(new Color(245, 250, 255));

                JLabel nameLabel = new JLabel("Name: " + emp.name);
                JLabel deptLabel = new JLabel("Department: " + emp.department);
                JLabel baseLabel = new JLabel("Basic Salary: " + emp.salary);
                JLabel hraLabel = new JLabel("HRA: " + hra);
                JLabel daLabel = new JLabel("DA: " + da);
                JLabel netLabel = new JLabel("Net Salary: " + net);

                Font font = new Font("Segoe UI", Font.PLAIN, 14);
                Color textColor = new Color(0, 51, 102);

                for (JLabel label : new JLabel[]{nameLabel, deptLabel, baseLabel, hraLabel, daLabel, netLabel}) {
                    label.setFont(font);
                    label.setForeground(textColor);
                    resultPanel.add(label);
                }

                JOptionPane.showMessageDialog(this, resultPanel, "Payslip Summary", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
            }
        });

        formPanel.add(new JLabel()); formPanel.add(genBtn);
        add(formPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}
