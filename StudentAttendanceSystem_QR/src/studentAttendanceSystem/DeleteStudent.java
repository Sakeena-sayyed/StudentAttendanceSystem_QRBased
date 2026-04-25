package studentAttendanceSystem;
import javax.swing.*;
import java.sql.*;
import java.io.File;
import java.awt.*;

public class DeleteStudent {

    DeleteStudent() {
        JFrame f = new JFrame("Delete Student");
        f.getContentPane().setBackground(new Color(173, 216, 230));

        JTextField t = new JTextField();
        JButton del = new JButton("Delete");
        del.setBackground(new Color(65, 105, 225));

        t.setBounds(239,93,150,30);
        del.setBounds(146,148,157,35);

        f.getContentPane().add(t);
        f.getContentPane().add(del);

        f.setSize(473,284);
        f.getContentPane().setLayout(null);
        
        JLabel lblNewLabel = new JLabel("Enter Student ID: ");
        lblNewLabel.setBounds(89, 93, 140, 30);
        f.getContentPane().add(lblNewLabel);
        
        JLabel lblDeleteStudent = new JLabel("DELETE STUDENT");
        lblDeleteStudent.setHorizontalAlignment(SwingConstants.CENTER);
        lblDeleteStudent.setFont(new Font("Arial", Font.BOLD, 16));
        lblDeleteStudent.setBounds(10, 31, 447, 40);
        f.getContentPane().add(lblDeleteStudent);
        f.setVisible(true);

        del.addActionListener(e -> {
            try {
                String id = t.getText().trim();

                if(id.equals("")) {
                    JOptionPane.showMessageDialog(f,"Enter ID");
                    return;
                }

                Connection con = DBConnection.connect();

                // 🔍 GET NAME FROM DB
                PreparedStatement ps1 = con.prepareStatement(
                        "SELECT name FROM students WHERE id=?");
                ps1.setString(1, id);

                ResultSet rs = ps1.executeQuery();

                if(rs.next()) {

                    String name = rs.getString("name").trim();

                    // 🔥 IMPORTANT FIX (MATCH FILE NAME)
                    name = name.replace(" ", "_");

                    String basePath = "C:\\SAKEENA\\COLLEGE\\ANUDIP INTERNSHIP\\AJWP\\JAVA\\ITPRProject\\";

                    // 📁 FILE PATHS
                    String qrPath = basePath + "qr_" + id + ".png";
                    String pdfPath = basePath + "Student_" + id + name + ".pdf";

                    File qrFile = new File(qrPath);
                    File pdfFile = new File(pdfPath);

                    // 🧪 DEBUG PRINT
                    System.out.println("QR Path: " + qrPath);
                    System.out.println("PDF Path: " + pdfPath);

                    // 🗑️ DELETE QR
                    if(qrFile.exists()) {
                        if(qrFile.delete()) {
                            System.out.println("QR Deleted");
                        } else {
                            System.out.println("QR Delete Failed");
                        }
                    } else {
                        System.out.println("QR File Not Found");
                    }

                    // 🗑️ DELETE PDF
                    if(pdfFile.exists()) {
                        if(pdfFile.delete()) {
                            System.out.println("PDF Deleted");
                        } else {
                            System.out.println("PDF Delete Failed");
                        }
                    } else {
                        System.out.println("PDF File Not Found");
                    }

                    // 🗑️ DELETE FROM DB
                    PreparedStatement ps2 = con.prepareStatement(
                            "DELETE FROM students WHERE id=?");
                    ps2.setString(1, id);
                    ps2.executeUpdate();

                    PreparedStatement ps3 = con.prepareStatement(
                            "DELETE FROM attendance WHERE id=?");
                    ps3.setString(1, id);
                    ps3.executeUpdate();

                    JOptionPane.showMessageDialog(f,
                            "Deleted Successfully");

                } else {
                    JOptionPane.showMessageDialog(f,"Student Not Found");
                }

                con.close();

            } catch(Exception ex) {
                System.out.println(ex);
                JOptionPane.showMessageDialog(f,"Error");
            }
        });
    }
}