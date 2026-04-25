package studentAttendanceSystem;

import javax.swing.*;
import java.awt.*;

public class HomePage{

	JFrame f;

    HomePage() {
        f = new JFrame("QR Attendance System");
        f.getContentPane().setBackground(new Color(173, 216, 230));

        JButton add = new JButton("Add Student");
        add.setBackground(new Color(65, 105, 225));
        JButton delete = new JButton("Delete Student");
        delete.setBackground(new Color(65, 105, 225));
        JButton attendance = new JButton("Mark Attendance");
        attendance.setBackground(new Color(65, 105, 225));
        JButton report = new JButton("Monthly Report");
        report.setBackground(new Color(65, 105, 225));

        add.setBounds(192,99,200,40);
        delete.setBounds(192,161,200,40);
        attendance.setBounds(192,222,200,40);
        report.setBounds(192,285,200,40);

        f.getContentPane().add(add); f.getContentPane().add(delete); f.getContentPane().add(attendance); f.getContentPane().add(report);

        f.setSize(613,446);
        f.getContentPane().setLayout(null);
        
        JLabel lblNewLabel = new JLabel("STUDENT ATTENDANCE MANAGEMENT SYSTEM");
        lblNewLabel.setFont(new Font("Arial", Font.BOLD, 18));
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel.setBounds(10, 32, 587, 40);
        f.getContentPane().add(lblNewLabel);
        f.setVisible(true);

        add.addActionListener(e -> new AddStudent());
        delete.addActionListener(e -> new DeleteStudent());
        attendance.addActionListener(e -> new MarkAttendance());
        report.addActionListener(e -> new Report());
    }

    public static void main(String[] args) {
    	new HomePage();
    }
}
