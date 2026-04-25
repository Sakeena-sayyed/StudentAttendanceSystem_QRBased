package studentAttendanceSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;
import java.awt.*;

public class Report {

    JFrame f;
    JTextField monthField;
    JButton showBtn;
    JTable table;
    JScrollPane sp;
    JLabel totalLabel;
    private JLabel lblGetMonthlyReports;

    Report() {
        f = new JFrame("Monthly Attendance Report");
        f.getContentPane().setBackground(new Color(173, 216, 230));

        JLabel l1 = new JLabel("Enter Month (YYYY-MM):");
        l1.setBounds(30, 88, 200, 30);

        monthField = new JTextField();
        monthField.setBounds(201, 88, 179, 30);

        showBtn = new JButton("Show Report");
        showBtn.setBackground(new Color(100, 149, 237));
        showBtn.setBounds(420, 88, 130, 30);

        // Table
        table = new JTable();
        sp = new JScrollPane(table);
        sp.setBounds(30, 132, 520, 250);

        totalLabel = new JLabel("Total Present: 0");
        totalLabel.setBounds(30, 393, 300, 30);

        f.getContentPane().add(l1);
        f.getContentPane().add(monthField);
        f.getContentPane().add(showBtn);
        f.getContentPane().add(sp);
        f.getContentPane().add(totalLabel);

        f.setSize(600, 472);
        f.getContentPane().setLayout(null);
        
        lblGetMonthlyReports = new JLabel("GET MONTHLY REPORTS ");
        lblGetMonthlyReports.setFont(new Font("Arial", Font.BOLD, 16));
        lblGetMonthlyReports.setHorizontalAlignment(SwingConstants.CENTER);
        lblGetMonthlyReports.setBounds(30, 31, 520, 30);
        f.getContentPane().add(lblGetMonthlyReports);
        f.setVisible(true);

        showBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadData();
            }
        });
    }

    // 🔥 MAIN LOGIC
    void loadData() {
        try {
            Connection con = DBConnection.connect();

            String month = monthField.getText(); // e.g. 2026-04

            String query = "SELECT * FROM attendance WHERE date LIKE ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, month + "%");

            ResultSet rs = ps.executeQuery();

            // Columns as per YOUR DB
            String col[] = {"ID", "Name", "Status", "Date"};

            DefaultTableModel model = new DefaultTableModel(col, 0);

            int presentCount = 0;

            while (rs.next()) {
                String id = rs.getString("id");
                String name = rs.getString("name");
                String status = rs.getString("status");
                String date = rs.getString("date");

                if (status.equalsIgnoreCase("Present")) {
                    presentCount++;
                }

                String row[] = {id, name, status, date};
                model.addRow(row);
            }

            table.setModel(model);

            totalLabel.setText("Total Present: " + presentCount);

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(f, e);
        }
    }
}