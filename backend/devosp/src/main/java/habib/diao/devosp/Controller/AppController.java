package habib.diao.devosp.Controller;

import habib.diao.devosp.Entity.Event;
import habib.diao.devosp.Entity.Tiket;
import habib.diao.devosp.Repository.EventRepository;
import habib.diao.devosp.Repository.TiketRepository;
import habib.diao.devosp.Service.VenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AppController {

    @Autowired private EventRepository eventRepository;
    @Autowired private TiketRepository ticketRepository;
    @Autowired private VenteService venteService;

    // ==========================================
    //            SECTION CLIENT (PUBLIC)
    // ==========================================

    @GetMapping("/events")
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @PostMapping("/buy")
    public ResponseEntity<?> buy(@RequestParam UUID eventId, @RequestParam String email) {
        try {
            Tiket ticket = venteService.traiterAchat(eventId, email);
            return ResponseEntity.ok(ticket);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de l'achat : " + e.getMessage());
        }
    }

    // Récupérer les billets de l'utilisateur connecté
    @GetMapping("/my-tickets")
    public ResponseEntity<List<Tiket>> getMyTickets(Principal principal) {
        // Principal récupère automatiquement l'email de l'utilisateur via le JWT
        String email = principal.getName();
        return ResponseEntity.ok(ticketRepository.findByClientEmail(email));
    }

    // ==========================================
    //          SECTION ADMIN (ORGANISATEUR)
    // ==========================================

    // CRUD : Créer un événement
    @PostMapping("/admin/events")
    public Event createEvent(@RequestBody Event event) {
        event.setStockActuel(event.getCapaciteMax());
        return eventRepository.save(event);
    }

    // CRUD : Modifier un événement
    @PutMapping("/admin/events/{id}")
    public ResponseEntity<Event> updateEvent(@PathVariable UUID id, @RequestBody Event eventDetails) {
        return eventRepository.findById(id).map(event -> {
            event.setTitre(eventDetails.getTitre());
            event.setPrix(eventDetails.getPrix());
            event.setCapaciteMax(eventDetails.getCapaciteMax());
            // On ajuste le stock si la capacité change
            event.setStockActuel(eventDetails.getCapaciteMax());
            return ResponseEntity.ok(eventRepository.save(event));
        }).orElse(ResponseEntity.notFound().build());
    }

    // CRUD : Supprimer un événement
    @DeleteMapping("/admin/events/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable UUID id) {
        return eventRepository.findById(id).map(event -> {
            eventRepository.delete(event);
            return ResponseEntity.ok(Map.of("message", "Événement supprimé avec succès"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // SCAN : Validation de l'entrée
    @PostMapping("/admin/validate-scan")
    public ResponseEntity<?> validateScan(@RequestBody Map<String, String> payload) {
        String qrContent = payload.get("qrContent");
        String token = qrContent.contains("qrToken=") ? qrContent.split("qrToken=")[1] : qrContent;

        return ticketRepository.findByQrToken(token)
                .map(ticket -> {
                    if (ticket.isScanned()) {
                        return ResponseEntity.status(HttpStatus.CONFLICT)
                                .body(Map.of("status", "ALREADY_USED", "message", "⚠️ Déjà scanné à " + ticket.getScanTime()));
                    }
                    ticket.setScanned(true);
                    ticket.setScanTime(LocalDateTime.now());
                    ticketRepository.save(ticket);
                    return ResponseEntity.ok(Map.of(
                            "status", "SUCCESS",
                            "message", "✅ Valide : " + ticket.getEvent().getTitre(),
                            "nom", ticket.getClientEmail()
                    ));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("status", "INVALID", "message", "❌ Billet inconnu !")));
    }

    // STATS : Tableau de bord Admin
    @GetMapping("/admin/stats")
    public ResponseEntity<Map<String, Object>> getAdminStats() {
        long totalEvents = eventRepository.count();
        long totalTicketsSold = ticketRepository.count();
        long totalTicketsScanned = ticketRepository.findAll().stream().filter(Tiket::isScanned).count();

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalEvents", totalEvents);
        stats.put("totalTicketsSold", totalTicketsSold);
        stats.put("totalTicketsScanned", totalTicketsScanned);

        return ResponseEntity.ok(stats);
    }
}