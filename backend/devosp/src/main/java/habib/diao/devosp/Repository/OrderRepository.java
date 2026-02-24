package habib.diao.devosp.Repository;

import habib.diao.devosp.Entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, UUID> {
    // Utile pour vérifier si une commande existe déjà avec cette clé
    Optional<Order> findByIdempotencyKey(String idempotencyKey);
}