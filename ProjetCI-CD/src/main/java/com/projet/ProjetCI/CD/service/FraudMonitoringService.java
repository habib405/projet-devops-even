package com.projet.ProjetCI.CD.service;

import com.projet.ProjetCI.CD.dto.FraudMonitoringRequest;
import com.projet.ProjetCI.CD.entity.FraudMonitoring;
import com.projet.ProjetCI.CD.exception.ResourceNotFoundException;
import com.projet.ProjetCI.CD.repository.FraudMonitoringRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Sprint 5 – exposes fraud data for the Data Team.
 * Writes are allowed via this API; in production the data pipeline feeds records directly.
 */
@Service
@RequiredArgsConstructor
public class FraudMonitoringService {

    private final FraudMonitoringRepository fraudRepository;

    @Transactional
    public FraudMonitoring create(FraudMonitoringRequest request) {
        FraudMonitoring record = FraudMonitoring.builder()
                .orderId(request.getOrderId())
                .scoreAnomalie(request.getScoreAnomalie())
                .typeFraude(request.getTypeFraude())
                .detectedAt(request.getDetectedAt() != null ? request.getDetectedAt() : LocalDateTime.now())
                .build();
        return fraudRepository.save(record);
    }

    public List<FraudMonitoring> findAll() {
        return fraudRepository.findAll();
    }

    public List<FraudMonitoring> findByOrder(UUID orderId) {
        return fraudRepository.findByOrderId(orderId);
    }

    public FraudMonitoring findById(UUID id) {
        return fraudRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FraudMonitoring record not found: " + id));
    }
}
