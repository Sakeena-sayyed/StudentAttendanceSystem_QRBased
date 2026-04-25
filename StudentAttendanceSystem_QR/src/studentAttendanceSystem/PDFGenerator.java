package studentAttendanceSystem;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;

public class PDFGenerator {

    public static void generatePDF(String id, String name, String dept) {

        try {
            Document doc = new Document();

            PdfWriter.getInstance(doc, new FileOutputStream("Student_" + id + name +".pdf"));

            doc.open();

            doc.add(new Paragraph("Student Details"));
            doc.add(new Paragraph("----------------------"));
            doc.add(new Paragraph("Student ID: " + id));
            doc.add(new Paragraph("Name: " + name));
            doc.add(new Paragraph("Department: " + dept));

            Image img = Image.getInstance("qr_" + id + ".png");
            img.scaleToFit(200,200);

            doc.add(img);

            doc.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}