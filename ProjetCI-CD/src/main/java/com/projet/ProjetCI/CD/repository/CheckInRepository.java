package com.projet.ProjetCI.CD.repository;

import com.projet.ProjetCI.CD.entity.CheckIn;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CheckInRepository extends JpaRepository<CheckIn, UUID> {
    List<CheckIn> findByRegistrationId(UUID registrationId);
}
