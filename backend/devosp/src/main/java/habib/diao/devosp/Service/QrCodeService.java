package habib.diao.devosp.Service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.Base64;

@Service
public class QrCodeService {

    public byte[] generateQRCode(String text) throws Exception {
        // Paramètres du QR Code (Largeur x Hauteur)
        int width = 300;
        int height = 300;

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, width, height);

        ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutputStream);

        return pngOutputStream.toByteArray();
    }

    // Optionnel : Si tu veux aussi l'afficher en texte/image dans Postman ou le front
    public String generateQRCodeBase64(String text) throws Exception {
        byte[] imageBytes = generateQRCode(text);
        return Base64.getEncoder().encodeToString(imageBytes);
    }
}