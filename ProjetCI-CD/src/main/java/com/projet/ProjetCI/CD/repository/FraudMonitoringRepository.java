package com.projet.ProjetCI.CD.repository;

import com.projet.ProjetCI.CD.entity.FraudMonitoring;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface FraudMonitoringRepository extends JpaRepository<FraudMonitoring, UUID> {
    List<FraudMonitoring> findByOrderId(UUID orderId);
}
