package habib.diao.devosp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity @Table(name = "users") @Data
public class User {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String email;
    private String password;
    private String nomComplet;
    private String role; // "ADMIN" (Organisateur) ou "CLIENT"
}