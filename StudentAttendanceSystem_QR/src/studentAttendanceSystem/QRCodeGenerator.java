package studentAttendanceSystem;

import com.google.zxing.*;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class QRCodeGenerator {

    public static void generateQR(String data) {

        try {
            QRCodeWriter qr = new QRCodeWriter();

            BitMatrix bm = qr.encode(data, BarcodeFormat.QR_CODE, 200, 200);

            BufferedImage img = new BufferedImage(200, 200, BufferedImage.TYPE_INT_RGB);

            for(int i=0; i<200; i++) {
                for(int j=0; j<200; j++) {
                    img.setRGB(i, j, bm.get(i,j) ? 0x000000 : 0xFFFFFF);
                }
            }

            ImageIO.write(img, "png", new File("qr_" + data + ".png"));

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
