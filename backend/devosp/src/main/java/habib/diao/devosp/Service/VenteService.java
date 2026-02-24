package habib.diao.devosp.Service;

import habib.diao.devosp.Entity.Event;
import habib.diao.devosp.Entity.Tiket;
import habib.diao.devosp.Repository.EventRepository;
import habib.diao.devosp.Repository.TiketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class VenteService {

    @Autowired private EventRepository eventRepository;
    @Autowired private TiketRepository ticketRepository;
    @Autowired private EmailService emailService;
    @Autowired private QrCodeService qrCodeService;

    @Transactional
    public Tiket traiterAchat(UUID eventId, String email) {
        // 1. Vérifier si l'événement existe
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Événement introuvable"));

        // 2. Vérifier si le stock est disponible
        if (event.getStockActuel() <= 0) {
            throw new RuntimeException("Désolé, cet événement est complet !");
        }

        // 3. Réduire le stock
        event.setStockActuel(event.getStockActuel() - 1);
        eventRepository.save(event);

        // 4. Créer le billet avec un Token unique pour le QR Code
        Tiket ticket = new Tiket();
        ticket.setEvent(event);
        ticket.setClientEmail(email);
        ticket.setQrToken(UUID.randomUUID().toString()); // Le jeton secret du scan
        ticket.setScanned(false);

        Tiket savedTicket = ticketRepository.save(ticket);

        // 5. Générer le QR Code (on peut mettre l'URL de scan dedans)
        try {
            // Ici, on met le Token dans le QR Code
            byte[] qrCode = qrCodeService.generateQRCode(savedTicket.getQrToken());

            // 6. Envoyer l'email avec le QR Code
            emailService.sendTicketEmail(email, event.getTitre(), qrCode);

            savedTicket.setSentByEmail(true);
            ticketRepository.save(savedTicket);
        } catch (Exception e) {
            System.err.println("Erreur envoi email : " + e.getMessage());
            // On ne bloque pas l'achat si seul le mail échoue (optionnel selon ton choix)
        }

        return savedTicket;
    }
}