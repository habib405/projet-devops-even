package habib.diao.devosp.Service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendTicketEmail(String to, String eventTitle, byte[] qrCodeImage) throws Exception {
        MimeMessage message = mailSender.createMimeMessage();

        // "true" indique que le message est multipart (texte + pièce jointe)
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(to);
        helper.setSubject("Votre billet pour : " + eventTitle);
        helper.setText("Bonjour,\n\nMerci pour votre achat ! Vous trouverez ci-joint votre QR Code pour accéder à l'événement.\n\nÀ bientôt !");

        // Ajout du QR Code en pièce jointe
        helper.addAttachment("Billet_QRCode.png", new ByteArrayResource(qrCodeImage));

        mailSender.send(message);
        System.out.println("Email envoyé avec succès à " + to);
    }
}