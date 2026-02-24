package habib.diao.devosp.Service;

import habib.diao.devosp.Entity.*;
import habib.diao.devosp.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;
import java.util.List;

@Service
public class TiketService {

    @Autowired private EventRepository eventRepository;
    @Autowired private TiketRepository tiketRepository;

    public List<Event> listerEvenements() {
        return eventRepository.findAll();
    }

    @Transactional
    public Tiket acheterTiket(UUID eventId) {
        // Verrouillage pour le rush de billetterie
        Event event = eventRepository.findByIdWithLock(eventId)
                .orElseThrow(() -> new RuntimeException("Événement introuvable"));

        if (event.getStockActuel() <= 0) {
            throw new RuntimeException("Plus de places disponibles !");
        }

        // Mise à jour du stock atomique
        event.setStockActuel(event.getStockActuel() - 1);
        eventRepository.save(event);

        // Création du Tiket avec QR Code unique
        Tiket tiket = new Tiket();
        tiket.setQrToken(UUID.randomUUID().toString());

        return tiketRepository.save(tiket);
    }
}