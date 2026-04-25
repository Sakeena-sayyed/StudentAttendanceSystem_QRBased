package studentAttendanceSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.border.LineBorder;

public class AddStudent {

    JFrame f;
    JTextField t1, t2, t3;
    JButton b1;
    JLabel qrLabel;
    private JLabel lblNewLabel;
    private JLabel lblNewLabel_1;

    AddStudent() {

        f = new JFrame("Add Student");
        f.getContentPane().setBackground(new Color(173, 216, 230));

        JLabel l1 = new JLabel("Student ID:");
        JLabel l2 = new JLabel("Name:");
        JLabel l3 = new JLabel("Department:");

        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();

        b1 = new JButton("Add Student");
        b1.setBackground(new Color(65, 105, 225));

        qrLabel = new JLabel();
        qrLabel.setFont(new Font("Tahoma", Font.PLAIN, 11));
        qrLabel.setBackground(new Color(224, 255, 255));
        qrLabel.setBorder(new LineBorder(new Color(0, 0, 0), 3, true));

        // Set Bounds
        l1.setBounds(70, 70, 100, 30);
        t1.setBounds(221, 70, 150, 30);

        l2.setBounds(70, 110, 100, 30);
        t2.setBounds(221, 110, 150, 30);

        l3.setBounds(70, 152, 100, 30);
        t3.setBounds(221, 151, 150, 30);

        b1.setBounds(129, 204, 187, 37);

        qrLabel.setBounds(149, 270, 148, 142);

        // Add Components
        f.getContentPane().add(l1); f.getContentPane().add(t1);
        f.getContentPane().add(l2); f.getContentPane().add(t2);
        f.getContentPane().add(l3); f.getContentPane().add(t3);
        f.getContentPane().add(b1);
        f.getContentPane().add(qrLabel);

        f.setSize(457, 492);
        f.getContentPane().setLayout(null);
        
        lblNewLabel = new JLabel("ADD STUDENT");
        lblNewLabel.setFont(new Font("Arial", Font.BOLD, 16));
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel.setBounds(10, 21, 421, 30);
        f.getContentPane().add(lblNewLabel);
        
        lblNewLabel_1 = new JLabel("QR CODE");
        lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1.setBounds(139, 252, 165, 13);
        f.getContentPane().add(lblNewLabel_1);
        f.setVisible(true);

        // Button Action
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String id = t1.getText();
                String name = t2.getText();
                String dept = t3.getText();

                try {
                    Connection con = DBConnection.connect();

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO students VALUES(?,?,?)"
                    );

                    ps.setString(1, id);
                    ps.setString(2, name);
                    ps.setString(3, dept);

                    ps.executeUpdate();

                    // Generate QR
                    QRCodeGenerator.generateQR(id);

                    // Generate PDF
                    PDFGenerator.generatePDF(id, name, dept);

                    // Display QR
                    ImageIcon icon = new ImageIcon("qr_" + id + ".png");
                    Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                    qrLabel.setIcon(new ImageIcon(img));

                    JOptionPane.showMessageDialog(f, "Student Added Successfully!");

                } catch(Exception ex) {
                    System.out.println(ex);
                }
            }
        });
    }
}