package habib.diao.devosp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Table(name = "orders")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID userId;
    private String statut; // PAID ou FAILED

    @Column(unique = true)
    private String idempotencyKey;
}