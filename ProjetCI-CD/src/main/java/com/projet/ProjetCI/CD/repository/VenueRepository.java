package com.projet.ProjetCI.CD.repository;

import com.projet.ProjetCI.CD.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VenueRepository extends JpaRepository<Venue, UUID> {
}
