package habib.diao.devosp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Table(name = "fraud_monitoring")
@Data
public class FraudMonitoring {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID orderId;
    private Float scoreAnomalie;
    private String typeFraude; // VELOCITY ou VOLUME
}