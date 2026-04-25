package studentAttendanceSystem;

import java.awt.*;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.sql.*;
import java.util.List;
import javax.swing.*;
import com.github.sarxos.webcam.*;
import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

public class MarkAttendance extends JFrame implements Runnable {

    private Webcam webcam;
    private WebcamPanel panel;
    private JButton finishBtn;

    public MarkAttendance() {

        setTitle("QR Scanner");
        setSize(530, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        try {
            List<Webcam> webcams = Webcam.getWebcams();

            if (webcams.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No Webcam Found!");
                return;
            }

            webcam = webcams.get(0);
            webcam.setViewSize(new Dimension(640, 480));

            panel = new WebcamPanel(webcam);
            add(panel, BorderLayout.CENTER);

            JLabel title = new JLabel("MARK YOUR ATTENDANCE");
            title.setHorizontalAlignment(SwingConstants.CENTER);
            title.setFont(new Font("Arial", Font.BOLD, 20));
            add(title, BorderLayout.NORTH);

            JPanel bottom = new JPanel();
            finishBtn = new JButton("Finish Attendance");
            bottom.add(finishBtn);
            add(bottom, BorderLayout.SOUTH);

            setVisible(true);

            finishBtn.addActionListener(e -> {
                markAbsentForToday();
                JOptionPane.showMessageDialog(this, "Absent marked!");
                panel.stop();
                webcam.close();
                dispose();
            });

            new Thread(this).start();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(500);

                BufferedImage image = webcam.getImage();
                if (image == null) continue;

                LuminanceSource source = new BufferedImageLuminanceSource(image);
                BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));

                Result result;

                try {
                    result = new MultiFormatReader().decode(bitmap);
                } catch (Exception e) {
                    continue;
                }

                if (result != null) {

                    String id = result.getText();
                    markPresent(id);

                    JOptionPane.showMessageDialog(this, "Scanned: " + id);

                    Thread.sleep(2000);
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    // ✅ MARK PRESENT
    public void markPresent(String id) {
        try {
            Connection con = DBConnection.connect();
            String date = java.time.LocalDate.now().toString();

            PreparedStatement check = con.prepareStatement(
                "SELECT COUNT(*) FROM attendance WHERE id=? AND date=?"
            );
            check.setString(1, id);
            check.setString(2, date);

            ResultSet rs = check.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                JOptionPane.showMessageDialog(this, "Already Marked!");
                return;
            }

            PreparedStatement ps1 = con.prepareStatement(
                "SELECT name FROM students WHERE id=?"
            );
            ps1.setString(1, id);

            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                JOptionPane.showMessageDialog(this, "Student Not Found!");
                return;
            }

            String name = rs1.getString("name");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO attendance (id, name, status, date) VALUES (?,?,?,?)"
            );

            ps.setString(1, id);
            ps.setString(2, name);
            ps.setString(3, "Present");
            ps.setString(4, date);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Present Marked!");

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }

    // ✅ MARK ABSENT
    public static void markAbsentForToday() {
        try {
            Connection con = DBConnection.connect();
            String date = java.time.LocalDate.now().toString();

            Statement st = con.createStatement();
            ResultSet students = st.executeQuery("SELECT * FROM students");

            while (students.next()) {

                String id = students.getString("id");
                String name = students.getString("name");

                if (id == null || id.trim().isEmpty()) continue;

                PreparedStatement check = con.prepareStatement(
                    "SELECT COUNT(*) FROM attendance WHERE id=? AND date=?"
                );

                check.setString(1, id);
                check.setString(2, date);

                ResultSet rs = check.executeQuery();
                rs.next();

                if (rs.getInt(1) == 0) {

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO attendance (id, name, status, date) VALUES (?,?,?,?)"
                    );

                    ps.setString(1, id);
                    ps.setString(2, name);
                    ps.setString(3, "Absent");
                    ps.setString(4, date);

                    ps.executeUpdate();
                }
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        new MarkAttendance();
    }
}