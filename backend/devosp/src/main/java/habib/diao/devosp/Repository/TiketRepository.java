package habib.diao.devosp.Repository;

import habib.diao.devosp.Entity.Tiket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TiketRepository extends JpaRepository<Tiket, UUID> {
    Optional<Tiket> findByQrToken(String qrToken);
    List<Tiket> findByClientEmail(String email); // Ajouté pour le "My Tickets"
}