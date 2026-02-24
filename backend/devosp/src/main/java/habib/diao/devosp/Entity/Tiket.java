package habib.diao.devosp.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tikets")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Tiket {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String qrToken; // Le jeton unique contenu dans le QR Code
    private String clientEmail;

    private boolean isScanned = false; // Pour savoir si le client est déjà entré
    private LocalDateTime scanTime;    // L'heure précise du scan
    private boolean isSentByEmail = false;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    // L'utilisateur qui a acheté le billet
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}