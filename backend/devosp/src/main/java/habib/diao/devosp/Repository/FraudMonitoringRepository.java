package habib.diao.devosp.Repository;

import habib.diao.devosp.Entity.FraudMonitoring;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface FraudMonitoringRepository extends JpaRepository<FraudMonitoring, UUID> {
}