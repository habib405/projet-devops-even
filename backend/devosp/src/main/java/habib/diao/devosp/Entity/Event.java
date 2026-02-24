package habib.diao.devosp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity @Table(name = "events") @Data
public class Event {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String titre;
    private LocalDateTime dateEvent;
    private Integer capaciteMax;
    private Integer stockActuel;
    private BigDecimal prix;
}